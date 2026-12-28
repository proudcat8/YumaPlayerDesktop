# YumaPlayer Desktop

Cross-platform desktop companion to the Android YumaPlayer app, built with Compose Multiplatform for Desktop and sharing the pure-JVM parts of the Android project (InnerTube client, lossless providers, Spotify core, lyrics providers, cipher runtime, and more).

- **Platforms:** Linux (X11 or Wayland) and Windows. The UI mirrors the Android app: onboarding, login/signup, Home, Search, Library, Stats, Settings, full player with queue/lyrics/equalizer/related, mini player, and the same Yuma styling and animations.
- **Playback:** YouTube Music streaming through the shared InnerTube/FLAC stack with automatic `yt-dlp` fallback, powered by `mpv` over JSON IPC. Equalizer, preamp, limiter, volume, queue, shuffle, repeat and sleep timer apply to real playback.
- **Accounts:** YouTube Music login through an external browser (Chromium remote debugging) with a JavaFX WebView fallback and cookie-paste fallback; Spotify Web API import and email-code login; multiple saved accounts.
- **Sync & backup:** Android `.backup` import (accounts, cookies, liked songs, playlists, history, Spotify session/name, equalizer, onboarding), library sync against the YouTube Music account, and two-way sync through a shared folder (Syncthing/Nextcloud/Dropbox/Drive), WebDAV, or LAN HTTP (`47832`) with phone peers.
- **Data:** playlists, liked songs, history, equalizer, settings and Spotify session are stored locally and included in sync payloads.

## Requirements

### Linux

Runtime (not bundled):

```bash
# Arch
sudo pacman -S mpv yt-dlp ffmpeg
# Debian/Ubuntu
sudo apt install mpv yt-dlp ffmpeg
```

The packaged app image ships its own Java runtime. GTK 3, X11 libraries, ALSA/PulseAudio and fontconfig come from the desktop environment.

### Windows

- Build on Windows with JDK 21 (required for `jpackage` MSI/EXE output).
- Put `mpv.exe` and `yt-dlp.exe` on `PATH` (and `ffmpeg.exe` for best audio-merging support).
- Build the app image with `.\gradlew.bat -p desktop createDistributable`, or MSI/EXE with `packageMsi` / `packageExe` (requires [WiX Toolset 3](https://wixtoolset.org/)).
- The GitHub Actions workflow [`.github/workflows/desktop.yml`](../.github/workflows/desktop.yml) builds and uploads Linux (tarball + `.deb`) and Windows (portable `.zip` + `.msi`) artifacts on every push that touches the desktop app, and can also be started manually with **workflow_dispatch**.

## Build

From the repository root:

```bash
./gradlew -p desktop :test                 # unit tests
./gradlew -p desktop createDistributable   # self-contained app image (bundled runtime)
```

The output app image is written to `desktop/build/compose/binaries/main/app/YumaPlayer`:

- Linux: `.../YumaPlayer/bin/YumaPlayer`
- Windows: `.../YumaPlayer/YumaPlayer.exe`

Java 21 is used as the toolchain; Gradle may provision it if it is not installed locally.

## Install on Linux

### User-local install (no root, adds app menu entry)

```bash
desktop/packaging/linux/install-local.sh
```

This copies the app image to `~/.local/lib/yumaplayer`, adds `~/.local/bin/yumaplayer`, installs hicolor icons into `~/.local/share/icons/hicolor`, and installs `~/.local/share/applications/yumaplayer.desktop` so **YumaPlayer** appears in the application menu. Remove it with:

```bash
desktop/packaging/linux/install-local.sh --uninstall
```

Use `PREFIX=/some/prefix` to install elsewhere.

### Tarball and `.deb`

```bash
desktop/packaging/linux/build-packages.sh
```

Outputs:

- `desktop/build/packages/YumaPlayer-1.3.0-linux-x86_64.tar.gz` — portable app image; extract and run `YumaPlayer/bin/YumaPlayer`.
- `desktop/build/packages/YumaPlayer_1.3.0_amd64.deb` — installs `/usr/lib/yumaplayer`, `/usr/bin/yumaplayer`, icons and a menu entry. The script builds the `.deb` with `ar`/`tar`, so it does not require `dpkg-deb` on the build host.

### AUR

PKGBUILD and `.SRCINFO` live in `desktop/packaging/aur/`. They build the app image from the tagged source release and install it under `/usr/lib/yumaplayer` with `/usr/bin/yumaplayer`, icons, and `/usr/share/applications/yumaplayer.desktop`.

## Restore your phone data

1. On Android, create a Yuma backup (Settings → Sync & Backup).
2. On the desktop onboarding screen, choose **Restore from backup** and pick the `.backup` file.
3. Go to **Settings → Sync & Backup** to enable the same shared folder, WebDAV server, or LAN sync used on the phone. The desktop app scans configured sync folders for new Android backups automatically and merges playlists, listening stats, equalizer and account data.

## Data locations

| OS | Config | Data |
| --- | --- | --- |
| Linux | `~/.config/yuma-desktop` (or `$XDG_CONFIG_HOME/yuma-desktop`) | `~/.local/share/yuma-desktop` (or `$XDG_DATA_HOME/yuma-desktop`) |
| Windows | `%APPDATA%\YumaPlayer` | `%LOCALAPPDATA%\YumaPlayer` |

Override with `YUMA_DESKTOP_CONFIG_DIR`, `YUMA_DESKTOP_DATA_DIR`, and `YUMA_DESKTOP_CACHE_DIR`.

## Notes and current limitations

- `mpv` and `yt-dlp` are external runtime dependencies. InnerTube playback occasionally reports no audio formats for a track; the resolver then falls back to `yt-dlp -f bestaudio/best -g`.
- Lossless providers are configured in **Settings → Lossless providers** (Qobuz credentials/token pool and Monochrome servers). If a provider fails or is unavailable, playback falls back to the next provider and then the YouTube Music stream.
- Google login opens an external Chromium-based browser profile for cookie capture. Spotify interactive login uses the email-code flow (Spotify may rotate its client hashes). Importing from an Android backup restores an existing YouTube and Spotify session without re-entering codes.
- Live phone→desktop push requires the phone to upload to a shared folder/WebDAV/peer LAN endpoint; there is no proprietary cloud relay.

## License

GPL-3.0. See [LICENSE](../LICENSE).
