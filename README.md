# UC App

UC App is an offline unit and number-base converter built with Kotlin Multiplatform and Compose Multiplatform. Choose a category, select the source and target units, then enter a value to convert.

**[Download UC App v0.1.0 for Android](https://github.com/ekinala/UC-App/releases/download/v0.1.0/uc-app-v0.1.0.apk)** · Android 7.0 or newer · [Release notes](../../releases/tag/v0.1.0)

## Supported conversions

| Category | Units | Example |
| --- | --- | --- |
| Length | mm, cm, m, km, in, ft, yd, mi | 1 mi → 1609.344 m |
| Mass | mg, g, kg, t, oz, lb | 1.5 kg → 1500 g |
| Temperature | °C, °F, K | 32 °F → 0 °C |
| Speed | m/s, km/h, mph | 36 km/h → 10 m/s |
| Area | cm², m², km², ha | 1 ha → 10,000 m² |
| Volume | ml, l, m³ | 1 m³ → 1000 l |
| Data size | B, kB, MB, GB, KiB, MiB, GiB | 1 KiB → 1024 B |
| Number bases | Binary, octal, decimal, hexadecimal | `1010` (binary) → `A` (hexadecimal) |

Measurements accept a dot or a comma as the decimal separator. Data sizes use decimal factors for kB, MB and GB, and binary factors for KiB, MiB and GiB. Number-base conversions support signed 64-bit integers. The app rejects invalid values, including temperatures below absolute zero.

## Code structure

- [`shared/src/commonMain`](shared/src/commonMain/kotlin/com/ekinala/ucapp) contains the Compose screen in `App.kt` and the conversion logic in `UnitConverter.kt`.
- [`shared/src/commonTest`](shared/src/commonTest/kotlin/com/ekinala/ucapp) contains tests for conversions, invalid values and integer overflow.
- [`androidApp`](androidApp) is the Android entry point. [`iosApp`](iosApp) is the Xcode project for the iOS target.

## Run and test

Open the repository in Android Studio and let Gradle sync. Install the Android SDK requested by the project if Android Studio prompts you. Select the `androidApp` run configuration and an emulator or connected Android device.

From the project directory on Windows, build the debug APK or run the host tests:

```powershell
.\gradlew.bat :androidApp:assembleDebug
.\gradlew.bat :shared:testAndroidHostTest
```

On macOS or Linux, use `./gradlew` with the same tasks. The host tests run without an emulator. Building and running the iOS app requires macOS and Xcode.
