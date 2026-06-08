############################################################
# PROGUARD / R8 RULES (estable - basado en tu config antigua)
# Objetivo:
# - Evitar crashes por R8 full mode cuando hay reflexión (Retrofit/Gson/TypeToken).
# - Mantener lo necesario para Hilt/ViewModels (multibinding / factories).
# - Mantener compatibilidad con tu config antigua que ya te funcionaba.
############################################################


############################
# HILT / VIEWMODELS
############################
# ✅ Mantiene ViewModels anotados con @HiltViewModel.
# Motivo: en algunos setups el nombre / constructor y el binding se usan como key en mapas internos.
# Mantenerlos evita problemas raros en release (inyección / factories / casts).
-keep,allowshrinking @dagger.hilt.android.lifecycle.HiltViewModel class * extends androidx.lifecycle.ViewModel { <init>(...); }



############################
# OKHTTP / RETROFIT
############################
# ⚠️ Suprime warnings de OkHttp/Okio.
# Motivo: tu config antigua lo tenía y funcionaba. No debería causar crashes.
# Contras: puede ocultar warnings reales si algo está mal configurado.
-dontwarn okhttp3.**
-dontwarn okio.**

# ✅ Mantiene PublicSuffixDatabase (OkHttp) por seguridad.
# Motivo: algunas versiones/paths internos pueden acceder a este constructor y en shrink puede dar problemas.
-keep,allowshrinking class okhttp3.internal.publicsuffix.PublicSuffixDatabase { <init>(...); }

# ✅ Evita notas/warnings propios de Retrofit sobre detección de plataforma.
# Motivo: Retrofit hace checks con Class.forName en clases que no existen en Android.
-dontnote retrofit2.Platform
-dontwarn retrofit2.Platform$Java8


############################
# RETROFIT: reflexión + anotaciones + genéricos
############################
# ✅ Mantiene metadata de genéricos y clases anidadas.
# Motivo: Retrofit inspecciona genéricos (por ejemplo Call<Foo>, Response<Foo>).
# En R8 full mode, si Signature se pierde, puede romper tipos o crear nulls.
-keepattributes Signature, InnerClasses, EnclosingMethod

# ✅ Mantiene anotaciones de runtime usadas por Retrofit (@GET, @Body, etc.).
-keepattributes RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations

# ✅ Mantiene valores por defecto de anotaciones (por ejemplo encoded=true en @Field).
-keepattributes AnnotationDefault

# ✅ Evita que R8 quite/renombre miembros anotados con retrofit2.http.* en interfaces.
# Motivo: Retrofit lee esas anotaciones por reflexión para construir requests.
-keepclassmembers,allowshrinking,allowobfuscation interface * {
    @retrofit2.http.* <methods>;
}

# ✅ Warnings típicos del ecosistema Retrofit (ok).
-dontwarn org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
-dontwarn javax.annotation.**
-dontwarn kotlin.Unit
-dontwarn retrofit2.KotlinExtensions
-dontwarn retrofit2.KotlinExtensions$*

# ✅ Regla crítica para R8 full mode:
# Si una interface tiene métodos con anotaciones retrofit, R8 podría pensar que "no hay subtipos"
# (porque se crean con Proxy), y optimizar a null. Esto lo evita "kepeando" la interface.
-if interface * { @retrofit2.http.* <methods>; }
-keep,allowobfuscation interface <1>

# ✅ Mantiene firmas genéricas de Call/Response/Continuation.
# Motivo: en full mode R8 puede quitar Signature si no están kept, rompiendo el tipo real.
-keep,allowobfuscation,allowshrinking interface retrofit2.Call { <init>(...); }
-keep,allowobfuscation,allowshrinking class retrofit2.Response { <init>(...); }
-keep,allowobfuscation,allowshrinking class kotlin.coroutines.Continuation { <init>(...); }



############################
# GSON
############################
# ✅ Mantiene genéricos (Signature) y anotaciones, necesarios para Gson y adapters.
# (Sí, esto está duplicando "Signature" de arriba, pero es seguro y coincide con tu config antigua.)
-keepattributes Signature
-keepattributes *Annotation*

# ⚠️ Suprime warnings de sun.misc (clásico de configs antiguas).
# Normalmente no afecta runtime, pero puede ocultar warnings reales. Se deja por compatibilidad.
-dontwarn sun.misc.**

# ⚠️ Mantiene completo com.google.gson.stream.*
# Motivo: es conservador; no suele ser necesario, pero si tu config antigua funcionaba, déjalo.
# Esto puede aumentar tamaño un poco.
-keep class com.google.gson.stream.** { *; }

# ❗ Esta regla es de ejemplo (paquete de samples de Gson).
# Si no existe en tu proyecto, no aporta nada.
# La dejas aquí porque estabas copiando config antigua, pero es candidata a eliminar luego.
-keep class com.google.gson.examples.android.model.** { <fields>; }

# ✅ Mantiene adapters/factories/serializers/deserializers usados por @JsonAdapter o registro manual.
# Motivo: Gson puede instanciarlos por reflexión.
-keep class * extends com.google.gson.TypeAdapter { <init>(...); }
-keep class * implements com.google.gson.TypeAdapterFactory { <init>(...); }
-keep class * implements com.google.gson.JsonSerializer { <init>(...); }
-keep class * implements com.google.gson.JsonDeserializer { <init>(...); }

# ⚠️ REGLAS GLOBALES (las más "pesadas")
# Mantienen FIELDS de CUALQUIER clase que implemente Serializable/Parcelable.
# Pros: reduce riesgo de que R8 quite/optimice fields de modelos usados indirectamente.
# Contras: puede inflar APK y reducir shrinking/optimización; también afecta librerías.
# Como tu config antigua era estable, las dejamos por ahora.
-keep class * implements java.io.Serializable { <fields>; }
-keep class * implements android.os.Parcelable { <fields>; }

# ✅ Mantiene fields con @SerializedName (esto sí es muy útil).
# Motivo: evita que R8 haga optimizaciones que terminen con members null / mapeo roto.
-keepclassmembers,allowobfuscation class * {
  @com.google.gson.annotations.SerializedName <fields>;
}

# ✅ TypeToken de GSON (aunque tu typeOf() actual usa Guava, esta parte no hace daño y venía en tu config antigua).
# Mantiene TypeToken y cualquier subclase anónima: object : TypeToken<T>() {}
# (Útil si en cualquier parte del proyecto se usa Gson TypeToken).
-keep,allowobfuscation,allowshrinking class com.google.gson.reflect.TypeToken { <init>(...); }
-keep,allowobfuscation,allowshrinking class * extends com.google.gson.reflect.TypeToken { <init>(...); }
-keep class * extends com.google.gson.reflect.TypeToken



############################################################
# ✅ GUAVA TypeToken (typeOf())
############################################################
# ✅ Mantiene genéricos/clases internas necesarios para que Guava TypeToken capture el tipo.
# Motivo: evita el crash "isn't parameterized" cuando R8 quita Signature en clases anónimas.
-keepattributes Signature, InnerClasses, EnclosingMethod

# ✅ Mantiene la clase base TypeToken de Guava.
-keep,allowobfuscation class com.google.common.reflect.TypeToken { *; }

# ✅ Mantiene todas las subclases (incluye object : TypeToken<T>() {}).
-keep,allowobfuscation class * extends com.google.common.reflect.TypeToken { *; }


############################
# ADMOB / GOOGLE ADS
############################
# ✅ Mantener clases de anuncios usadas por reflexión.
-keep class com.google.android.gms.ads.** { *; }
-keep class com.google.android.gms.common.** { *; }

# ⚠️ Evitar warnings de play services (normal en todos los proyectos Android).
-dontwarn com.google.android.gms.**


############################################################
# CHARTBOOST (mediación AdMob) – adapter 9.11.1.0 / SDK 9.x
############################################################

# ✅ SDK core – necesario, usa reflexión para inicializar y cargar formatos
-keep class com.chartboost.sdk.** { *; }
-dontwarn com.chartboost.sdk.**

# ✅ Constructores usados por reflexión interna del adapter
-keepclassmembers class com.chartboost.sdk.** {
    public <init>(...);
}

# ✅ OkHttp + Okio – dependencias de red de Chartboost SDK 9.x
-dontwarn okhttp3.**
-dontwarn okio.**

# ✅ Kotlin serialization – Chartboost 9.x la usa internamente
-keepattributes *Annotation*, Signature, InnerClasses, EnclosingMethod
-keep class kotlinx.serialization.** { *; }
-dontwarn kotlinx.serialization.**


############################################################
# PLAY SERVICES AUTH (transitiva de play-services-ads)
# Motivo: play-services-ads arrastra play-services-auth transitivamente.
# SignInHubActivity (GMS interno) deserializa objetos de configuración via
# reflexión en onCreate(). Si R8 elimina estas clases, el objeto llega null
# y provoca: NullPointerException → "Attempt to invoke virtual method
# 'java.lang.Class java.lang.Object.getClass()' on a null object reference"
############################################################

# ✅ Cubre todos los subpaquetes de signin (20.7 movió clases internas)
-keep class com.google.android.gms.auth.** { *; }
-keep class com.google.android.gms.signin.** { *; }
-keep class com.google.android.gms.common.api.internal.** { *; }

# ✅ SafeParcelable completo (incluye subclases en paquetes movidos)
-keep class * implements com.google.android.gms.common.internal.safeparcel.SafeParcelable { *; }
-keep class com.google.android.gms.common.internal.safeparcel.** { *; }

# ✅ CREATOR fields — crítico para Parcel.readParcelable()
-keepclassmembers class * implements android.os.Parcelable {
    public static final ** CREATOR;
}
-keepclassmembers class * implements com.google.android.gms.common.internal.safeparcel.SafeParcelable {
    public static final ** CREATOR;
}

# ✅ Clases concretas que SignInHubActivity deserializa por nombre de clase
-keep class com.google.android.gms.auth.api.signin.GoogleSignInOptions { *; }
-keep class com.google.android.gms.auth.api.signin.GoogleSignInAccount { *; }
-keep class com.google.android.gms.auth.api.signin.internal.** { *; }
-keep class com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable { *; }
-keep class com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer { *; }

# ✅ KeepName annotations de GMS
-keepnames @com.google.android.gms.common.annotation.KeepName class *
-keepclassmembernames class * {
    @com.google.android.gms.common.annotation.KeepName *;
}