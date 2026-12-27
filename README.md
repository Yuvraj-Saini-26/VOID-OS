# VOID OS — lightweight Android launcher starter

A native Kotlin + Jetpack Compose launcher prototype designed for low-end devices such as Moto G42.

## Included
- Pure-black home screen with smoked-glass surfaces
- Clock/date header
- Installed-app grid and quick dock
- Lightweight custom quick-control overlay with shortcuts to Android settings
- Launcher/Home intent registration

## Build
Open this folder in Android Studio (Giraffe or newer), allow Gradle sync, then:
- Build > Build Bundle(s) / APK(s) > Build APK(s)
- APK output: `app/build/outputs/apk/debug/app-debug.apk`

Or run `./gradlew assembleDebug` after generating the Gradle wrapper in Android Studio.

## Important Android limitations
A regular third-party launcher cannot replace the secure system lock screen, system notification shade, or privileged quick settings toggles. This starter provides a home-screen control overlay and routes settings changes to Android. A real custom lock screen / notification listener would require separate permissions and careful security/privacy design.

## Performance notes
No network calls, no wallpaper blur pipeline, no animations running in the background, and no persistent service. App discovery happens when the launcher activity starts.
