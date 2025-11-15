# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html


# ==============================
# Configuración ProGuard/R8 moderna para Kotlin + Retrofit + ViewModel
# ==============================

# Mantener clases de Retrofit
-keep class retrofit2.** { *; }
-keepattributes Signature
-keepattributes Exceptions

# Mantener clases usadas por Gson (evita que borre campos JSON)
-keepclassmembers class * {
    @com.google.gson.annotations.SerializedName <fields>;
}

# Mantener modelos de datos (POJOs)
-keep class cl.unab.inventarioapp.data.db.entity.** { *; }
-keep class cl.unab.inventarioapp.data.remote.model.** { *; }

# Mantener ViewModels (usados con Reflection)
-keep class * extends androidx.lifecycle.ViewModel { *; }

# Mantener clases de AndroidX Navigation y Fragments
-keep class androidx.navigation.** { *; }
-keep class androidx.fragment.app.** { *; }

# Evitar eliminar anotaciones
-keepattributes *Annotation*

# Evitar warnings innecesarios
-dontwarn okhttp3.**
-dontwarn retrofit2.**
-dontwarn kotlinx.coroutines.**