# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.

# Keep watch face service
-keep class com.dragonball.radar.watchface.DragonBallRadarWatchFaceService { *; }
-keep class com.dragonball.radar.watchface.DragonBallRadarWatchFaceService$Engine { *; }

# Keep all classes that extend WallpaperService
-keep class * extends android.service.wallpaper.WallpaperService { *; }

# Keep custom data classes
-keep class com.dragonball.radar.watchface.** { *; }

# Keep Android APIs
-dontwarn android.support.**