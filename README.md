# TizenTube Button

A small Android app for Android TV that makes the remote's YouTube button open TizenTube.

On many Android TV remotes (for example, the ZTERCR21), the YouTube button sends the `F1` key. The system uses it to open the stock YouTube app. This app catches that key first and opens the TizenTube app (`io.gh.reisxd.tizentube.cobalt`) instead.

It also adds a "Search on TizenTube" card to Assistant global search. When you select the card, it runs the same search in TizenTube.

## Features

- Opens TizenTube when you press the remote's YouTube button (`F1`).
- Keeps the normal button behavior when TizenTube is not installed.
- Adds a TizenTube search card to Assistant global search.
- Reads remote key presses only. It collects no data and has no network access.

## Requirements

- An Android TV device with Android 8.0 (API 26) or later.
- TizenTube installed with the package `io.gh.reisxd.tizentube.cobalt`.
- [Android SDK](https://developer.android.com/studio) with `adb` (Android Platform Tools).
- JDK 17 or later for the Gradle build.

## Build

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

## Install to the TV

1. Enable **Developer options** and **USB debugging** (or **Network debugging**) on the TV.

2. Connect `adb` to the TV:

   ```sh
   adb connect <TV-IP>:5555
   ```

   Accept the debugging prompt on the TV screen.

3. Install the APK:

   ```sh
   adb install -r app/build/outputs/apk/debug/app-debug.apk
   ```

4. Enable the accessibility service. The app needs it to read key presses:

   - Open **Settings > Device Preferences > Accessibility**.
   - Turn on **TizenTube Button**.

5. Enable global search for the search card:

   - Open **Settings > Device Preferences > Google Assistant > Searchable items** (the path can be different on some devices).
   - Turn on **TizenTube Button**.

6. Press the YouTube button on the remote. TizenTube opens.

To uninstall:

```sh
adb uninstall id.web.ilham.tizentubebutton
```

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE).
