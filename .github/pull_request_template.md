# Pull Request

## Summary

<!-- Describe the change in two to five sentences. -->

## Cause

<!-- For bug fixes: explain the verified root cause. For features or refactors: write N/A. -->

## Linked Work

- Closes:
- Related:

## Change Type

- [ ] Feature
- [ ] Bug fix
- [ ] UI or UX
- [ ] Playback or audio
- [ ] Lyrics
- [ ] Library or playlists
- [ ] Sync or backup
- [ ] Accounts or integrations
- [ ] Packaging or CI
- [ ] Documentation

## Affected Areas

- [ ] `desktop` UI
- [ ] `desktop` state, data or sync
- [ ] `desktop` playback or auth
- [ ] `desktop` packaging or workflow
- [ ] Shared modules (`core`, `flaccore`, `spotifycore`, `lyrics`, other pure-JVM modules)
- [ ] Documentation or templates
- [ ] Other:

## Tested On

<!-- List what you actually tested, for example Arch Linux Wayland self-built, Linux .deb, or Windows ZIP. -->

- Platform and session type:
- Package or build type:
- Playback tested with mpv and yt-dlp (yes/no):
- Tests run:

## Not Covered

<!-- List what was not tested, out of scope, or known limitations. -->

## Screenshots or Recordings

<!-- Required for visible UI changes. Use a sanitized profile and synthetic data. -->

| Before | After |
| --- | --- |
|  |  |

## Checklist

- [ ] `./gradlew -p desktop :test --console=plain` passes.
- [ ] `./gradlew -p desktop createDistributable --console=plain` succeeds when build or packaging changed.
- [ ] The change is limited to the desktop app and its existing pure-JVM dependencies; no Android app code or Android build plugins were added.
- [ ] No cookies, tokens, credentials, account identifiers or real library data are included in code, logs, commits or screenshots.
- [ ] Documentation and privacy notes were updated when behavior, settings paths, storage or networking changed.
- [ ] No emojis were added to code, UI strings, documentation or commit messages.
