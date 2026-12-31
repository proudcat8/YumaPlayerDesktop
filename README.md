<div align="center">

<img src="desktop/src/main/resources/icons/yuma.png" width="160" height="160" alt="YumaPlayer Desktop icon" />

# YumaPlayer Desktop

**A standalone desktop music player for Linux and Windows.**<br />
YouTube Music, lossless FLAC streaming, Spotify import, lyrics, playlists, listening stats and a mobile-style interface built with Compose Multiplatform.

[![Build Desktop](https://github.com/proudcat8/YumaPlayerDesktop/actions/workflows/desktop.yml/badge.svg)](https://github.com/proudcat8/YumaPlayerDesktop/actions/workflows/desktop.yml)
[![License: GPL-3.0](https://img.shields.io/badge/License-GPL--3.0-ED5564?style=for-the-badge&logo=gnu&logoColor=white&labelColor=1e1e1e)](LICENSE)
[![Platforms](https://img.shields.io/badge/Platforms-Linux%20%7C%20Windows-8a929e?style=for-the-badge&labelColor=1e1e1e)](#download-and-install)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.4-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white&labelColor=1e1e1e)](#build-from-source)

[Showcase](#showcase) | [Features](#features) | [Download and install](#download-and-install) | [Usage](#usage) | [Build from source](#build-from-source) | [Privacy](PRIVACY.md) | [Contributing](CONTRIBUTING.md)

</div>

---

## About

YumaPlayer Desktop is the standalone desktop edition of [YumaPlayer](https://github.com/MuwMx/YumaPlayer), maintained here as a desktop-first fork by [proudcat8](https://github.com/proudcat8). It is an independent Linux and Windows app, not an Android companion: you do not need an Android phone, an emulator, or the Android app to install and use it. Like Spotify's desktop and mobile clients, the two editions can optionally share data, but each runs on its own.

The app keeps the mobile interface language that makes Yuma feel familiar: pill buttons, tonal cards, floating chips, artwork-driven accent colors and the same onboarding, sign-in, Home, Search, Library, Stats, full player and Settings flow, adapted for a desktop window with a sidebar, keyboard shortcuts and desktop sync tools.

There are no ads and no analytics SDKs. Everything is stored locally unless you sign in or configure a sync destination. See [PRIVACY.md](PRIVACY.md) for details.

> Screenshots below use an isolated demo profile with synthetic library data.

---

## Showcase

<div align="center">
  <table>
    <tr>
      <td width="33%" align="center">
        <img src="assets/screenshots/home.png" alt="Home feed" width="100%" /><br />
        <sub><b>Home feed and mood chips</b></sub>
      </td>
      <td width="33%" align="center">
        <img src="assets/screenshots/search.png" alt="Search with filters" width="100%" /><br />
        <sub><b>Search with filters and results</b></sub>
      </td>
      <td width="33%" align="center">
        <img src="assets/screenshots/library.png" alt="Library grid" width="100%" /><br />
        <sub><b>Library grid and playlist management</b></sub>
      </td>
    </tr>
    <tr>
      <td width="33%" align="center">
        <img src="assets/screenshots/playlist.png" alt="Playlist detail" width="100%" /><br />
        <sub><b>Playlist detail with sort and search actions</b></sub>
      </td>
      <td width="33%" align="center">
        <img src="assets/screenshots/playlist-sort.png" alt="Playlist sort menu" width="100%" /><br />
        <sub><b>Playlist sorting: default, recency, title, artist, album, length</b></sub>
      </td>
      <td width="33%" align="center">
        <img src="assets/screenshots/playlist-search.png" alt="Search inside playlist" width="100%" /><br />
        <sub><b>Live search inside a playlist</b></sub>
      </td>
    </tr>
    <tr>
      <td width="33%" align="center">
        <img src="assets/screenshots/player.png" alt="Full player with lyrics" width="100%" /><br />
        <sub><b>Full player with lyrics, queue, equalizer and related tabs</b></sub>
      </td>
      <td width="33%" align="center">
        <img src="assets/screenshots/settings.png" alt="Settings hub" width="100%" /><br />
        <sub><b>Mobile-style Settings hub</b></sub>
      </td>
      <td width="33%" align="center">
        <img src="assets/screenshots/appearance.png" alt="Appearance settings" width="100%" /><br />
        <sub><b>Appearance, motion and artwork accents</b></sub>
      </td>
    </tr>
  </table>
</div>

---

## Features

### Playback and audio

- Real playback through `mpv` over JSON IPC, with the stream resolved by the shared YumaPlayer InnerTube stack and automatic `yt-dlp` fallback.
- Lossless FLAC streaming through Monochrome and Qobuz providers, with configurable provider order and graceful fallback to YouTube Music audio.
- Audio quality presets, stream client selection (Web Remix, Android VR, iOS, TV), explicit-content filter and music-video filter.
- Queue management, shuffle, repeat off/all/one, volume, seek, sleep timer and persistent queue across restarts.
- 10-band equalizer with presets, bass boost, preamp and limiter, applied live to the `mpv` audio filter chain.
- Lyrics loaded from BetterLyrics, with the shared lyric provider modules kept available for other sources.

### Library and discovery

- YouTube Music Home feed with mood chips, refresh and a guest-friendly fallback.
- Search-as-you-type suggestions, filters for songs, videos, albums, artists and playlists, recent searches and load-more results.
- Liked songs, remote YouTube Music playlists and local playlists in one Library, with grid and list layouts.
- Playlist creation, renaming, deletion and add-to-playlist dialogs, plus local playlist search and sorting by default order, recently added, title, artist, album or longest first.
- Artist, album, playlist and Spotify import detail pages with playable track lists.
- Spotify connection through the email-code flow and one-click matching of Spotify playlists to YouTube Music tracks.
- Listening history and Stats: listening time, plays, unique songs, artists and top charts from on-device history.

### Desktop integration

- Full player with artwork, transport controls, lyrics, queue, equalizer and related tabs, plus a compact bottom player bar on every screen.
- Mobile-style Settings hub with dedicated screens for Account & integrations, Appearance, Playback & library, Sync & backup, Network & services and About.
- Dark, light and system themes; dynamic accent colors derived from the current artwork; toggleable animations; grid/list library preference; lyrics visibility toggle.
- Proxy support for HTTP and SOCKS5 proxies.
- Multi-account switching for YouTube Music accounts.

### Sync and migration

- Two-way sync of liked songs, playlists (including local playlists), history, equalizer and selected settings through a shared folder (Syncthing, Nextcloud, Dropbox, Drive), WebDAV, or a LAN HTTP peer on port 47832. LAN sync is unauthenticated, so use it only on a trusted network; see [PRIVACY.md](PRIVACY.md).
- Optional import of Android YumaPlayer/ArchiveTune `.backup` files, including accounts, liked songs, playlists, history, equalizer and Spotify credentials, with an optional watched backup folder for automatic imports.
- YouTube Music liked songs and playlists sync directly against your signed-in account.

---

## Download and install

YumaPlayer Desktop is distributed as a self-contained app image with its own Java runtime, so end users do not need to install Java. Prebuilt Linux and Windows packages are published on [GitHub Releases](https://github.com/proudcat8/YumaPlayerDesktop/releases/latest):

- **Linux:** `.deb` package and portable `.tar.gz` archive
- **Windows:** `.msi` installer and portable `.zip` archive

Runtime requirements on both platforms:

- `mpv`
- `yt-dlp`
- `ffmpeg` (recommended for the best audio-merging support)
- A normal desktop session: X11 or Wayland on Linux, Windows 10 or newer on Windows

If playback reports `No playable stream found`, update to the latest release and make sure `yt-dlp` is installed and on your `PATH`. The stream resolver falls back to `yt-dlp` when YouTube's InnerTube endpoints return no audio format.

### Linux

The fastest install from a clone is:

```bash
git clone https://github.com/proudcat8/YumaPlayerDesktop.git
cd YumaPlayerDesktop
./install.sh
```

`install.sh` checks for `mpv`, `yt-dlp`, `ffmpeg` and Java, installs missing packages through `pacman`, `apt-get`, `dnf` or `zypper` when available, builds the app image and installs it for your user under `~/.local` without root. When it finishes, launch **YumaPlayer** from the application menu or run `yumaplayer`. Pass `--skip-deps` to skip system package installation, `--no-tests` to skip the unit tests, or `--uninstall` to remove the user install.

To install dependencies and build manually:

```bash
# Arch
sudo pacman -S mpv yt-dlp ffmpeg
# Debian / Ubuntu
sudo apt install mpv yt-dlp ffmpeg

./gradlew -p desktop :test createDistributable --console=plain
desktop/packaging/linux/install-local.sh
```

The installer copies the app image to `~/.local/lib/yumaplayer`, creates `~/.local/bin/yumaplayer`, installs hicolor icons and adds `~/.local/share/applications/yumaplayer.desktop`. Remove it with:

```bash
desktop/packaging/linux/install-local.sh --uninstall
```

To create a portable tarball and a Debian package:

```bash
desktop/packaging/linux/build-packages.sh
```

Outputs are written to `desktop/build/packages/`:

- `YumaPlayer-1.3.1-linux-x86_64.tar.gz`
- `YumaPlayer_1.3.1_amd64.deb`

Arch packaging files (PKGBUILD and `.SRCINFO`) live in [`desktop/packaging/aur`](desktop/packaging/aur). The package is not submitted to the AUR by this repository automatically.

### Windows

Download the latest `.msi` installer (currently [`YumaPlayer-1.3.1.msi`](https://github.com/proudcat8/YumaPlayerDesktop/releases/download/v1.3.1/YumaPlayer-1.3.1.msi)) or the portable `.zip` from [Releases](https://github.com/proudcat8/YumaPlayerDesktop/releases/latest) and run it. Put `mpv.exe`, `yt-dlp.exe` and `ffmpeg.exe` on `PATH`; they are external playback dependencies and are not bundled in the installer.

To build the installer from source with JDK 21 and [WiX Toolset 3](https://wixtoolset.org/):

```powershell
.\gradlew.bat -p desktop :test createDistributable --console=plain
.\gradlew.bat -p desktop packageMsi --console=plain
```

The MSI is written under `desktop\build\compose\binaries\main\msi\`. The portable app image is written under `desktop\build\compose\binaries\main\app\YumaPlayer\`, and the [Build Desktop workflow](.github/workflows/desktop.yml) uploads the Windows `.zip`, `.msi`, Linux `.tar.gz` and `.deb`. Pushing a tag like `v1.3.1` publishes those files and `SHA256SUMS.txt` to a GitHub Release automatically.

---

## Usage

On first launch the onboarding introduces themes, playback quality, sync and backup restore. You can finish setup without an account and use Yuma in guest mode; sign in later when you want library sync.

### Accounts

- **YouTube Music:** open **Settings > Account & integrations**, choose **Sign in**, then **Continue with YouTube Music**. Sign-in opens a Chromium-based browser profile when available and falls back to a JavaFX WebView; you can also paste session cookies manually. Password entry stays in the sign-in page and only session cookies are stored by the app.
- **Spotify:** open **Settings > Account & integrations > Spotify > Connect** and sign in with the email verification code. Connected Spotify playlists can be imported from the Spotify dialog and matched against YouTube Music.
- **Guest mode:** search, stream, create local playlists, manage liked songs and play local data without signing in.

### Settings map

| Screen | What is inside |
| --- | --- |
| Settings > Account & integrations | YouTube Music account, saved accounts, sign-out, Spotify connect/disconnect |
| Settings > Appearance | Theme mode, dynamic color accents, animations, grid library view, lyrics visibility, listening stats shortcut |
| Settings > Playback & library | Audio quality, lossless streaming toggles, lossless quality, stream client, explicit/video filters, equalizer, lossless providers, storage and reset |
| Settings > Sync & backup | Sync status, automatic sync, Android backup auto-import and folder, folder sync, WebDAV, LAN sync, sync interval, manual backup import |
| Settings > Network & services | HTTP/SOCKS proxy and connection summary |
| Settings > About | Version, project links, credits and license |

### Keyboard shortcuts

| Shortcut | Action |
| --- | --- |
| `Ctrl+F` | Open Search |
| `Ctrl+Space` | Play or pause |
| `Ctrl+Left` / `Ctrl+Right` | Previous / next track |
| `Space` | Play or pause when no dialog or player overlay is open |
| `Esc` | Close the full player, dialog or detail view |

---

## Build from source

Requirements:

- JDK 21 (Gradle uses the Java 21 toolchain and can provision it if needed)
- Git
- For playback while testing: `mpv`, `yt-dlp` and `ffmpeg`

```bash
git clone https://github.com/proudcat8/YumaPlayerDesktop.git
cd YumaPlayerDesktop

./gradlew -p desktop :test --console=plain
./gradlew -p desktop createDistributable --console=plain
```

The app image is written to `desktop/build/compose/binaries/main/app/YumaPlayer`:

- Linux: `desktop/build/compose/binaries/main/app/YumaPlayer/bin/YumaPlayer`
- Windows: `desktop/build/compose/binaries/main/app/YumaPlayer/YumaPlayer.exe`

Run it directly from there, or use the Linux install script described above. On a headless Linux box or CI runner, playback smoke tests need a running PulseAudio/PipeWire socket and a supported display or Wayland compositor; the Gradle unit tests themselves run headless.

### Project layout

| Path | Purpose |
| --- | --- |
| `desktop/` | Compose Multiplatform desktop app: UI, state controller, mpv IPC player, stream resolver, sync manager, Android backup importer, packaging and tests |
| `core/`, `core/innertube/` | Shared pure-JVM InnerTube client, models and YouTube Music browsing/search/playback APIs |
| `flaccore/` | Lossless provider registry, Monochrome/Qobuz clients, rate limiting and stream resolution |
| `spotifycore/` | Spotify GraphQL/auth/login clients used for Spotify connection and playlist import |
| `lyrics/` | Pure-JVM lyric providers |
| `lastfm/`, `shazamkit/`, `canvas/`, `cipher-api/`, `morideobfuscator/`, `moriextractor/` | Shared pure-JVM support modules kept as dependencies of the desktop build |

There is no Android application module, manifest, Gradle Android plugin or APK build in this repository. The Android edition lives upstream at [MuwMx/YumaPlayer](https://github.com/MuwMx/YumaPlayer).

For desktop-specific packaging, Windows notes, data paths and limitations, see [`desktop/README.md`](desktop/README.md).

---

## Privacy

YumaPlayer Desktop stores its data locally in `~/.config/yuma-desktop` and `~/.local/share/yuma-desktop` on Linux (or `%APPDATA%\YumaPlayer` and `%LOCALAPPDATA%\YumaPlayer` on Windows). Optional sync uploads data only to destinations you configure. Read [PRIVACY.md](PRIVACY.md) for the full list of stored data, network endpoints and security notes.

---

## Contributing

Issues, fixes and focused pull requests are welcome. Read [CONTRIBUTING.md](CONTRIBUTING.md) before opening a PR, and use the issue templates for bug reports and feature requests. Please do not paste cookies, tokens, account identifiers or real library data into issues or screenshots.

Upstream YumaPlayer is developed at [MuwMx/YumaPlayer](https://github.com/MuwMx/YumaPlayer); changes that also apply to the Android app should be proposed there separately.

---

## Credits

- [YumaPlayer](https://github.com/MuwMx/YumaPlayer) by MuwMix for the original app, shared modules and visual language.
- [ArchiveTune](https://github.com/rukamori/ArchiveTune) for the playback foundation and settings base that inspired YumaPlayer.
- [Meld](https://github.com/FrancescoGrazioso/Meld) for Spotify hybrid integration ideas.
- [Mochy Music](https://github.com/realidkroo/Mochy-Music) for theme and visual component ideas.
- [Stash](https://github.com/rawnaldclark/Stash) for lossless FLAC streaming ideas.
- [Metrolist](https://github.com/mostafaalagamy/Metrolist) and [SimpMusic](https://github.com/maxrave-dev/SimpMusic) for early lyrics and UI ideas.
- [PixelPlayer](https://github.com/theovilardo/PixelPlayer) for queue and interaction ideas.
- [QBDLX](https://github.com/ImAiiR/QobuzDownloaderX) for the lossless streaming backend.
- [LRCLIB](https://lrclib.net/) and [BetterLyrics](https://better-lyrics.boidu.dev/) for open synced lyrics databases.
- [JetBrains Compose Multiplatform](https://www.jetbrains.com/lp/compose-multiplatform/), [mpv](https://mpv.io/), [yt-dlp](https://github.com/yt-dlp/yt-dlp), [Ktor](https://ktor.io/), [OkHttp](https://square.github.io/okhttp/) and the JavaFX and SQLite projects.

---

## License

Licensed under the **GNU General Public License v3.0 (GPL-3.0)**. You can copy, modify and redistribute the code as long as you keep copyright notices and release derivatives under the same license. See [LICENSE](LICENSE).

YumaPlayer is an independent third-party client and is not affiliated with, endorsed by, or sponsored by Google LLC, YouTube Music, or Spotify AB.
