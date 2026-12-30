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
  binaries). `libidvr.so` carries one documented byte patch, see
  [Signature gate](#signature-gate) below.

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

### 3. Settings that the vendor shipped hidden

An audit of every view marked `visibility="gone"` (`tools/audit_hidden_views.py`) found two
screens the vendor built and then disabled:

* **Floating window (PiP)** — `MainService` implements the whole feature (message 4 opens the
  window, message 5 closes it) and the layout row exists, but nothing ever made the toggle
  visible. It now appears in **Settings → DVR**, and only when the app may draw over other
  apps, which is what the window needs.
* **ADAS tab** — the `settings_adas` layout and the `tab_adas` button both shipped `gone`, and
  nothing inflated the layout. It is now wired to the real `IAdasService` API (LDW/FCW/stop-go
  toggles, warning sensitivity, minimum speeds). The tab only appears when an ADAS service
  actually answers: this APK has no `:adas` process, so on a plain DVR unit it stays hidden
  instead of offering settings that cannot take effect.

A vendor bug also made the whole tab bar unreachable: `mo215a()` returned early on two fields
that are never assigned, so Settings always showed the DVR page alone.

Two options were found to be genuinely dead in the shipped APK and stay hidden: the
**notification** and **snapshot sound** toggles both call handlers (`m415d`, `m425m`) whose
bodies are empty. Likewise `fast_backward_iv` / `fast_forward_iv` in the player have no
handler at all — `prev_iv` / `next_iv` are the working ones.

### 4. "Report a problem" with the diagnostic log

Everything the app reports goes to **this** repository:

| Purpose | URL |
|---|---|
| Issue form | `https://github.com/diegofer2gh/usbcam/issues/new` |
| Update check | `https://api.github.com/repos/diegofer2gh/usbcam/releases/latest` |

Both are `buildConfigField`s in `app/build.gradle.kts`. `DiagnosticsDialog` also re-checks the
host at runtime and refuses to open an issue anywhere but this repository, so a misconfigured
build can never send a report to the vendor's dead servers.

The screen offers three actions, so the log is recoverable even on a head unit with no browser
and no share target:

* **Copy log** — puts the whole report on the clipboard.
* **Share log** — exports it to `cache/share` and opens the system share sheet.
* **GitHub issue** — opens the pre-filled issue. If no browser is installed it falls back to
  copying the log and says so.

Nothing in that path requires an `Activity`. It used to receive the About dialog's context and
cast it to one, but `Dialog.getContext()` returns the `ContextThemeWrapper` the dialog creates
for itself, so the cast threw `ClassCastException` and the button killed the app. Every failure
is now caught and reported in place, and the vendor's uncaught-exception handler also writes the
stack trace into this log (`AppLog.e("Crash", …)`), so a crash shows up in the next report.

The vendor's own `UpgradeService` used to poll `http://www.wceui.com/app/MyDvr` once a week.
That automatic check has been removed from `MainActivity.m490s()`; the class is still present
because its local APK-cleanup path (`KEY=-1`) is used, but it no longer touches the network.

`Settings → About → Report a problem` opens a diagnostics screen with:

* a persistent log (`files/logs/usbcam.log`, rotated at 512 KB) that records app start, USB
  events, firmware answers, recording and every update attempt;
* **Share log** — exports the full report through the system share sheet;
* **GitHub issue** — opens a pre-filled issue against this repository with the last 120 log
  lines in the body. GitHub's issue form cannot accept file attachments by URL, so the full
  log is offered through the share sheet as well.

### 5. Crash visibility

The original app silently wrote stack traces to `/sdcard/MyDvr/crash`. The fork keeps that
behaviour but also mirrors them into the diagnostic log (`AppLog.e("Crash", …)`), so a crash is
included in the next issue report.

### 5b. Telling it apart from the vendor app

Both APKs can be installed side by side (different `applicationId`), so the fork has to be
identifiable at a glance:

* **Name** — the launcher label is `USBCAM` in every locale; the vendor builds called
  themselves *HD DVR* / 高清记录仪.
* **Icon** — same artwork, recoloured from the vendor's light blue `#01AAEF` to green `#00B060`
  by keeping each pixel's luminance, so the anti-aliased edges stay smooth. The file is
  `app/src/main/res/drawable-xhdpi/ic_launcher.png` and the About dialog reuses it, so both the
  launcher and the About screen show the fork's colour.

### 6. Signature gate

`libidvr.so` refuses to talk to the camera unless the APK is signed with the vendor's
certificate. Two independent checks enforce it:

* **Java, cosmetic.** `MainService` compares the installed certificate's MD5 against
  `80:6E:E5:…` and, on a mismatch, paints a red **Crack** badge over the preview
  (`MainActivity.mo470k`). This fork is signed with its own key, so the expected value is now
  `MainService.FORK_CERTIFICATE_MD5` — the badge means "not signed by this fork".
* **Native, fatal.** `MyDvr::connect()` (offset `0x19030` in `libidvr.so`) derives a value from
  the APK signature, compares it against `0x1CE2DD5E`, and on a mismatch sets the device index
  to `-1` and falls into its error path, returning `0`:

  ```
  0x190F4  blx  getSignatureKey()
  0x190F8  ldr  r6, =0x1CE2DD5E
  0x190FA  cmp  r0, r6
  0x190FC  ite  eq
  0x190FE  moveq r6, sb
  0x19100  movne.w r6, #-1
  ...
  0x19152  adds r3, r6, #1
  0x19154  bne  0x191EC          ; r6 == -1 -> error path, connect() returns 0
  ```

  With `connect()` failing there is no frame, `DvrStatus` stays null and
  `MainActivity.m481a(null)` disables every action — including Settings — which is why the
  screen opened but nothing worked.

  `tools/patch_libidvr_signature_gate.py` replaces those three instructions with an
  unconditional `mov r6, sb` plus Thumb NOPs, so the already validated device index is always
  used. It is idempotent, refuses to touch a different library build, and is the only change
  made to the vendor binaries: 8 bytes at `0x190FC`, nothing else.

Both checks are about *this* APK being signed by *this* fork; the vendor's private key is not
available and its servers are gone.

---

## Building

Requirements: JDK 17, Android SDK 34, `armeabi-v7a` only (the vendor `.so` files).

The app targets API 28 and is built with `extractNativeLibs=false`, so the native libraries
must stay page-aligned in the APK (Gradle handles this). On Android 9 head units the APK is
also signed with the v1 (JAR) scheme, which manual sideloading from a file manager requires.
`./gradlew :app:assembleRelease` produces all of this; verify with `apksigner verify` and
`zipalign -c -p 4`.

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
3. `tools/patch_libidvr_signature_gate.py` applies the single documented byte patch to
   `libidvr.so` (see [Signature gate](#signature-gate)). The patched library is committed, so
   a plain `assembleRelease` is enough; re-run the script only when the vendor `.so` is
   replaced. It is idempotent and exits non-zero if the library is not the expected build.

## Legal

The original APK is the property of its authors. This repository is a private
interoperability/maintenance fork of software that is no longer distributed or supported;
no vendor code is redistributed here beyond what is needed to keep existing hardware usable.
