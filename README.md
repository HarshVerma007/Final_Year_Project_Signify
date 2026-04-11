# Signify

Signify is an Android app built with Jetpack Compose to support accessible communication through sign-focused tools. The project combines a modern Compose UI with CameraX and TensorFlow Lite foundations for real-time sign interaction workflows.

## Overview

The app provides a feature-driven home experience with navigation to communication and learning modules, including:

- Sign Translation (camera-based hand sign recognition flow)
- Word Translation
- 3D Avatar Studio
- Smart Note Taking
- Video Calling entry point

## Key Features

- Modern Android UI built fully with Jetpack Compose + Material 3
- Bottom navigation based app structure
- Camera permission handling using Accompanist Permissions
- Real-time camera preview and image analysis using CameraX
- TensorFlow Lite integration for on-device sign classification (currently wired with a mock classifier path in UI flow)
- Kotlin Coroutines for asynchronous operations
- Navigation Compose for multi-screen routing

## Tech Stack

- Language: Kotlin
- UI: Jetpack Compose, Material 3
- Navigation: Navigation Compose + Accompanist Navigation Animation
- Camera: CameraX (core, camera2, lifecycle, view)
- ML: TensorFlow Lite + TensorFlow Lite Support
- Async: Kotlin Coroutines
- Build: Gradle Kotlin DSL

## Project Structure

```
Signify-main/
|- app/
|  |- src/main/java/com/example/signify/
|  |  |- MainActivity.kt
|  |  |- Screens/
|  |  |- HandSignModel/
|  |  |- Component/
|  |  |- Utils/
|  |- src/main/res/
|- gradle/
|- build.gradle.kts
|- settings.gradle.kts
```

## Requirements

- Android Studio (latest stable recommended)
- JDK 17 (recommended for modern Android Gradle Plugin versions)
- Android SDK:
  - compileSdk: 34
  - targetSdk: 34
  - minSdk: 24

## Getting Started

1. Clone the repository:

   ```bash
   git clone <your-repository-url>
   cd Signify-main
   ```

2. Open the project in Android Studio.

3. Let Gradle sync complete.

4. Build and run on an emulator or physical device:

   ```bash
   ./gradlew assembleDebug
   ```

5. Install the generated APK (optional via CLI):

   ```bash
   ./gradlew installDebug
   ```

## Permissions

The app requests:

- `CAMERA` for sign translation camera preview and frame analysis
- `INTERNET` for network-ready features and integrations

## Current Notes

- Sign translation UI and camera pipeline are active.
- The current hand sign classification path is connected through a mock model class in the UI flow; this makes it easy to replace with a production TensorFlow Lite inference pipeline.

## Testing

Run unit tests:

```bash
./gradlew test
```

Run instrumentation tests:

```bash
./gradlew connectedAndroidTest
```

## Future Improvements

- Integrate full production-grade hand sign model inference
- Add multilingual text-to-speech / speech-to-text bridges
- Expand avatar generation pipeline
- Improve model confidence display and prediction smoothing
- Add analytics and crash monitoring

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push the branch
5. Open a Pull Request

## License

Add your preferred license here (for example: MIT, Apache-2.0).

---

If you use this project for research or accessibility initiatives, consider documenting your model, dataset assumptions, and fairness checks in the repository for transparency.
