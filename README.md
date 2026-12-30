# TizenTube Button

A small Android app for Android TV that makes the remote's YouTube button open TizenTube.

On many Android TV remotes (for example, the ZTERCR21), the YouTube button sends the `F1` key. The system uses it to open the stock YouTube app. This app catches that key first and opens the TizenTube app (`io.gh.reisxd.tizentube.cobalt`) instead.

It also adds a "Search on TizenTube" card to Assistant global search. When you select the card, it runs the same search in TizenTube.

## Features

- Opens TizenTube when you press the remote's YouTube button (`F1`).
- Keeps the normal button behavior when TizenTube is not installed.
- Adds a TizenTube search card to Assistant global search.
- Has a launcher banner that matches the app icon, with the text "TizenTube Button".
- Has a small screen that shows if the accessibility service, the search card and the energy optimization exemption are on, with buttons to open the settings.
- Reads remote key presses only. It collects no data and has no network access.

## Install to the TV

Install the app with `adb`. On the test TV (ZTE B866F, Android TV 14), installing the APK from a file manager did not work.

### Requirements

- An Android TV device with Android 8.0 (API 26) or later.
- TizenTube installed with the package `io.gh.reisxd.tizentube.cobalt`.
- The APK file, `TizenTubeButton.apk`.
- A computer with `adb` ([Android SDK Platform Tools](https://developer.android.com/tools/releases/platform-tools)).
- The TV and the computer on the same network.

### Connect adb over Wi-Fi

First, turn on developer options on the TV:

1. Open **Settings > System > About**.
2. Select **Android TV OS build** 7 times. The TV says that you are a developer.
3. Open **Settings > System > Developer options**. The menu names and positions can be different on your TV.

Then use one of these two methods.

**Wireless debugging (Android 11 or later)**

1. In **Developer options**, turn on **Wireless debugging**.
2. Open **Wireless debugging** and select **Pair device with pairing code**. The TV shows a code and an address with a pairing port.
3. On the computer, pair with that address. You do this only once for each computer:

   ```sh
   adb pair <TV-IP>:<PAIRING-PORT>
   ```

   Type the pairing code when `adb` asks for it.

4. Go back to the **Wireless debugging** screen. Read the **IP address & port** value. This port is different from the pairing port, and it can change after the TV restarts.
5. Connect:

   ```sh
   adb connect <TV-IP>:<PORT>
   ```

**Network debugging (port 5555)**

Some TVs have **USB debugging** or **Network debugging** and no **Wireless debugging** menu. Turn it on, then connect:

```sh
adb connect <TV-IP>:5555
```

Accept the debugging prompt on the TV screen.

**Check the connection**

```sh
adb devices
```

The TV must show as `device`. If `adb` lists more than one device, add `-s <TV-IP>:<PORT>` after `adb` in each command below.

### Commands to install and set up

Run these commands in order.

1. Install the APK. If you downloaded a release file, use its name, for example `TizenTubeButton-1.4.apk`:

   ```sh
   adb install -r TizenTubeButton.apk
   ```

2. Read the accessibility services that are on now:

   ```sh
   adb shell settings get secure enabled_accessibility_services
   ```

3. Enable the TizenTube Button service. This setting is a list, so a new value replaces the old one.

   If step 2 showed `null` or an empty line:

   ```sh
   adb shell settings put secure enabled_accessibility_services id.web.ilham.tizentubebutton/.ButtonService
   ```

   If step 2 showed other services, keep them. Add the new service after a colon:

   ```sh
   adb shell settings put secure enabled_accessibility_services <OLD-VALUE>:id.web.ilham.tizentubebutton/.ButtonService
   ```

4. Turn accessibility on:

   ```sh
   adb shell settings put secure accessibility_enabled 1
   ```

5. Turn off energy optimization for the app:

   ```sh
   adb shell dumpsys deviceidle whitelist +id.web.ilham.tizentubebutton
   ```

6. Open the app:

   ```sh
   adb shell am start -n id.web.ilham.tizentubebutton/.MainActivity
   ```

7. Enable global search for the search card. There is no `adb` command for this switch. Select **Open search settings** on the app screen, then turn on **TizenTube Button** under **Searchable items**.

8. Select **Check again** on the app screen. All settings should show **ON**.

9. Press the YouTube button on the remote. TizenTube opens.

### Set up from the TV menus

You can use the TV menus instead of steps 3 to 5:

- **Accessibility service:** select **Open accessibility settings** on the app screen and turn on **TizenTube Button**.
- **Energy optimization:** open **Settings > Apps > Special app access > Energy optimization**. Set **TizenTube Button** to **Not optimized**. The **Open energy optimization** button on the app screen opens the **Apps** screen for you.

### Uninstall

```sh
adb uninstall id.web.ilham.tizentubebutton
```

Or, on the TV, open **Settings > Apps**, select **TizenTube Button**, then select **Uninstall**.

## Build

### Requirements

- [Android SDK](https://developer.android.com/studio).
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
   app/build/outputs/apk/debug/TizenTubeButton.apk
   ```

4. Install the APK with the [commands above](#commands-to-install-and-set-up).

### Release build

The release build is signed only when a `keystore.properties` file exists in the project root. This file is ignored by git. Create it with these keys:

```properties
storeFile=release-keystore.jks
storePassword=<your password>
keyAlias=<your alias>
keyPassword=<your password>
```

Then build and find the signed APK at `app/build/outputs/apk/release/TizenTubeButton-<version>.apk` (for example, `TizenTubeButton-1.4.apk`):

```sh
./gradlew assembleRelease
```

Keep the keystore and the passwords safe. You need the same keystore for each update. Without `keystore.properties`, the release APK is unsigned.

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE).
