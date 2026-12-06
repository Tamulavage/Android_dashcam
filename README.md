# Dashcam Android Application

A high-performance Android Dashcam application built with Kotlin, Jetpack Compose, and CameraX. Designed for continuous road recording, background recording via a Foreground Service, multi-lens camera switching, infinity focus optimization, audio toggling, and MediaStore integration.

---

## Features

- **Live Camera Preview**: Real-time camera preview using CameraX `PreviewView` embedded inside a Jetpack Compose UI with edge-to-edge support.
- **Foreground Recording Service**: Reliable background video capture via `RecordingService` (`LifecycleService`) with persistent notifications (`camera` and `microphone` service types) and quick-stop notification actions.
- **Multi-Lens Camera Switcher & Lens Lock**: Seamlessly cycle through available rear camera lenses (ultrawide, main, telephoto) with automatic restart of active video recordings when switching lenses. Selecting a lens locks the camera to that specific lens, preventing automatic lens switching and persisting the choice across restarts (uses default system camera when unset).
- **Camera2 Infinity Focus Tuning**: Uses Camera2 interop (`CaptureRequestOptions`) to lock focus to infinity (`CONTROL_AF_MODE_OFF` at `0.0f` or `CONTROL_AF_MODE_EDOF`) for crystal-clear windshield recordings without auto-focus hunting.
- **Configurable Audio Recording**: In-app switch allowing users to turn audio capture ON or OFF before or during recording sessions, stored in `SharedPreferences`.
- **Automatic Keep Screen On**: Automatically manages screen stay-awake flags (`FLAG_KEEP_SCREEN_ON`) while the camera preview is active and clears them on standby.
- **MediaStore Integration**: Saves high-quality MP4 videos directly under the public `Movies/Dashcam` directory using timestamped naming (`yyyy-MM-dd-HH-mm-ss-SSS.mp4`).
- **Quick Video Gallery Viewer**: One-click launcher to browse and view saved dashcam videos directly in the default Android media viewer or gallery app.

---

## Tech Stack & Architecture

- **Language**: Kotlin (`2.2.10`)
- **UI Framework**: Jetpack Compose with Material 3 Theme (`DashcamTheme`)
- **Camera Engine**: CameraX (`1.4.1`)
  - `camera-core`
  - `camera-camera2` (Camera2 interop for focus and lens configuration)
  - `camera-lifecycle`
  - `camera-view` (`PreviewView`)
  - `camera-video` (`Recorder`, `VideoCapture`, `Recording`, `MediaStoreOutputOptions`)
- **Background Processing**: Android `LifecycleService` (Foreground Service with `ServiceConnection` binding)
- **State Management**: Reactive Kotlin `StateFlow` and Compose state (`collectAsState`)
- **Build System**: Gradle with Kotlin DSL (`build.gradle.kts`), AGP (`9.5.3`), and Version Catalog (`libs.versions.toml`)
- **SDK Compatibility**:
  - Minimum SDK: Android 13 (API Level 33)
  - Target / Compile SDK: Android 16 (API Level 36)

---

## Architecture Flow

```mermaid
flowchart TD
    subgraph UI ["Jetpack Compose UI (MainActivity)"]
        CS[CameraScreen]
        CP[CameraPreview]
        COV[CameraOffView]
        Controls[Controls: Record, Lens Switch, Audio Toggle]
    end

    subgraph Service ["Foreground Service (RecordingService)"]
        LB[LocalBinder]
        State[StateFlows: isRecording, isCameraActive, selectedBackCameraIndex, hasUserSelectedLens, backCameraCount]
        CameraXProvider[ProcessCameraProvider & VideoCapture]
        Notif[Foreground Notification]
    end

    subgraph Storage ["Android System & MediaStore"]
        MS[Movies/Dashcam directory]
    end

    CS <-->|bindService / StateFlow| Service
    Controls -->|startCamera / stopCamera / switchCamera / startRecording| Service
    Service -->|Control Preview & Capture| CameraXProvider
    CameraXProvider -->|Save MP4| MS
    Service -->|Start Foreground| Notif
```

---

## App Permissions

The application declares and requests the following runtime permissions:

| Permission | Purpose |
| --- | --- |
| `android.permission.CAMERA` | Video capture and live preview display |
| `android.permission.RECORD_AUDIO` | Optional audio recording during video capture |
| `android.permission.POST_NOTIFICATIONS` | Foreground service recording status notification |
| `android.permission.FOREGROUND_SERVICE` | Running continuous background recording |
| `android.permission.FOREGROUND_SERVICE_CAMERA` | Foreground service declaration for camera access |
| `android.permission.FOREGROUND_SERVICE_MICROPHONE` | Foreground service declaration for microphone access |

---

## Project Structure

```
dashcam/
├── app/
│   ├── build.gradle.kts          # Module-level Gradle configuration
│   └── src/
│       ├── androidTest/          # UI Instrumentation tests
│       ├── main/
│       │   ├── AndroidManifest.xml # Permissions & Service declarations
│       │   └── java/com/dmt/dashcam/
│       │       ├── MainActivity.kt # Compose UI, permission handler & service binding
│       │       ├── RecordingService.kt # Foreground service handling CameraX & video capture
│       │       └── ui/theme/      # Compose Material 3 color, theme, & typography
│       └── test/                 # Unit tests
├── gradle/
│   └── libs.versions.toml        # Dependency version catalog
├── build.gradle.kts              # Top-level Gradle build script
├── settings.gradle.kts           # Gradle settings
└── README.md                     # Project documentation
```

---

## Getting Started

### Prerequisites

- **Android Studio**: Android Studio Ladybug or newer recommended
- **JDK**: Java 11 or higher
- **Hardware**: Physical Android device running Android 13+ (API 33+) with camera capabilities

### Build & Run

1. Open the project root directory in Android Studio.
2. Sync the project with Gradle files (`File -> Sync Project with Gradle Files`).
3. Connect a physical Android device with USB debugging enabled.
4. Select the `:app` run configuration and click **Run** (or `Shift + F10`).

---

## Usage Guide

1. **Grant Permissions**: On initial launch, tap **Grant Permissions** to allow Camera, Audio, and Notification permissions.
2. **Turn On Camera**: Tap **Turn On Camera** to start the live preview and activate screen keep-awake.
3. **Audio Setting**: Toggle the **Record Sound** switch to enable or disable audio recording (setting is saved automatically).
4. **Switch Lenses**: Tap the lens icon in the controls toolbar to cycle through available rear camera lenses (e.g., Ultra-wide, Wide, Telephoto). Selecting a lens locks the camera to that chosen lens and disables automatic camera lens switching across restarts.
5. **Start Recording**: Tap **Record Video**. A persistent notification appears with recording state.
6. **Stop Recording**: Tap **Stop Recording** in the app UI or tap **Stop Recording** directly on the notification.
7. **View Saved Videos**: When the camera is off, tap **View Saved Videos** to browse recordings in `Movies/Dashcam`.
