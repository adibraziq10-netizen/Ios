# iOSify for HyperOS 3 (Non-Root)

Starter Android project: Kotlin + Jetpack Compose + Android InputMethodService.
This version includes a GitHub Actions workflow so you can build the APK using only an Android phone.

## Build from an Android phone

1. Download and extract this ZIP using your phone's file manager or an archive app.
2. Open https://github.com and sign in.
3. Create a new repository named `iOSify`. For the easiest first upload, choose **Public** (or Private if you prefer).
4. Open the repository in Chrome. In the repository page, use **Add file > Upload files**.
5. Upload the *contents* of this project folder, including the hidden `.github` folder. If your phone's file picker hides dot-folders, use the GitHub website's file creation option to add `.github/workflows/android.yml` with the contents of that file from this ZIP.
6. Scroll down and press **Commit changes**.
7. Open the repository's **Actions** tab. The workflow named **Build iOSify APK** should start automatically after the commit. If it does not, open the workflow and press **Run workflow**.
8. Wait for the run to finish with a green check.
9. Open the completed run, scroll to **Artifacts**, and download `iOSify-debug-apk`.
10. Extract the artifact ZIP. Install `app-debug.apk` on your Redmi Note 14 5G. Android may ask you to allow installs from your browser or file manager.

## Project notes

- Build target: Android SDK 35, minSdk 26, JDK 17, Gradle 8.9.
- The GitHub workflow builds a debug APK, not a Play Store release.
- No signing key or passwords are needed for this debug build.
- Do not share GitHub passwords, recovery codes, access tokens, or private signing keys in chat.

## Important limitations

- Non-root Android apps cannot replace system font or system emoji globally.
- The app provides previews, HyperOS Themes guidance, and a separate optional keyboard.
- The keyboard is a starter implementation. It does not yet have swipe typing, autocorrect, predictions, clipboard history, emoji panel, or full language/layout switching.
- Emoji glyph appearance depends on Android/device/app font support. The preview is not proof that other apps will render identical glyphs.
- The project does not bundle Apple's proprietary San Francisco font or Apple emoji artwork. Only add assets you have rights to distribute.
- HyperOS Themes import/availability differs by region and firmware.

## If GitHub Actions fails

Open the failed run and copy the first red error section (remove any personal repository URL or sensitive data) into ChatGPT. Do not post secrets or tokens.
