# CLAUDE.md

This file gives guidance for AI coding agents that work in this repository.

## Project

TizenTube Button is an Android TV app that makes the remote's YouTube button (`F1`) open TizenTube (`io.gh.reisxd.tizentube.cobalt`). It also adds a TizenTube search card to Assistant global search.

- Language: Java
- Build: Gradle (Android Gradle Plugin 9.5.3)
- Package: `id.web.ilham.tizentubebutton`
- Minimum SDK: 26, target SDK: 36, compile SDK: 37
- No third-party dependencies. Use the Android framework only.

## Layout

- `app/src/main/java/id/web/ilham/tizentubebutton/MainActivity.java` — launcher screen. It shows if the accessibility service, the Assistant search card and the energy optimization exemption are on, and opens the settings screens. The search status comes from `SearchManager.getSearchablesInGlobalSearch()`; no public API reads Google's "Searchable items" toggle, so the screen shows UNKNOWN when the TV does not report it. The battery status comes from `PowerManager.isIgnoringBatteryOptimizations()`; on Android TV the battery intents point to an empty stub and the list (Apps > Special app access > Energy optimization) has no intent, so the button opens the Apps screen and shows the path in a toast.
- `app/src/main/java/id/web/ilham/tizentubebutton/ButtonService.java` — accessibility service. It filters key events and opens TizenTube on `KEYCODE_F1`.
- `app/src/main/java/id/web/ilham/tizentubebutton/SearchActivity.java` — invisible activity. It turns a search query into a TizenTube search URL.
- `app/src/main/java/id/web/ilham/tizentubebutton/SearchProvider.java` — content provider. It returns the global search suggestion card.
- `app/src/main/AndroidManifest.xml` — components, intent filters, the `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` permission and the package queries (TizenTube, phone Settings, TV Settings).
- `app/src/main/res/layout/activity_main.xml` — launcher screen layout.
- `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml`, `res/drawable/ic_launcher_foreground.xml`, `res/values/colors.xml` — adaptive launcher icon (minSdk 26, so no legacy icon): red background, white TV and play symbol.
- `app/src/main/res/drawable-nodpi/card.png` — TV banner and search card image (640x360): same red background and white TV and play icon as the app icon, with the text "TizenTube Button".
- `app/src/main/res/xml/button_service.xml` — accessibility service config (key event filtering).
- `app/src/main/res/xml/searchable.xml` — global search configuration.
- `app/src/main/res/values/strings.xml` — all user-visible text.

## Build and check

```sh
./gradlew assembleDebug
```

There are no unit or instrumentation tests. Check changes with a build.

## Conventions

- Keep the app dependency-free and small.
- Put user-visible text in `res/values/strings.xml`, not in Java code.
- The app must not collect data or add network permissions.
- If TizenTube is not installed, the app must not change the remote button behavior.
- The TizenTube package name is `io.gh.reisxd.tizentube.cobalt`. It is declared in the manifest `<queries>` and in `ButtonService.TARGET`.
- Bump `versionCode` and `appVersion` (used as `versionName`) in `app/build.gradle` for each release.
- The launcher screen must stay TV-friendly: focusable buttons, readable text sizes, and no network use.
