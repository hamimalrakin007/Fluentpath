# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

-keepattributes SourceFile,LineNumberTable
-keepattributes *Annotation*,JavascriptInterface

# Keep WebView JavaScript bridge methods exposed to the local WebLLM / Transformers worker
-keepclassmembers class com.example.data.ai.OnDeviceTutorEngine$JsBridge {
    @android.webkit.JavascriptInterface <methods>;
}
-keep class com.example.data.ai.OnDeviceTutorEngine$JsBridge { *; }

# Keep Room database, entities, type converters, and KSP-generated implementations
-keep class * extends androidx.room.RoomDatabase { *; }
-keep class * extends androidx.room.RoomDatabase$Callback { *; }
-keepclassmembers class com.example.data.local.** { *; }

# Keep BuildConfig fields
-keep class com.example.BuildConfig { *; }

# Kotlin Coroutines standard ServiceLoader & exception handling rules
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-dontwarn kotlinx.coroutines.flow.**

