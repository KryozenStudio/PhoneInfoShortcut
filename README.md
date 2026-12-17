# Phone Info Shortcut

A tiny launcher app that attempts to open Android's hidden Phone Information (`*#*#4636#*#*`) screen.

## Build

1. Open this folder in Android Studio (recent version).
2. Let Gradle sync. Use JDK 17.
3. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. Install the generated APK on your Android phone.

## Compatibility note

Android manufacturers can change, hide, or protect this internal screen. The app tries two commonly used explicit system activities, then sends the Android secret-code broadcast. The broadcast is not guaranteed to work from a third-party app, and some OEM builds block all these methods. No non-root app can guarantee universal access.

The app has no UI; tapping its launcher icon immediately attempts to open the menu.
