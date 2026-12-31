# Contributing to YumaPlayer Desktop

Thanks for taking the time to improve YumaPlayer Desktop. This repository is the standalone desktop edition for Linux and Windows, derived from [MuwMix/YumaPlayer](https://github.com/MuwMx/YumaPlayer). Android application code is not part of this repository; the shared pure-JVM modules (`core`, `flaccore`, `spotifycore`, `lyrics`, and the other modules listed in `desktop/settings.gradle.kts`) are kept because the desktop app depends on them.

## Before you start

- Search the existing [issues](https://github.com/proudcat8/YumaPlayerDesktop/issues) before opening a new one.
- Report bugs and request features through the issue templates.
- Do not paste cookies, access tokens, Spotify credentials, account identifiers, WebDAV passwords or real library data into issues, pull requests, commits or screenshots. Redact logs and use a guest profile or synthetic data for screenshots.
- Report security problems privately through [GitHub Security Advisories](https://github.com/proudcat8/YumaPlayerDesktop/security/advisories/new) instead of opening a public issue.
- Issues about the Android app belong in the upstream [MuwMx/YumaPlayer](https://github.com/MuwMx/YumaPlayer) tracker, not here.

## Reporting bugs

Please include:

- YumaPlayer Desktop version and build source (prebuilt release, AppImage, `.deb`, Windows ZIP or MSI, or a local build with commit hash). The version is shown in **Settings > About**.
- Operating system and version. On Linux include the desktop environment or window manager and whether the session is X11 or Wayland. On Windows include the Windows version and architecture.
- Whether you are signed in to YouTube Music, connected to Spotify, or using guest mode.
- `mpv --version`, `yt-dlp --version` and `ffmpeg -version` output when the bug involves playback, lossless streaming or downloads.
- Clear steps to reproduce, expected behavior, actual behavior and whether it happens every time.
- Relevant terminal output, `mpv` errors or stack traces with secrets removed.

## Suggesting features

Describe the problem you want solved before describing the implementation. Keep requests focused on the desktop app and explain how the feature should behave on Linux and Windows. If a feature also makes sense for Android, mention that it may need a separate upstream proposal.

## Code contributions

1. Fork the repository and create a branch from `main`, for example `fix/lossless-fallback` or `feat/queue-reorder`.
2. Follow the existing structure:
   - `desktop/src/main/kotlin/re/muwmix/yuma/desktop/` contains the desktop UI, state controller, playback, auth, sync and data layers.
   - `desktop/src/test/kotlin/` contains JUnit tests.
   - `desktop/packaging/` contains Linux and Windows packaging scripts and files.
   - Shared JVM modules live at the repository root and are included by `desktop/settings.gradle.kts`.
3. Keep changes consistent with the surrounding Kotlin style: four-space indentation, Compose state held in `AppState`/`AppController`, user-facing text in plain English strings, and no new Android dependencies or Android app modules.
4. Do not add analytics, advertising SDKs, telemetry, automatic crash reporting or background network calls that are not tied to a feature the user enabled.
5. Update documentation when behavior, settings paths, packaging or data locations change. Use ASCII in docs and UI text; do not add emojis.
6. Run the build and tests before opening a pull request:

```bash
./gradlew -p desktop :test --console=plain
./gradlew -p desktop createDistributable --console=plain
```

If your change affects playback, also run the app and verify real playback with `mpv` and `yt-dlp` available on the machine. If your change affects packaging, run the Linux packaging script or the Windows packaging task when possible.

## Pull requests

A good pull request:

- Explains what changed and why, and links related issues.
- Keeps unrelated refactors out of the diff.
- Includes tests for data, sync, resolver, filter or controller logic where practical.
- Lists the platforms and package types you actually tested, and notes anything you could not test.
- Includes before/after screenshots for visible UI changes, captured with a sanitized profile.
- Passes the desktop build and test commands above.

Upstream changes that also apply to YumaPlayer's Android app or shared modules should be proposed separately to [MuwMx/YumaPlayer](https://github.com/MuwMx/YumaPlayer). Do not push to upstream `main`.

## License

By contributing, you agree that your contributions are licensed under the GNU General Public License v3.0, the same license as the rest of the repository.
