# YumaPlayer Desktop Privacy Notice

Last updated: 2026-12-31

## Scope

This notice covers YumaPlayer Desktop for Linux and Windows in this repository. It describes what the app stores on your computer, what it sends to external services when you use specific features, and the security limitations of the current implementation.

It is based on the current source code and build configuration. It does not replace the privacy terms of YouTube or YouTube Music, Google, Spotify, Qobuz, Monochrome community servers, BetterLyrics, image and artwork hosts, or any sync destination, WebDAV server, proxy or LAN peer you configure.

## Privacy summary

- Library, history, settings and session data are stored locally as plain JSON files.
- The app has no advertising SDKs, analytics SDKs, telemetry or automatic crash reporting.
- The app has no automatic update checker.
- External services are contacted only when you browse, search, play, sign in, load lyrics or artwork, use lossless streaming, import from Spotify, or enable an integration you configured.
- Sync sends library and preference data only to a shared folder, WebDAV server or LAN peer that you configure. Android backup import reads local backup files you select or files found in scanned folders.
- LAN sync is unauthenticated and has important security limitations described below.

## Local data

### Locations

| OS | Config | Data | Cache |
| --- | --- | --- | --- |
| Linux | `~/.config/yuma-desktop` or `$XDG_CONFIG_HOME/yuma-desktop` | `~/.local/share/yuma-desktop` or `$XDG_DATA_HOME/yuma-desktop` | `~/.cache/yuma-desktop` or `$XDG_CACHE_HOME/yuma-desktop` |
| Windows | `%APPDATA%\YumaPlayer` | `%LOCALAPPDATA%\YumaPlayer` | `%LOCALAPPDATA%\YumaPlayer\Cache` |

The locations can be overridden with `YUMA_DESKTOP_CONFIG_DIR`, `YUMA_DESKTOP_DATA_DIR` and `YUMA_DESKTOP_CACHE_DIR`.

### What is stored

| File or directory | Contents | Why it is stored |
| --- | --- | --- |
| `config/settings.json` | Theme, appearance, playback, audio quality, equalizer, volume, queue-related preferences, lyrics and grid toggles, sync options, proxy URL, WebDAV URL and credentials, LAN sync settings, backup folder, Qobuz App ID, App Secret and token pool, Monochrome server list, provider order, and possibly legacy Last.fm fields restored from a backup | Preserve preferences and integrations |
| `config/accounts.json` | Saved YouTube Music account names, email addresses, channel handles, thumbnail URLs, session cookies, visitor data and data sync identifiers | Keep signed-in YouTube Music accounts working |
| `config/spotify.json` | Spotify username, display name, avatar URL, stored Login5 credential (base64), access token, client token and token expiry information | Keep a connected Spotify session working |
| `config/device_id.txt` | A random device identifier used in sync payloads | Distinguish sync devices |
| `config/last_android_import.txt` | Path, modification time and size of the last imported backup | Avoid importing the same backup repeatedly |
| `data/library.json` | Liked songs, local and remote playlists, recent searches, saved queue, shuffle order, imported YouTube history and last sync timestamp | Library and playback state |
| `data/history.json` | Listening history records with song ID, title, artist, album, thumbnail URL, play time, listened duration, completion state and source | Listening history and Stats screen |
| `data/flac_kv.json` | Cached values used by lossless providers, such as Qobuz tokens or credentials | Avoid repeated lossless authentication |
| `data/downloads/` | Reserved path for track downloads; the current desktop build does not create or use it for downloads | Forward compatibility with shared storage paths |
| `cache/artwork/` | Downloaded album, playlist and account artwork | Faster rendering and offline artwork display |
| `cache/mori_cipher/` | Cached cipher or player JavaScript data from the shared InnerTube stack | Faster stream resolution |

The app also keeps recent lists in memory while running. Configuration files are written with an atomic rename where the filesystem supports it, but they are not encrypted.

## Data sent to external services

The app contacts a service only when a feature needs it. Headers and identifiers such as IP address, user agent and, where applicable, session cookies and tokens are necessarily visible to the remote server.

| Service or feature | Data that may be sent | When it happens |
| --- | --- | --- |
| YouTube Music, Google and YouTube | Search queries, browsing and playlist requests, playback requests, history sync requests, visitor data, data sync IDs, cookies and account identifiers | When you browse, search, play, sign in, sync your YouTube Music account or load account data |
| Google sign-in | Credentials you type, plus browser or WebView traffic | When you choose to sign in through an external Chromium-based browser profile or the JavaFX WebView fallback |
| Monochrome community servers | Track title, artist, album, duration and other track matching metadata, plus server credentials or session values | When Monochrome lossless streaming is enabled and used |
| Qobuz and QBDLX-style endpoints | Track metadata, Qobuz App ID, App Secret, token pool values or account tokens | When Qobuz lossless streaming is enabled and used |
| Spotify | Email address, verification code flow, Login5 and client tokens, playlist and track metadata, and track search queries used for matching | When you connect Spotify or import and match Spotify playlists |
| BetterLyrics | Song title, artist, album and duration | When lyrics are loaded in the full player |
| Image and artwork hosts referenced by YouTube Music or imported metadata | Image requests, IP address and user agent | When artwork is displayed or cached |
| Configured HTTP or SOCKS proxy | All app HTTP traffic that uses the proxy setting | When proxy support is enabled |
| External links | Your browser's normal request data | When you open GitHub, upstream project links, Telegram or donation links from the app |

The shared JVM modules include clients for additional lyrics providers, Last.fm, ShazamKit and Canvas, but the current desktop UI only calls BetterLyrics for lyrics, Monochrome/Qobuz via the lossless registry, Spotify for connection and import, and InnerTube for YouTube Music. If a future build enables other shared clients, this notice should be updated with the same release.

## Sync and backups

### Shared folder, WebDAV and LAN sync

Sync exchanges a JSON payload named `yuma-sync.json` (or the same payload over LAN endpoints). The payload contains:

- Liked songs, local playlists and listening history.
- Equalizer settings.
- A subset of library and playback settings: explicit filter, video filter, audio quality, lossless toggle, FLAC quality, provider order, theme mode, lyrics visibility and grid view.
- A device ID and timestamp.

The sync payload does not include YouTube cookies, Spotify credentials, WebDAV credentials, proxy settings or Qobuz credentials. Treat sync destinations as sensitive storage anyway, because playlists and listening history reveal your activity.

- **Folder sync:** reads and writes `yuma-sync.json` in the folder you choose. Data leaves your machine only through that folder and whatever tool syncs it (Syncthing, Nextcloud, Dropbox, Drive and similar).
- **WebDAV:** sends the payload and HTTP Basic Authorization credentials to the URL you enter. Use HTTPS for WebDAV; if you enter an `http://` URL, credentials and payload travel without transport encryption.
- **LAN peer and server:** when enabled, the app binds an HTTP server on all interfaces on the configured port (47832 by default) and serves `/yuma/sync`, `/yuma/sync.json` and `/yuma/ping`. The server has no authentication, no TLS and sends `Access-Control-Allow-Origin: *`. Anyone who can reach the port can read the sync payload or POST a payload that the app merges into your library. Enable LAN sync only on a trusted network that you control, and do not forward the port from the internet.

### Android backup import

You can import a YumaPlayer/ArchiveTune backup manually with the file picker, or enable **Auto-import Android backup** (enabled by default). The importer reads local `.backup`, `.zip` or `.json` files. A full Android backup can contain `settings.xml`, `song.db`, `spotify_login5.json`, liked songs, playlists, history, equalizer settings, YouTube cookies, visitor data, account identifiers and Spotify credentials. Imported data is merged into the desktop app's local JSON files.

When auto-import is enabled, the app scans your configured Android backup folder and sync folder. If neither folder is configured, it scans `Downloads`, `Sync`, `Nextcloud`, `Dropbox`, `Google Drive`, `OneDrive` and your home directory for recent `.zip`, `.json` or `.backup` files whose names contain `yuma`, `archivetune` or `backup`. The app does not upload those files anywhere as part of the scan, but the scanning behavior can read file names and metadata in those folders.

Backup files and archive contents should be protected like passwords. Delete old backups that you no longer need.

## Local security and limitations

- **Plain-text storage:** `accounts.json`, `spotify.json`, `settings.json`, `flac_kv.json`, library and history files are plain JSON without application-level encryption. Anyone with access to your OS account or file backups can read session cookies, tokens, WebDAV passwords, Qobuz secrets and listening data. Rely on OS account protection, disk encryption and filesystem permissions.
- **Browser sign-in:** the external-browser flow launches a Chromium-based browser with a temporary profile under the system temp directory and local DevTools port, then closes it and removes the temporary profile. An embedded JavaFX WebView fallback is available when no compatible browser is found. Session cookies captured from either flow are saved in `accounts.json`.
- **Proxy support:** when enabled, requests are routed through the HTTP or SOCKS proxy you enter, which can see URLs and metadata. Some native or third-party components may not honor the proxy setting.
- **No certificate pinning:** the app relies on the platform trust store and the Java networking stack for HTTPS connections.
- **No sandboxing:** the app runs with your desktop user's permissions and can read files you point it to, including backup folders and sync folders.
- **Screenshots and logs:** UI screens, diagnostic logs and exported backups may contain your account name, playlists, history, file paths or secrets. Redact them before sharing.

## Data retention and deletion

Data stays on your computer until you delete it. You can:

- Clear artwork and cipher caches with **Settings > Playback & library > Clear cache**.
- Reset local settings, library, history, accounts and Spotify session with **Settings > Playback & library > Reset all data**.
- Delete `yuma-sync.json` from your sync folder or WebDAV destination.
- Remove the config, data and cache directories listed above after closing the app.

Uninstalling the app or removing an app image does not necessarily delete your config, data or cache directories.

## Notifications and permissions

The Linux and Windows app does not request runtime permissions such as location, contacts, camera, microphone or audio recording. It uses your normal desktop account, reads and writes its own config, data and cache directories, opens the file picker when you choose a backup, and launches `mpv`, `yt-dlp`, `ffmpeg` and your browser or JavaFX WebView for the features that need them.

## Changes

This notice may be updated when the app's storage, networking or integrations change. The date at the top records the latest revision.

## Contact

For privacy questions, open an issue at [proudcat8/YumaPlayerDesktop](https://github.com/proudcat8/YumaPlayerDesktop/issues) without including secrets or personal library data. For security vulnerabilities, use [GitHub Security Advisories](https://github.com/proudcat8/YumaPlayerDesktop/security/advisories/new).
