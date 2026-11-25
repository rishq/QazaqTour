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
