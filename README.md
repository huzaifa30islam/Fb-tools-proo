# FB X Tools Pro — Android starter

This is a native Android Studio project using Kotlin and Jetpack Compose.

## Open
1. Extract the ZIP.
2. Open the `FBXToolsPro` folder in Android Studio.
3. Allow Gradle sync (internet required for dependencies).
4. Run on an Android device or emulator.

## Included
- Dark premium dashboard
- Home, Tools, Activity and Profile tabs
- Searchable tool cards
- Detail pages with local checklist interaction
- Safety-first account security, recovery and 2FA guidance placeholders

## Important
This is a frontend starter/demo. It does not connect to Facebook, collect passwords/OTP codes, automate account creation, bypass security checks, or perform bulk engagement. Real account integrations require official APIs, OAuth consent, a backend, privacy/security review, and provider approval.

## Build APK without a PC (cloud build)
A GitHub Actions workflow is included at `.github/workflows/android.yml`.
1. Upload this project ZIP's extracted contents to a new GitHub repository using GitHub's website (mobile browser works).
2. Open the repository's **Actions** tab.
3. Run **Build FB X Tools Pro APK** (or push to `main`).
4. Open the completed workflow run and download the `FB-X-Tools-Pro-debug-apk` artifact.
5. Extract the artifact ZIP on your Android phone and install `app-debug.apk`.

The generated APK is a debug build for personal testing, not a Play Store release-signed APK.
