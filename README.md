# QazaqTour

Android application sources and packaged split-APK build.

## Structure

- `app/` — Java sources and decoded resources
- `dist/` — signed APK set:
  - `base.apk` (application label: QazaqTour)
  - `split_config.arm64_v8a.apk` — native libraries
  - `split_config.xxhdpi.apk` — density resources

All APKs in `dist/` are signed with the same key and must be installed together.
Installing only `base.apk` will fail at runtime.

## Install

With a device connected and USB debugging enabled:

```powershell
cd dist
powershell -ExecutionPolicy Bypass -File .\install.ps1
```
