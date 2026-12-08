package com.example.data.speaking

import com.example.data.model.IeltsTrack
import com.example.data.model.SpeakingPrompt

object IeltsSpeakingCatalog {
    val academicTasks: List<SpeakingPrompt> by lazy { AcademicSpeakingTasks }
    val generalTasks: List<SpeakingPrompt> by lazy { GeneralSpeakingTasks }

    fun tasksForTrack(track: IeltsTrack): List<SpeakingPrompt> = when (track) {
        IeltsTrack.ACADEMIC -> academicTasks
        IeltsTrack.GENERAL_TRAINING -> generalTasks
    }
}
