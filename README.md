# TizenTube Button

A small Android app for Android TV that makes the remote's YouTube button open TizenTube.

On many Android TV remotes (for example, the ZTERCR21), the YouTube button sends the `F1` key. The system uses it to open the stock YouTube app. This app catches that key first and opens the TizenTube app (`io.gh.reisxd.tizentube.cobalt`) instead.

It also adds a "Search on TizenTube" card to Assistant global search. When you select the card, it runs the same search in TizenTube.

## Features

- Opens TizenTube when you press the remote's YouTube button (`F1`).
- Keeps the normal button behavior when TizenTube is not installed.
- Adds a TizenTube search card to Assistant global search.
- Has a launcher banner that matches the app icon, with the text "TizenTube Button".
- Has a small screen that shows if the accessibility service, the search card and the battery optimization exemption are on, with buttons to open the settings.
- Reads remote key presses only. It collects no data and has no network access.

## Install to the TV

### Requirements

- An Android TV device with Android 8.0 (API 26) or later.
- TizenTube installed with the package `io.gh.reisxd.tizentube.cobalt`.
- The APK file.
- For the `adb` method only: [Android SDK](https://developer.android.com/studio) with `adb` (Android Platform Tools).

### Option A: Install a normal APK (no adb)

1. Download `app-debug.apk` from the [Releases](../../releases) page, or copy the APK you built.

2. Put the APK file on a USB drive.

3. Connect the USB drive to the TV.

4. Open a file manager app on the TV, such as **File Commander** or **X-plore**.

5. Find the APK on the USB drive and select it.

6. Allow the file manager to install unknown apps when the TV asks.

7. Select **Install**.

8. Open the **TizenTube Button** app from the TV app list. The screen shows if each setting is on.

9. Enable the accessibility service. The app needs it to read key presses:

   - Select **Open accessibility settings** on the app screen, or open **Settings > Device Preferences > Accessibility**.
   - Turn on **TizenTube Button**.

10. Turn off battery optimization for the app, if your TV has this setting:

    - Select **Open battery optimization** on the app screen.
    - Set **TizenTube Button** to not optimized.
    - Many Android TVs do not have this screen. Then the app shows a short message and you can skip this step.

11. Enable global search for the search card:

    - Select **Open search settings** on the app screen, or open **Settings > Device Preferences > Google Assistant > Searchable items** (the path can be different on some devices).
    - Turn on **TizenTube Button**.

12. Select **Check again** on the app screen. All settings should show **ON**.

13. Press the YouTube button on the remote. TizenTube opens.

### Option B: Install with adb

1. Enable **Developer options** and **USB debugging** (or **Network debugging**) on the TV.

2. Connect `adb` to the TV:

   ```sh
   adb connect <TV-IP>:5555
   ```

   Accept the debugging prompt on the TV screen.

3. Install the APK:

   ```sh
   adb install -r app-debug.apk
   ```

4. Enable the accessibility service, battery optimization (if present) and global search, as in Option A, steps 9 to 11.

### Uninstall

From the TV:

1. Open **Settings > Apps** (on some TVs: **Settings > Device Preferences > Apps**).
2. Select **TizenTube Button**.
3. Select **Uninstall**, then confirm.

With adb:

```sh
adb uninstall id.web.ilham.tizentubebutton
```

## Build

### Requirements

- [Android SDK](https://developer.android.com/studio) with `adb` (Android Platform Tools).
- JDK 17 or later for the Gradle build.

### Steps

1. Clone the repository:

   ```sh
   git clone https://github.com/<your-user>/TizenTubeButton.git
   cd TizenTubeButton
   ```

2. Build the debug APK:

   ```sh
   ./gradlew assembleDebug
   ```

   On Windows, use `gradlew.bat assembleDebug`.

3. Find the APK at:

   ```sh
   app/build/outputs/apk/debug/app-debug.apk
   ```

4. Copy the APK to the TV with Option A or Option B above.

### Release build

The release build is signed only when a `keystore.properties` file exists in the project root. This file is ignored by git. Create it with these keys:

```properties
storeFile=release-keystore.jks
storePassword=<your password>
keyAlias=<your alias>
keyPassword=<your password>
```

Then build and find the signed APK at `app/build/outputs/apk/release/TizenTubeButton-<version>.apk` (for example, `TizenTubeButton-1.3.apk`):

```sh
./gradlew assembleRelease
```

Keep the keystore and the passwords safe. You need the same keystore for each update. Without `keystore.properties`, the release APK is unsigned.

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE).
