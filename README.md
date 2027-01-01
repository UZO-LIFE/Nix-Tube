<div align="center">

  <img alt="Nix-Tube — Your video experience. Reimagined." src="Assets/branding/nix-tube-readme-banner.png" width="100%">

  <h3>Nix-Tube (launcher label: <strong>Nix</strong>) — a privacy-respecting YouTube and YouTube Music client for Android with a local recommendation engine.</h3>

  <p>
    <a href="https://github.com/UZO-LIFE/Nix-Tube/releases/latest"><b>Latest Release</b></a> ·
    <a href="https://github.com/UZO-LIFE/Nix-Tube/releases"><b>Downloads</b></a> ·
    <a href="License"><b>License: GPL-3.0</b></a> ·
    <a href="#acknowledgments"><b>Upstream Attribution</b></a>
  </p>

  <p>
    Nix-Tube is built with Jetpack Compose and Material 3 (forked from <a href="https://github.com/Flow-Tube/Flow">Flow</a>).<br>
    It includes FlowNeuro, a recommendation engine that runs entirely on your device — no accounts, no tracking, no data leaves your phone.
  </p>

</div>

<p align="center">
  <img alt="Personalise your experience" src="Assets/branding/feature-01.png" width="32%">
  <img alt="Explore video and music" src="Assets/branding/feature-02.png" width="32%">
  <img alt="Make it yours" src="Assets/branding/feature-03.png" width="32%">
</p>

---

## Why Nix-Tube?

Most open-source YouTube clients give you playback but no way to discover new content. You either use the official app and get tracked, or you use an alternative and lose recommendations entirely.

Nix-Tube gives you both. The local recommendation engine learns what you like by analyzing your watch behavior on your device. It never leaves your phone. You can inspect everything it knows about you, adjust it, or wipe it at any time.

---

## Features

### Video
- High-quality playback via ExoPlayer (Media3) with resolution switching (1080p, 720p, 480p, 360p)
- SponsorBlock — automatically skips sponsors, intros, outros, and filler
- DeArrow — replaces clickbait thumbnails and titles with community-sourced alternatives
- Return Youtube Dislike (RYD)
- Background playback — listen to audio with the screen off
- Picture-in-Picture — keep watching while using other apps
- Casting to smart TVs and streaming devices
- Playback speed control (0.25x to 2x)
- Video chapters with seek jumping
- Gesture controls for brightness, volume, and seeking
- Subtitles with customizable font size, color, and background
- Downloads with VP9, AV1, and standard format support
- Resume playback from where you left off

### Music
- Dedicated music player with album art and audio visualizations
- Queue management with add, remove, and reorder
- Shuffle and repeat (single/all)
- Persistent mini player across the app
- Synchronized lyrics display
- Fetches tracks from YouTube Music
- Playback speed control for music playback

### Recommendations (FlowNeuro Engine)
- Runs 100% on-device — no server, no telemetry, no account needed
- Learns from what you watch, skip, like, dislike, search for, and how long you watch
- Distinguishes weekday and weekend patterns, morning and night preferences
- Detects when you're getting bored of a topic and mixes in new content
- Prevents your feed from collapsing into the same 2-3 topics
- Surfaces related videos from your recent watches to create natural topic transitions
- Uses engagement signals (like-to-view ratios) to filter out low-quality content
- Full transparency dashboard — see what the algorithm knows and why it recommended something
- Export/import your entire recommendation profile as a file

### Library
- Local watch history
- Favorites and custom playlists
- Shorts feed with bookmarking
- Continue watching shelf
- Subscription management with cached feeds

### Privacy
- No Google account required
- No ads, analytics, or tracking
- All data stored locally on your device
- Import subscriptions and history from NewPipe, LibreTube, YouTube, and Flow backups
- Export or delete everything at any time

### Appearance
- Multiple Material 3 themes including Light, Dark, and OLED Black
- 31 selectable Nix-Tube launcher icons with adaptive and themed monochrome support
- Built entirely with Jetpack Compose and Material 3

---

## Screenshots

> The screenshots below are preserved from the upstream Flow project until fresh screenshots are captured from a built Nix-Tube APK.

<div align="center">
  <table>
    <tr>
      <td align="center"><b>Home Feed</b><br><img src="Assets/Home.jpeg" width="240"></td>
      <td align="center"><b>Video Player</b><br><img src="Assets/VideoPlayer.jpeg" width="240"></td>
      <td align="center"><b>Shorts</b><br><img src="Assets/Shorts.jpeg" width="240"></td>
    </tr>
  </table>
  <details>
    <summary><b>More screenshots</b></summary>
    <table>
      <tr>
        <td align="center"><b>Subscriptions</b><br><img src="Assets/Subscriptions.jpeg" width="240"></td>
        <td align="center"><b>Channel View</b><br><img src="Assets/Channel.jpeg" width="240"></td>
        <td align="center"><b>Playlist</b><br><img src="Assets/Playlist.jpeg" width="240"></td>
      </tr>
      <tr>
        <td align="center"><b>Music Hub</b><br><img src="Assets/Music.jpeg" width="240"></td>
        <td align="center"><b>Music Player</b><br><img src="Assets/MusicPlayer.jpeg" width="240"></td>
        <td align="center"><b>Lyrics</b><br><img src="Assets/Lyrics.jpeg" width="240"></td>
      </tr>
      <tr>
        <td align="center"><b>Artist Page</b><br><img src="Assets/Artist.jpeg" width="240"></td>
        <td align="center"><b>Album</b><br><img src="Assets/Album.jpeg" width="240"></td>
        <td align="center"><b>Your Library</b><br><img src="Assets/Library.jpeg" width="240"></td>
      </tr>
      <tr>
        <td align="center"><b>Your Taste</b><br><img src="Assets/YourTaste.jpeg" width="240"></td>
        <td align="center"></td>
        <td align="center"></td>
      </tr>
    </table>
  </details>
</div>

---

## Download & Project Details

- **Application ID:** `io.github.uzolife.nix_tube`
- **Version:** `3.0.5` (`versionCode` `20`)
- **Minimum Requirement:** Android 8.0+ (API 26)
- **Installed Launcher Label:** `Nix` (`Nix Nightly` for nightly builds)
- **Repository:** [UZO-LIFE/Nix-Tube](https://github.com/UZO-LIFE/Nix-Tube)

#### Product Flavors
- **GitHub build:** includes the built-in updater and optional Discord Rich Presence integration.
- **FOSS build:** excludes the built-in updater and Discord integration.
- **Nightly build:** installs alongside the stable app as **Nix Nightly** with its own data directory and nightly purple icon badge.

#### Building from Source
1. Open the project in Android Studio (JDK 17+ and Android SDK matching `compileSdk` in `app/build.gradle.kts`).
2. Sync Gradle and select either the `github` or `foss` product flavor.
3. Build using flavor-prefixed tasks, e.g. `./gradlew assembleGithubDebug` or `./gradlew assembleFossDebug`.

<a id="cert"></a>
### Upstream Flow References
Nix-Tube is derived from **Flow** (`io.github.aedev.flow`). Upstream stable builds of Flow are published on [Flow-Tube/Flow](https://github.com/Flow-Tube/Flow) and [IzzyOnDroid](https://apt.izzysoft.de/packages/io.github.aedev.flow) with upstream release certificate fingerprint:

`43:22:29:4E:D4:CA:A2:D4:29:41:40:09:58:18:08:0F:FE:8A:CC:1F:BE:3C:DC:76:10:7D:F4:5C:52:86:BE:40`

---

<a id="support--donations"></a>
## Support Upstream Flow Development

Original Flow development by **A-EDev** can be supported via [Open Collective](https://opencollective.com/flow-tube), [Patreon](https://patreon.com/A_EDev), or the upstream crypto addresses documented in the original repository:

| Coin | Network | Address |
| :--- | :--- | :--- |
| **USDT** | TRC20 (Tron) | `TRz7VDrTWwCLCfQmYBEJakqcZgbFNWfUMP` |
| **Bitcoin** | BTC | `bc1qgmkkxxvzvsymtpfazqfl93jw6k4jgy0xmrtnv8` |
| **Ethereum** | ERC-20 | `0xfbac6f464fec7fe458e318971a42ba45b305b70e` |
| **Solana** | SOL | `7b3SLgiVPb8qQUvERSPGRWoFoiGEDvkFuY98M1GEngug` |
| **Monero** | XMR | `8AgaxZnpEvT8VXJpczpL7BQejwSEw97saJmKYqq4zKErbe9bkYSwUhJ813msPPbdYhF11oz4N7tfEj4Zi6k27fKD83ca1if` |

---

<a id="acknowledgments"></a>
## Acknowledgments

Nix-Tube stands on the shoulders of **Flow** and the open-source projects it builds upon. Special thanks to:

*   **[Flow (A-EDev)](https://github.com/Flow-Tube/Flow):** The upstream Android YouTube & YouTube Music client, architecture, and `FlowNeuroEngine` recommendation system on which Nix-Tube is based.
*   **[NewPipeExtractor](https://github.com/TeamNewPipe/NewPipeExtractor):** Where YouTube data extraction began, and the source of the relative-date word lists shipped by the app.
*   **[NewPipe](https://github.com/TeamNewPipe/NewPipe):** For inspiration from their solid foundation for YouTube data handling.
*   **[PipePipe](https://codeberg.org/NullPointerException/PipePipe):** For their SABR and InnerTube playback implementation, which guided the YouTube streaming pipeline.
*   **[PipePipe Developer Docs](https://priveetee.github.io/Docs-PipePipe/):** For their reference documentation on SABR, BotGuard/PoToken attestation, and InnerTube extraction internals.
*   **[MetroList](https://github.com/MetrolistGroup/Metrolist):** Inspiration for the Hybrid Music fetching approach, Lyrics handling and some icon design references.
*   **[LibreTube](https://github.com/LibreTube/LibreTube):** Inspiration for SponsorBlock and DeArrow handling and some icon design references.
*   **[ExoPlayer](https://github.com/google/ExoPlayer):** The gold standard for Android media playback.
*   **[Jetpack Compose](https://developer.android.com/jetpack/compose):** For enabling the modern UI.
*   **[Material Design 3](https://m3.material.io/):** For the design system and guidelines.

---

<a id="translate"></a>
## Translations

Upstream Flow translations are coordinated on [Weblate](https://hosted.weblate.org/engage/flow/).

---

## License & Copyright

**Nix-Tube** (based on **Flow**) is Free Software: You can use, study, share, and improve it at your will.

It is distributed under the **GNU General Public License v3 (GPLv3)**.

**Upstream Copyright © 2025-2026 A-EDev**

> **For Developers:**
> This license requires that any project using this source code (including the `FlowNeuroEngine` algorithm) must also be **Open Source** under the GPLv3 license. You may not use this code in a proprietary or closed-source application.
