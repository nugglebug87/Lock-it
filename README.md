# LOCK-IT
**Your Child, Your Rules. We Just Help Enforce Them.**

An early Android/Kotlin starter for a parent-managed device controls app.

## Current prototype
- Dark LOCK-IT dashboard
- Music volume slider
- One-shot demonstration volume clamp (35% cap)
- Bedtime-lock feature placeholder
- Android project structure for Android Studio

## Important limitations
This is not a finished parental-control product. The current volume service applies a one-time clamp only. It does not continuously monitor volume, cover every audio route, persist policy, provide parent/child pairing, or prevent the child from stopping or uninstalling the app. The bedtime screen is informational only and does not lock the device.

A normal Android app cannot guarantee tamper-proof control. Strong enforcement requires a correctly provisioned Android Enterprise fully managed device / device-owner setup, plus policy enforcement using DevicePolicyManager and Lock Task Mode. Provisioning must be designed and tested carefully; device-owner setup is generally performed during device setup or after a factory reset.

## Build
Open this repository in Android Studio with JDK 17 and Android Gradle Plugin support. Allow Gradle sync, then run the app on an Android 8.0+ test device or emulator.

## Roadmap
1. Parent authentication and secure parent/child enrollment
2. Persisted volume policy and reliable enforcement using supported Android APIs
3. Device-owner provisioning flow and managed-device policy controller
4. Bedtime schedule with Lock Task Mode and a clear parent emergency exit
5. Allowed-app policies, tamper alerts, recovery flows, and audit history
6. Automated tests, physical-device validation, privacy review, and Play distribution assessment

Do not represent this prototype as uninstall-proof or production-ready.
