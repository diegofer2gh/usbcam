# USBCAM — community fork of the uCarDvr (Ankai HD DVR) Android app

A maintained fork of **uCarDvr v1.0.0** (`com.ankai.cardvr`), the app that ships with the
cheap USB ADAS dash-cams based on the Ankai `libidvr` native library. The vendor is gone and
the original app cannot be fixed upstream, so this repository carries the decompiled sources
and continues development here.

* Package id: **`com.die2ff.usbcam`** (installs next to the vendor app, no root needed)
* Sources: `app/src/main/java` — `com/die2ff/usbcam/**` is new fork code, `com/ankai/**`
  and `p000a/**` are the decompiled vendor code, kept in their original packages because
  `libidvr.so` registers its JNI methods by those exact class names.
* Native libraries: `app/src/main/jniLibs/armeabi-v7a/{libidvr,libsecurity}.so` (vendor
  binaries, unchanged — there is no source for them).

---

## What works

The original feature set is intact: live preview from the camera, recording, snapshots,
playback of the TF card, ADAS warnings, the floating window and the settings screens.

## What this fork adds

### 1. In-app updates from this repository

The vendor's `UpgradeService` polled `http://www.wceui.com/app/MyDvr`, a host that no longer
answers. It has been replaced by an updater that reads **this repository's GitHub releases**:

* `Settings → About → Check for updates` runs a check immediately; the check also runs
  automatically once every 6 hours (throttled, silent, only when online).
* Each release should carry the APK plus an optional `update.json`:

  ```json
  {"versionCode":50002,"versionName":"1.0.2","apk":"USBCAM-v1.0.2.apk",
   "sha256":"<lower-case hex>","minSdk":21}
  ```

  Without the manifest the updater still works: it compares the release tag with the
  installed version and skips the integrity check.
* The APK is downloaded to the app cache (resumable), verified against its size and SHA-256,
  checked to be a newer build of *this* package, and then handed to Android's
  `PackageInstaller`. The user confirms the install; nothing happens silently.
* `android:versionCode`/`versionName` in `app/build.gradle.kts` must be bumped for every
  release, otherwise the updater will refuse to install it.

### 2. Rescue protected recordings (save + share)

The vendor's "protect" action does not copy anything: it renames the clip on the **camera's**
storage from `MOVI0001.avi` to `LOCK0001.avi` so the loop recorder never overwrites it. That
storage is only reachable through the proprietary DVR service — Android file managers cannot
browse it, and the vendor app offered no way to get a protected clip out. So a clip you asked
to keep was effectively trapped in the camera.

The playback screen now exposes two actions for the selected clips:

* **Save** (the download icon, previously hidden) pulls the clip into
  `/sdcard/MyDvr/download/`, which *is* visible to file managers.
* **Share** (new icon) pulls the clip into the app cache and opens the system share sheet, so
  it can go straight to Google Drive, a chat app, or any other target without leaving the app.

Both actions work on multi-selections: the protocol extracts one clip per command, so the app
queues the selection and advances on each completion. Storage permission is requested the
first time an action is used.

### 3. "Report a problem" with the diagnostic log

`Settings → About → Report a problem` opens a diagnostics screen with:

* a persistent log (`files/logs/usbcam.log`, rotated at 512 KB) that records app start, USB
  events, firmware answers, recording and every update attempt;
* **Share log** — exports the full report through the system share sheet;
* **GitHub issue** — opens a pre-filled issue against this repository with the last 120 log
  lines in the body. GitHub's issue form cannot accept file attachments by URL, so the full
  log is offered through the share sheet as well.

### 4. Crash visibility

The original app silently wrote stack traces to `/sdcard/MyDvr/crash`. The fork keeps that
behaviour but also mirrors them into the diagnostic log, so a crash is included in the next
issue report.

---

## Building

Requirements: JDK 17, Android SDK 34, `armeabi-v7a` only (the vendor `.so` files).

```bash
export JAVA_HOME=/path/to/jdk17
export ANDROID_HOME=/path/to/android-sdk
./gradlew :app:assembleDebug     # app/build/outputs/apk/debug/app-debug.apk
./gradlew :app:testDebugUnitTest # updater logic tests
```

`local.properties` must point at the SDK (`sdk.dir=...`) and is git-ignored.

### Release signing

`keystore.properties` (git-ignored) enables `assembleRelease`:

```properties
storeFile=/absolute/path/to/usbcam.jks
storePassword=…
keyAlias=usbcam
keyPassword=…
```

Every published release must be signed with the same key, or Android will refuse the in-app
update with a signature conflict. Without `keystore.properties` the release build is unsigned.

### Publishing a release

1. Bump `versionCode`/`versionName` in `app/build.gradle.kts`.
2. `./gradlew :app:assembleRelease`
3. Create a GitHub release tagged `vX.Y.Z`, attach the APK and an `update.json` with its
   SHA-256 (`sha256sum USBCAM-vX.Y.Z.apk`).

---

## Repository layout

```
app/src/main/java/com/die2ff/usbcam/   new fork code (log, update, report)
app/src/main/java/com/ankai/           decompiled vendor code (JNI entry points)
app/src/main/java/p000a/               decompiled vendor helpers
app/src/main/res/                      layouts, strings (en + es-rES), drawables
app/src/main/jniLibs/armeabi-v7a/      vendor native libraries
app/src/test/java/                     unit tests for the fork code
tools/                                 decompilation helpers (see below)
```

## How the sources were recovered

1. `jadx 1.5.7` for the Java sources and `apktool 2.12.0` for the resources.
2. jadx output is not compilable as-is; `tools/fix_decompiled.py`,
   `tools/qualify_outer_fields.py`, `tools/fix_catch_aliases.py` and
   `tools/fix_aidl_throws.py` repair the mechanical defects (invalid `??` locals, mangled
   try/catch, synthetic outer-instance fields, dropped AIDL members). They are idempotent
   and documented so the process can be repeated for a future vendor APK.

## Legal

The original APK is the property of its authors. This repository is a private
interoperability/maintenance fork of software that is no longer distributed or supported;
no vendor code is redistributed here beyond what is needed to keep existing hardware usable.
