# UniTask - Student Companion

**Developer:** Mohamed Maher Shehda Fayyad  
**Course:** Mobile Application Development 3_176  
**Stage:** 02 - UI Design & Project Structure

An Android student planner using Kotlin, Jetpack Compose, Material 3, MVVM and Navigation Compose. This stage uses mock data and simulated authentication and notification preferences. No database or cloud integration.

## Build
Use JDK 17, Gradle 8.9 and Android SDK 35. Open the root in Android Studio. On Windows, run scripts/bootstrap-gradle.ps1 to obtain the official wrapper, or run gradle wrapper --gradle-version 8.9 with an existing Gradle installation. Build with gradle assembleDebug. APK: app/build/outputs/apk/debug/app-debug.apk.

## Verification and submission
Run the GitHub Actions workflow to build and capture the five actual app screens. Enter the student ID locally when generating the PDF with scripts/make_pdf.py; avoid publishing it in the public repository. The source is not verified until the Android build and emulator tests succeed. Read AGENTS.md for project coding instructions.

## Structure
data/model, data/repository, viewmodel, navigation, ui/screens, ui/components, ui/theme. Login and registration share a screen. Task and note forms use dialogs. Changes are in-memory only.
