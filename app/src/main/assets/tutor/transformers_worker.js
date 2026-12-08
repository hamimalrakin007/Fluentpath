import {
  pipeline,
  env,
  TextStreamer,
  InterruptableStoppingCriteria,
} from "https://esm.run/@huggingface/transformers";

// Keep Browser Cache API persistence enabled for offline reuse
env.allowLocalModels = false;
env.useBrowserCache = true;

let generator = null;
let loadedModelId = null;
let stoppingCriteria = null;

function postStatus(payload) {
  self.postMessage(payload);
}

self.onmessage = async (event) => {
  const { type, requestId, modelId, messages, maxNewTokens, temperature } = event.data || {};

  if (type === "interrupt") {
    if (stoppingCriteria) {
      stoppingCriteria.interrupt();
    }
    return;
  }

  if (type === "unload") {
    generator = null;
    loadedModelId = null;
    stoppingCriteria = null;
    postStatus({ type: "unloaded" });
    return;
  }

  if (type === "init") {
    try {
      if (generator && loadedModelId === modelId) {
        postStatus({ type: "ready", modelId, fromCache: true });
        return;
      }

      generator = null;
      loadedModelId = null;

      postStatus({
        type: "progress",
        progress: 0.02,
        text: `Initializing WASM/CPU fallback (${modelId})...`,
      });

      const fileProgress = new Map();
      generator = await pipeline("text-generation", modelId, {
        device: "wasm",
        dtype: "q4",
        progress_callback: (info) => {
          if (!info) return;
          if (info.status === "progress" && typeof info.progress === "number") {
            const key = info.file || "weights";
            fileProgress.set(key, Math.max(0, Math.min(1, info.progress / 100)));
            let sum = 0;
            for (const val of fileProgress.values()) sum += val;
            const avg = fileProgress.size > 0 ? sum / fileProgress.size : info.progress / 100;
            postStatus({
              type: "progress",
              progress: Math.max(0.05, Math.min(0.98, avg)),
              text: `Downloading WASM model (${info.file || "weights"}) · ${Math.round(avg * 100)}%`,
            });
          } else if (info.status === "initiate" || info.status === "download") {
            postStatus({
              type: "progress",
              progress: 0.06,
              text: `Fetching ${info.file || modelId}...`,
            });
          } else if (info.status === "ready") {
            postStatus({
              type: "progress",
              progress: 0.99,
              text: "Preparing WASM tokenizer & runtime...",
            });
          }
        },
      });

      loadedModelId = modelId;
      postStatus({ type: "ready", modelId, fromCache: false });
    } catch (err) {
      postStatus({
        type: "error",
        message: err?.message || "Failed to initialize WASM/CPU fallback engine.",
      });
    }
    return;
  }

  if (type === "generate") {
    if (!generator) {
      postStatus({
        type: "gen_error",
        requestId,
        message: "Local WASM model is not loaded yet.",
      });
      return;
    }

    try {
      stoppingCriteria = new InterruptableStoppingCriteria();
      let accumulated = "";

      const streamer = new TextStreamer(generator.tokenizer, {
        skip_prompt: true,
        skip_special_tokens: true,
        callback_function: (tokenText) => {
          if (tokenText) {
            accumulated += tokenText;
            postStatus({
              type: "token",
              requestId,
              text: accumulated,
            });
          }
        },
      });

      let output;
      try {
        output = await generator(messages, {
          max_new_tokens: maxNewTokens || 384,
          temperature: typeof temperature === "number" ? temperature : 0.65,
          do_sample: true,
          top_p: 0.9,
          streamer,
          stopping_criteria: [stoppingCriteria],
        });
      } catch (_templateErr) {
        const flatPrompt = (Array.isArray(messages) ? messages : [])
          .map((m) => `${m.role === "system" ? "System" : m.role === "user" ? "User" : "Tutor"}: ${m.content}`)
          .join("\n") + "\nTutor:";
        output = await generator(flatPrompt, {
          max_new_tokens: maxNewTokens || 384,
          temperature: typeof temperature === "number" ? temperature : 0.65,
          do_sample: true,
          top_p: 0.9,
          streamer,
          stopping_criteria: [stoppingCriteria],
        });
      }

      if (!accumulated && Array.isArray(output) && output[0]?.generated_text) {
        const gen = output[0].generated_text;
        const lastMsg = Array.isArray(gen) ? gen[gen.length - 1] : null;
        if (lastMsg && typeof lastMsg.content === "string") {
          accumulated = lastMsg.content;
        } else if (typeof gen === "string") {
          accumulated = gen;
        }
      }

      const wasStopped = Boolean(stoppingCriteria?.interrupted);
      stoppingCriteria = null;
      postStatus({
        type: "done",
        requestId,
        text: accumulated.trim(),
        stopped: wasStopped,
      });
    } catch (err) {
      stoppingCriteria = null;
      postStatus({
        type: "gen_error",
        requestId,
        message: err?.message || "Local WASM generation failed.",
      });
    }
  }
};
