# Sensor Inventory

A Kotlin Android app that lists every sensor exposed by the device's `SensorManager`, including its type, vendor, range, resolution, power use, delay, and wake-up status.

## Sensor limitation

Android does not expose every onboard hardware sensor to apps. Temperature, humidity, heart-rate, and other sensors appear only when the device manufacturer and operating system expose them through `SensorManager`. This app cannot detect or read hidden hardware sensors such as unexposed heat or water sensors.

Listing sensors does not grant access to restricted sensor data, and the app requests no permissions.

## Build

Requirements: JDK 17 and Android SDK 34.

```bash
export ANDROID_HOME="$HOME/Android/Sdk"
./gradlew assembleDebug
```

The generated APK is `app/build/outputs/apk/debug/app-debug.apk`.

A debug-signed, installable copy is included at `apks/sensor-inventory-debug.apk`.

## Install

```bash
adb install -r apks/sensor-inventory-debug.apk
```
