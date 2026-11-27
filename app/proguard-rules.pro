# Proguard / R8 rules for QazaqTour MVP
-keepclassmembers class * {
    @androidx.room.Dao *;
    @androidx.room.Entity *;
}
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn javax.annotation.**
-keep class com.qazaqtour.app.core.domain.model.** { *; }
-keep class com.qazaqtour.app.core.data.remote.** { *; }
-keep @kotlinx.serialization.Serializable class ** { *; }
-keepclassmembers class **$Companion { kotlinx.serialization.KSerializer serializer(...); }
-keepclassmembers class ** { *** Companion; }
-keep class com.qazaqtour.app.core.data.repository.Export** { *; }
-keep class * extends androidx.room.RoomDatabase { *; }
-keep class * implements androidx.room.RoomDatabase$Callback { *; }
-keep class org.koin.** { *; }
-keepattributes RuntimeVisibleAnnotations,RuntimeInvisibleAnnotations,AnnotationDefault
-dontwarn retrofit2.**
-dontwarn org.maplibre.**
-keep class org.maplibre.** { *; }
