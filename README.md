<div align="center">

<br/>
<br/>

<img src="Logo.png" alt="BitChord app icon" width="200" />

# BitChord Android (LAN Connect)

### Aesthetic YouTube Music Client · with PC LAN Remote Control

<br/>

[![Latest release](https://img.shields.io/github/v/release/kagefortysix/BitChord-Android?style=for-the-badge&labelColor=0d1117)](https://github.com/kagefortysix/BitChord-Android/releases/latest)
[![License](https://img.shields.io/github/license/kagefortysix/BitChord-Android?style=for-the-badge&labelColor=0d1117)](https://github.com/kagefortysix/BitChord-Android/blob/main/LICENSE)
[![Downloads](https://img.shields.io/github/downloads/kagefortysix/BitChord-Android/total?style=for-the-badge&labelColor=0d1117)](https://github.com/kagefortysix/BitChord-Android/releases)

<br/>

[**Download**](#download) · [**LAN Connect**](#lan-connect) · [**Features**](#features) · [**Contributing**](#contributing) · [**Credits & Support**](#support) · [**Disclaimer**](#disclaimer)

</div>

> [!WARNING]
> **Official BitChord Now Has Built-in Connect (`v1.11+`) — No Further Updates Planned:** The main upstream repository [**kushagrasinghx/BitChord**](https://github.com/kushagrasinghx/BitChord/releases/latest) (`v1.11+`) now includes its own native **BitChord Connect** feature out of the box (using the official Connect v1.11 protocol, which is also supported by [**TeamBitChord/BitChord-PC**](https://github.com/TeamBitChord/BitChord-PC) and [**LoserDenji/Bitchord-Desktop-Revived**](https://github.com/LoserDenji/Bitchord-Desktop-Revived/releases) via [PR #152](https://github.com/LoserDenji/Bitchord-Desktop-Revived/pull/152)).
>
> Because remote PC control is now available directly in the official app, **this fork will likely not receive further updates** — please download future releases directly from [**kushagrasinghx/BitChord**](https://github.com/kushagrasinghx/BitChord/releases/latest).

> [!NOTE]
> **Legacy fork archive:** This fork by [@kagefortysix](https://github.com/kagefortysix) implemented an earlier custom **BitChord LAN Connect** protocol over local Wi-Fi / Tailscale before official BitChord `v1.11` introduced native Connect.
>
> **Legacy companion PC builds (for this fork's older custom LAN Connect protocol only):**
> - [**Bntagaaa/BitChord-Desktop-Revived**](https://github.com/Bntagaaa/BitChord-Desktop-Revived/releases/latest) (`v1.10.2+` · [PR #220](https://github.com/Bntagaaa/BitChord-Desktop-Revived/pull/220))
> - [**LoserDenji/Bitchord-Desktop-Revived**](https://github.com/LoserDenji/Bitchord-Desktop-Revived/releases) (`v2.0.3` only — newer `v2.0.4-nightly+` / [PR #152](https://github.com/LoserDenji/Bitchord-Desktop-Revived/pull/152) uses official upstream **kushagrasinghx/BitChord `v1.11+`**)
> - [**kagefortysix/BitChord-Desktop-Revived**](https://github.com/kagefortysix/BitChord-Desktop-Revived/releases/latest) (`v1.10.1-connect`)
> - [**kagefortysix/BitChord-Desktop-Rust**](https://github.com/kagefortysix/BitChord-Desktop-Rust/releases/latest) (`v2.0.2-connect`)

> [!IMPORTANT]
> BitChord is not affiliated with, endorsed by, or connected to YouTube or Google in any way. Use it at your own discretion.

---

<div align="center">

<img src="Banner.png" alt="BitChord banner" width="100%" />

<h1><a id="lan-connect"></a>BitChord LAN Connect</h1>

</div>

Control **BitChord Desktop** on your PC directly from your Android phone over local Wi-Fi or a private VPN (such as Tailscale) — audio stays local on your PC while your phone acts as a real-time remote:

- **Automatic Wi-Fi discovery (mDNS)** + **manual IP / Tailscale / `bitchord-connect://` pairing link**.
- **4–6 digit PIN pairing** (supports custom persistent PINs on PC) with saved per-PC authentication tokens.
- **Full playback & queue sync** — Play/Pause, Next/Previous, Seek, Queue management, Shuffle, Repeat, hardware volume keys, and seamless playback handoff between phone and PC.
- **Where to find it in the app:**
  - **Settings → Connect (LAN Remote)** (right below *Listen Together*)
  - **Now Playing → Audio Output button → BitChord PC**

---

<div align="center">

<h1><a id="features"></a>Features</h1>

<table>
  <tr>
    <td width="50%" valign="top">

#### Playback
- **Search, browse and play** anything available on YouTube Music.
- **Hi-Res lossless audio** — FLAC/ALAC from a configured module source, with YouTube Music as fallback.
- **Gapless playback with true crossfade**, adjustable 0–12s.
- **Automix [Beta]** — DJ-style transitions with beat-matching and tempo-stretching.
- **Offline downloads** — save tracks with embedded metadata.
- **Local music library** integration.
- **Background playback** via a proper foreground media session.
- **Apple-like lyrics animation** — credit to [binimum](https://github.com/binimum/am-lyrics).

#### Connectivity & Accounts
- **BitChord LAN Connect** — control BitChord Desktop on your PC over Wi-Fi or Tailscale as a remote speaker.
- **Sign in with your Google account** for personalized content.
- **Spotify integration** — connect your account to play your playlists and Liked Songs.
- **Discord Rich Presence** — in-app login, live track/artist/album and progress.
- **Scrobbling** to Last.fm and ListenBrainz.
- **Pluggable sources** — add, edit, test and health-check module sources.

    </td>
    <td width="50%" valign="top">

#### Experience
- **Animated album canvas** — motion artwork on the now-playing screen.
- **Word-synced lyrics** — word/syllable-level highlighting from multiple sources.
- **Lyrics providers** — credit to [lrc.red](https://lrc.red), [BiniLyrics](https://github.com/binimum), [BetterLyrics](https://github.com/better-lyrics/better-lyrics), [LyricsPlus](https://github.com/ibratabian17/YouLyPlus), [SimpMusic](https://github.com/maxrave-dev/SimpMusic), [Unison](https://unison.boidu.dev), [Megalobiz](https://www.megalobiz.com), [KuGou](https://www.kugou.com), [LRCLIB](https://lrclib.net) and [Genius](https://genius.com).
- **Dynamic, artwork-driven theming** — Material palette extracted from album art.
- **Frosted-glass UI** — Telegram-style translucent bars via Haze, Material 3 theming.

#### Controls & Tweaks
- **Per-network audio quality** — separate quality ceilings for Wi-Fi and mobile data.
- **Playback speed control** (0.5×–2.0×) and **skip silence**.
- **Sleep timer** — fixed presets or "stop after this track".
- **System equalizer** integration.
- **Bit-perfect USB exclusive output** — sends lossless tracks to a USB DAC unchanged, at each track's own rate and bit depth. Thanks to [Mornye](https://github.com/mornyeapp/Mornye) for the reference.
- **Stats for nerds** — codec, bit depth, sample rate, and more on the now-playing screen.

    </td>
  </tr>
</table>

</div>

---

<div align="center">

<h1><a id="download"></a>Download</h1>

<a href="https://github.com/kushagrasinghx/BitChord/releases/latest" target="_blank" rel="noopener noreferrer"><img src="https://cdn.jsdelivr.net/gh/JMcrafter26/badges@main/src/assets/supported/android/cozy.svg" alt="Download Official BitChord for Android" height="55"/></a>

**Recommended:** Download the official [**kushagrasinghx/BitChord (`v1.11+`)**](https://github.com/kushagrasinghx/BitChord/releases/latest) APK, which now has built-in **BitChord Connect** support for [**TeamBitChord/BitChord-PC**](https://github.com/TeamBitChord/BitChord-PC) and [**LoserDenji/Bitchord-Desktop-Revived (`v2.0.4-nightly+`)**](https://github.com/LoserDenji/Bitchord-Desktop-Revived/releases).

If you still need this fork's archived legacy LAN Connect APKs (for older PC builds such as `Bntagaaa/BitChord-Desktop-Revived v1.10.2+`), grab them from this repository's [**Releases**](https://github.com/kagefortysix/BitChord-Android/releases/latest) page (Phone universal / `arm64-v8a` / `armeabi-v7a` / `x86_64`, Android TV, and bundled Wear OS). Sideloading requires enabling "Install unknown apps" for whichever app you download it with.

- **Two package variants are provided in every legacy release** (each with its own independent in-app auto-updater & Wear OS companion):
  - **Clone / Side-by-side (`com.music.bitchord.connect`, app name `BitChord Connect`) — Recommended if you keep official BitChord installed:** `BitChordClone-v*-connect_arm64-v8a.apk` or `BitChordClone-v*-connect.apk` (universal). Installs alongside official BitChord **without uninstalling it**. (TV clone: `BitChordTVClone-v*-connect*.apk`.)
  - **Standard package (`com.music.bitchord`, app name `BitChord`):** `BitChord-v*-connect_arm64-v8a.apk` or `BitChord-v*-connect.apk` (universal). Updates existing `kagefortysix/BitChord-Android` installs in place (replaces official BitChord — back up via `Settings → Backup` first if switching).
- **Legacy companion PC apps (for this fork's older custom LAN Connect protocol):**
  - [**Bntagaaa/BitChord-Desktop-Revived**](https://github.com/Bntagaaa/BitChord-Desktop-Revived/releases/latest) (`v1.10.2+`)
  - [**LoserDenji/Bitchord-Desktop-Revived**](https://github.com/LoserDenji/Bitchord-Desktop-Revived/releases) (`v2.0.3` only)
  - [**kagefortysix/BitChord-Desktop-Revived**](https://github.com/kagefortysix/BitChord-Desktop-Revived/releases/latest) (`v1.10.1-connect`)
  - [**kagefortysix/BitChord-Desktop-Rust**](https://github.com/kagefortysix/BitChord-Desktop-Rust/releases/latest) (`v2.0.2-connect`)

</div>

---

<div align="center">

<h1><a id="contributing"></a>Contributing</h1>

Report fork-specific issues or pull requests on [**kagefortysix/BitChord-Android**](https://github.com/kagefortysix/BitChord-Android/issues). For upstream BitChord development, see [**kushagrasinghx/BitChord**](https://github.com/kushagrasinghx/BitChord).

[**Contributing Guide**](CONTRIBUTING.md) · [**Code of Conduct**](CODE_OF_CONDUCT.md) · [**Maintainers**](MAINTAINERS.md) · [**Additional Docs**](ADDITIONAL.md)

### Thanks to all contributors ❤

<a href="https://github.com/kagefortysix/BitChord-Android/graphs/contributors">
  <img src="https://raw.githubusercontent.com/kagefortysix/BitChord-Android/contributors/contributors.svg" />
</a>

</div>

---

<div align="center">

<h1><a id="support"></a>Credits & Support</h1>

BitChord was created by [**@kushagrasinghx**](https://github.com/kushagrasinghx) ([upstream repository](https://github.com/kushagrasinghx/BitChord)). BitChord LAN Connect integration in this fork is maintained by [**@kagefortysix**](https://github.com/kagefortysix).

If you'd like to support the original creator of BitChord (`@kushagrasinghx`):

<a href="https://ko-fi.com/kushagrasinghx" target="_blank" rel="noopener noreferrer"><img src="https://cdn.jsdelivr.net/gh/JMcrafter26/badges@main/src/assets/donate/kofi-singular-alt/cozy.svg" alt="Support original author on Ko-fi" height="55"/></a>
<a href="https://paypal.me/kuxhagrasingh" target="_blank" rel="noopener noreferrer"><img src="https://cdn.jsdelivr.net/gh/JMcrafter26/badges@main/src/assets/donate/paypal-plural/cozy.svg" alt="Support original author on PayPal" height="55"/></a>

</div>

---

<div align="center">

<h1><a id="disclaimer"></a>Disclaimer & Legal Notice</h1>

BitChord is an independent, community-driven third-party audio player and client. It is **not** associated with Google LLC, YouTube Music, Deezer, Telegram, or any of their parent companies.

* **No Media Hosting:** BitChord does not host, upload, or store copyrighted music files. It operates strictly as an interface to scan local device storage or stream media directly from public, public-facing, or user-authenticated APIs.
* **Fair Use & API Usage:** This software is created solely for personal research, educational, and fair-use purposes. The user is entirely responsible for ensuring their usage aligns with their local copyright laws and YouTube Terms of Service.
* **No Ad-Blocking Guarantee:** While BitChord focuses on providing a clean listening environment, it does not guarantee permanent bypasses or modifications to commercial third-party platform conditions.
* **Copyleft:** BitChord is free software under the GPLv3. The license does not let anyone forbid others from selling or redistributing copies, but any distribution must come with the Corresponding Source under the same license.

</div>

---

<div align="center">

<h1><a id="license"></a>License</h1>

This project is licensed under the **GNU General Public License v3.0 (GPLv3)**. See the [LICENSE](LICENSE) file for details.

</div>
