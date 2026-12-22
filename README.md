# Pixel Motion — Android 16 / Pixel Launcher 907

Initial libxposed API-102 compatibility-probe project.

## Target
- Android 16 / API 36
- `com.google.android.apps.nexuslauncher`
- Launcher versionCode 907 (provided by user)
- Vector with libxposed API 102

## Current status
This is a **discovery scaffold**, not a finished animation module. It is intended
to load in the target process and log whether selected Launcher3/Quickstep classes
and candidate methods exist. It does not yet hook launch or return animations.

AOSP source shows the launch path in `QuickstepTransitionManager` and its
`AppLaunchAnimationRunner`. That does not prove Google's Launcher 907 binary has
identical signatures. Returning home can use a separate SystemUI/Shell transition
path, so the closing animation must be investigated independently.

## Build
Open in Android Studio with JDK 17 and Android SDK Platform 36.
Build `:app:assembleDebug`.

Dependency: `compileOnly("io.github.libxposed:api:102.0.0")`.

## Build on GitHub Actions
1. Open the **Actions** tab.
2. Run **Build Pixel Motion APK** (or push a commit to main).
3. Download the `PixelMotion-debug-apk` artifact from the workflow run.

The workflow uses JDK 17, Gradle 8.13 and Android SDK 36. The resulting artifact
is a debug APK. It is still a compatibility probe, not the finished animation
module: no opening/closing transition hooks are active in this build.
