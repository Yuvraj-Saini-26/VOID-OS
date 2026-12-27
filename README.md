# VOID OS
A lightweight Kotlin + Jetpack Compose launcher prototype for Android phones such as Moto G42.

## Build APK in GitHub Actions
The workflow in `.github/workflows/android.yml` builds a debug APK on GitHub's cloud runner. It uses Gradle 8.9 and JDK 17; no Gradle wrapper is required.

After pushing to the `main` branch, open the repository's **Actions** tab, select **Build VOID OS APK**, open the successful run, then download the `VOID-OS-APK` artifact.

## Notes
This is a launcher prototype with a dark home screen, app grid, dock and settings shortcuts. A normal third-party launcher cannot replace Android's secure lock screen or system notification shade, and the quick panel here opens Android settings rather than toggling privileged system settings directly.
