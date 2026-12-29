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

- `app/src/main/java/id/web/ilham/tizentubebutton/ButtonService.java` — accessibility service. It filters key events and opens TizenTube on `KEYCODE_F1`.
- `app/src/main/java/id/web/ilham/tizentubebutton/SearchActivity.java` — invisible activity. It turns a search query into a TizenTube search URL.
- `app/src/main/java/id/web/ilham/tizentubebutton/SearchProvider.java` — content provider. It returns the global search suggestion card.
- `app/src/main/AndroidManifest.xml` — components, intent filters and the TizenTube package query.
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
- Bump `versionCode` and `versionName` in `app/build.gradle` for each release.
