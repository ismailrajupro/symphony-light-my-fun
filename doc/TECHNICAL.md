# SymphonyLight — Technical Reference

## Overview

SymphonyLight is an Android BLE LED strip controller app (original package name
`com.lenzetech.ledcolorful`, version 1.1.2). This project is a **full rebuild
from a decompiled APK** (jadx output), assembled into a buildable Android Studio
project. No original source code was available — everything was recovered from
the bytecode.

| Property | Value |
|---|---|
| App ID | `com.lenzetech.ledcolorful` |
| App Code Namespace | `com.lenzetech.colorful` |
| minSdk | 19 |
| targetSdk | 34 |
| compileSdk | 34 |
| AGP | 8.2.0 |
| Kotlin | 1.9.20 (stdlib only; no Kotlin source) |
| Gradle | 8.5 |
| Java compat | 1.8 |

## Project Structure

```
AndroidProject/
  build.gradle.kts              # Root: AGP 8.2.0 + Kotlin 1.9.20 plugins
  settings.gradle.kts           # Single :app module, JitPack repo
  gradle.properties             # AndroidX, nonTransitiveRClass
  local.properties              # SDK path (local, not committed)
  gradlew                       # Gradle 8.5 wrapper
  app/
    build.gradle.kts            # Module config, dependencies
    src/main/
      AndroidManifest.xml
      java/                     # 269 Java source files (70 packages)
      res/                      # 446 resource files (57 qualifier dirs)
      assets/
        RegionJsonData.dat      # Runtime data blob
    doc/                        # Technical documentation
```

## Decompilation Approach

1. **jadx** — decompiled the original APK to Java source + resources
2. **public.xml removed** — `res/values/public.xml` was stripped because it
   contained stale AAPT1 resource IDs that conflicted with AAPT2's ID
   reassignment during `compileSdk=34` builds.
3. **splits0.xml removed** — config split metadata file not needed for a unified
   build.
4. **Generated launcher icons** — mipmap PNGs for the adaptive icon were
   regenerated programmatically via AAPT2 for all required densities.
5. **Namespace split reconciled** — the decompiler produced two `R.java` files
   (one per package), matching the original APK's dual-package scheme. Both are
   kept.
6. **Room annotation processor** — AppDatabase uses Room; the `kapt` plugin was
   added along with the `room-compiler` annotation processor dependency.
7. **MultiDex** — 269 source files exceed the 64K method reference limit for
   minSdk 19; `multiDexEnabled=true` and `androidx.multidex:multidex`
   dependency added.

## Architecture

### Entry Point

`com.lenzetech.colorful.ColorfulActivity` — single-activity app with a
`DrawerLayout` host. Fragment navigation is managed by `NavigationComponent`
(via `nav_host_fragment` + `colorful_navigation.xml`).

### Bottom Navigation

Five tabs implemented via `BottomNavigationView` + `NavController`:

| Tab | Fragment class | nav ID |
|---|---|---|
| Adjust | `com.lenzetech.colorful.colorful_ui.color` | `color` |
| Mode | `com.lenzetech.colorful.colorful_ui.mode` | `mode` |
| Music | `com.lenzetech.colorful.colorful_ui.music` | `music` |
| Mic | `com.lenzetech.colorful.colorful_ui.mic` | `mic` |
| Schedule | `com.lenzetech.colorful.colorful_ui.timer` | `timer` |

### BLE Communication

Hardware communication runs through **Inuker BLE library**
(`com.inuker.bluetooth.library`), which wraps Android's Bluetooth LE APIs. A
custom layer in `com.lenzetech.blelib` handles:
- BLE scanning with vendor-specific device filtering (BleWorkerVerify)
- Connection lifecycle management
- Characteristic read/write operations

The `com.clj.fastble` library is declared as both a Maven dependency and local
source; the Maven artifact takes precedence at build time.

### Persistence

- **Room** (`AppDatabase`, `BleDao`) stores BLE device pairing history.
- **EventBus** (greenrobot) handles cross-component messaging between BLE
  events and UI updates.

### Music Playback

The music tab (`music.java`) uses Android `MediaPlayer` with content URIs for
scoped storage compatibility. Audio visualizer uses `android.media.audiofx.Visualizer`.

## Namespace Split

The original APK used two Java packages:

| Package | Contains |
|---|---|
| `com.lenzetech.ledcolorful` | `R.java`, `BuildConfig.java` (declared `namespace` in Gradle) |
| `com.lenzetech.colorful` | All app code (activities, fragments, views, utils, Room DB) |
| `com.lenzetech.blelib` | BLE library wrapper code |

Gradle `namespace = "com.lenzetech.ledcolorful"` (the app ID). All source lives
under `java/com/lenzetech/colorful/`. Both `R` classes are importable:

```java
import com.lenzetech.ledcolorful.R;  // Build-time R (primary)
import com.lenzetech.colorful.R;     // Decompiled R (used by some files)
```

## Key Runtime Fixes

| Issue | Fix |
|---|---|
| `BaselineLayout` NPE on API 36 | Replaced `<BaselineLayout>` with `<FrameLayout>` in `design_bottom_navigation_item.xml` override (Material AAR internal bytecode broken on API 36) |
| Bottom nav menu empty | Added `app:menu="@menu/bottom_nav_menu"` to `BottomNavigationView` XML + `inflateMenu()` call in `ColorfulActivity.initView()` |
| Music list empty (0 rows from MediaStore) | Changed `targetSdkVersion` from 30 to 34 — Android 14+ restricts MediaStore access for apps targeting <33 even with `READ_MEDIA_AUDIO` granted |
| Music file path (`_data` column deprecated) | Replaced file path lookup with `ContentUris.withAppendedId( content://media/external/audio/media/, id)` — works on all API levels |
| Permission request on API 33+ | Added `READ_MEDIA_AUDIO` permission; removed `WRITE_EXTERNAL_STORAGE`; set `maxSdkVersion="32"` on `READ_EXTERNAL_STORAGE` |
| `PlayMusicByIndex` premature `start()` | Moved `mMediaPlayer.start()` after `reset()`+`setDataSource()`+`prepare()` |
| Timer leak in `getProgress()` | Calls `stopTimer()` before creating a new `Timer` |
| Permission callback not refreshing | Added `getmusic()` + `InitListView()` call in `onRequestPermissionsResult()` |
| Music file size filter too aggressive | Reduced minimum size from 800KB to 100KB |

## Package Map

### App Code (`com.lenzetech.colorful`)

| Package | Contents |
|---|---|
| `(root)` | `ColorfulActivity`, `AboutActivity`, `R.java`, `BuildConfig.java` |
| `adapter` | `BleListAdapter`, `SongAdapter` |
| `application` | `MyApplication` (MultiDexApplication) |
| `colorful_ui` | Fragment classes: `color`, `mode`, `music`, `mic`, `timer`, `instruct` |
| `entity` | `BleListItem`, `BleStatus`, `ColorPickerMode`, `Song` |
| `eventbus` | `EventType`, `MessageEvent` |
| `room` | `AppDatabase`, `BleDao`, generated `*_Impl` classes |
| `utils` | `Calculator`, `ColorUtils`, `DurtingUtils`, `FileUtil`, `LocalMusicUtils`, `RgbToHsv`, `ShareData`, `TimerUtils`, `VoiceDBModule` |
| `view` | Custom views: `ColorBtn`, `ColorView01-04`, `WeekBtn` |

### Bundled Third-Party Libraries

| Package | Library | Prefer Maven? |
|---|---|---|
| `com.inuker.bluetooth.library` | Inuker BLE library | Local only (not on Maven Central) |
| `com.clj.fastble` | FastBLE | Yes (Maven dep takes precedence) |
| `com.itheima.wheelpicker` | WheelPicker | Local only |
| `com.liys.lswitch` | LSwitch toggle | Local only |
| `com.addisonelliott.segmentedbutton` | SegmentedButton | Local only |
| `com.yanzhenjie.recyclerview` | SwipeRecyclerView | Yes (Maven dep takes precedence) |
| `codetail.graphics.drawables` | CodeTail RippleDrawable | Local only |
| `dreamers.graphics` | Dreamers library | Local only |
| `nl.invissvenska.pulsatingripple` | PulsatingLayout | Local only |

## AndroidManifest Summary

```xml
<manifest package="com.lenzetech.ledcolorful">
  <uses-permission android:name="android.permission.BLUETOOTH" />
  <uses-permission android:name="android.permission.BLUETOOTH_ADMIN" />
  <uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
  <uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
  <uses-permission android:name="android.permission.ACCESS_BACKGROUND_LOCATION" />
  <uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE"
      android:maxSdkVersion="32" />
  <uses-permission android:name="android.permission.READ_MEDIA_AUDIO" />
  <uses-permission android:name="android.permission.RECORD_AUDIO" />
  <uses-permission android:name="android.permission.BLUETOOTH_SCAN" />
  <uses-permission android:name="android.permission.BLUETOOTH_CONNECT" />
  <uses-feature android:name="android.hardware.bluetooth_le"
      android:required="true" />

  <application android:name="com.lenzetech.colorful.application.MyApplication"
      android:theme="@style/Theme.ALD"
      android:requestLegacyExternalStorage="true"
      tools:targetApi="34">
    <activity android:name="com.lenzetech.colorful.ColorfulActivity">
      <intent-filter>
        <action android:name="android.intent.action.MAIN" />
        <category android:name="android.intent.category.LAUNCHER" />
      </intent-filter>
    </activity>
    <activity android:name="com.lenzetech.colorful.AboutActivity" />
    <service android:name="com.inuker.bluetooth.library.BluetoothService" />
  </application>
</manifest>
```

## Resource Highlights

- **Theme**: `Theme.ALD` (extends `Theme.AppCompat.Light.NoActionBar`)
- **446 resource files** across 57 qualifier directories
- **107 layout XML files** — includes decompiled Material Design component
  layouts alongside app-specific layouts
- **47 mipmap-xxhdpi PNGs** — the highest-density bucket with the most assets
- **1 menu file** (`bottom_nav_menu.xml`) — defines the 5-tab navigation
- **1 navigation graph** (`colorful_navigation.xml`) — NavHost fragment
  destinations
- **No test resources** — zero test infrastructure

## Build Instructions

```bash
cd AndroidProject/
gradlew assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`

**Important**: `lint.abortOnError = false` is set — many lint warnings are
expected from decompiled bytecode (unused resources, missing translations,
inconsistent resource references).

## Known Issues & Limitations

1. **Decompiled code quality**: All 269 Java files were produced by jadx. Code
   contains synthetic accessors, missing generics, redundant casts, and no
   original comments. Five methods have "Code decompiled incorrectly" placeholders
   (touch handlers in `ColorView01-04`, `LocalMusicUtils.getArtworkFromFile`).

2. **Dual R classes**: Two `R.java` files coexist. The build uses
   `com.lenzetech.ledcolorful.R`. Some source files may import
   `com.lenzetech.colorful.R` — both resolve correctly at compile time.

3. **BaselineLayout crash on API 36**: The Material Components AAR
   (1.11.0) contains bytecode in `BaselineLayout` that calls
   `ViewGroup.offsetChildrenTopAndBottom()`, which NPEs on Android 16 (API 36)
   when children haven't been laid out. Fixed by replacing with `FrameLayout`
   in a layout override.

4. **Visualizer on API 34+**: `AudioRecord`-backed `Visualizer` requires
   `RECORD_AUDIO` permission AND an audio session owned by the same app.
   Wrapped in a permission check; may fail silently on newer devices.

5. **No tests**: Zero unit, integration, or instrumentation tests exist.

6. **RegionJsonData.dat**: Unknown binary format; used at runtime. Cannot be
   modified.

## Permission Model

| API Level | Storage Permission Required |
|---|---|
| < 33 | `READ_EXTERNAL_STORAGE` |
| >= 33 | `READ_MEDIA_AUDIO` |

The app requests `READ_MEDIA_AUDIO` on API 33+ for music scanning. A runtime
permission dialog is shown via `ActivityCompat.requestPermissions()` in
`music.java`. On denial, the music tab shows an empty list.

## Room Database

- **Database**: `AppDatabase` (version 1)
- **Entity**: Single table mapped via `BleDao`
- **Query**: Standard Room DAO with `@Insert`, `@Delete`, `@Query`
- **Generated code**: `AppDatabase_Impl.java` and `BleDao_Impl.java` are
  included in source (produced by Room annotation processor during build).

## File-Level Change Log

| File | What changed |
|---|---|
| `app/build.gradle.kts` | compileSdk=34, targetSdk=34, multiDex, Room kapt, all dependencies |
| `AndroidManifest.xml` | Added READ_MEDIA_AUDIO, BLUETOOTH_SCAN, BLUETOOTH_CONNECT; maxSdkVersion=32 on READ_EXTERNAL_STORAGE; removed WRITE_EXTERNAL_STORAGE; targetSdk=34 |
| `res/values/public.xml` | **Deleted** — blocks AAPT2 compilation |
| `res/values/splits0.xml` | **Deleted** — not needed |
| `res/layout/activity_colorful.xml` | Added `app:menu` to BottomNavigationView |
| `res/layout/design_bottom_navigation_item.xml` | **Added** — overrides Material AAR layout replacing BaselineLayout with FrameLayout |
| `res/menu/bottom_nav_menu.xml` | **Added** — 5-tab menu definition |
| `res/mipmap-*` | **Generated** all launcher icon PNGs via AAPT2 |
| `.../ColorfulActivity.java` | Added `inflateMenu()`, `navView.setupWithNavController()` |
| `.../colorful_ui/music.java` | Permission logic, MediaPlayer fix, Timer leak fix, list refresh on grant |
| `.../utils/LocalMusicUtils.java` | Content URI instead of `_data` path, `is_music=1` filter, 100KB min size |
| `.../BaselineLayout.java` | **Deleted** — DEX duplicate with Material AAR |
