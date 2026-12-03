<div align="center">

<img src="docs/jemci.png" width="120" alt="Jemci">

# Jemci

**Your music, wrapped in liquid glass.**

An unofficial Android client for Spotify Premium and YouTube Music, with synced lyrics, audio effects and a UI made of one refracting glass.

<br>

<a href="https://github.com/Jelan/Jemci/releases/latest"><img src="https://img.shields.io/github/v/release/Jelan/Jemci?style=for-the-badge&label=release&color=8B5CF6&labelColor=111318" alt="Latest release"></a>
<a href="https://github.com/Jelan/Jemci/releases"><img src="https://img.shields.io/github/downloads/Jelan/Jemci/total?style=for-the-badge&color=22D3EE&labelColor=111318" alt="Downloads"></a>
<img src="https://img.shields.io/badge/Android-8.0%2B-3DDC84?style=for-the-badge&labelColor=111318" alt="Android 8.0 or later">
<a href="LICENSE"><img src="https://img.shields.io/github/license/Jelan/Jemci?style=for-the-badge&color=F472B6&labelColor=111318" alt="Licence"></a>

<br><br>

[**Download**](#-download) &nbsp;·&nbsp; [**Features**](#-features) &nbsp;·&nbsp; [**First launch**](#-first-launch) &nbsp;·&nbsp; [**FAQ**](#-faq) &nbsp;·&nbsp; [**Build**](docs/DEVELOPMENT.md)

</div>

<br>

<div align="center">

  <img src="docs/screenshots/home.jpg" width="30%" alt="Jemci home screen">
  <img src="docs/screenshots/player.jpg" width="30%" alt="Jemci music player">
  <img src="docs/screenshots/lyrics.jpg" width="30%" alt="Synced lyrics">

  <br><br>

  <img src="docs/screenshots/explore.jpg" width="30%" alt="Explore music">
  <img src="docs/screenshots/radio.jpg" width="30%" alt="Radio">

</div>

<p align="center">
  <sub><b>Home</b> &nbsp;·&nbsp; <b>Player</b> &nbsp;·&nbsp; <b>Lyrics</b> &nbsp;·&nbsp; <b>Explore</b> &nbsp;·&nbsp; <b>Playlist</b></sub>
</p>

<br>

## ✨ Features

|  |  |
| :-- | :-- |
| 🎧 **Two sources, one app** | Spotify (Premium) or YouTube Music, chosen at first launch and switchable any time. |
| 🫧 **Liquid glass UI** | Every control, tab bar, sheet and menu is one refracting glass. Blur, refraction and tint are adjustable. |
| 🎤 **Synced lyrics** | Word by word where they exist, line by line otherwise, with translation under the original lines. |
| 🎚️ **Audio effects** | Speed, pitch, reverb, presets such as "slowed + reverb", and karaoke. |
| 📥 **Offline** | Download playlists, albums and songs from either source. Wi-Fi only option, offline mode. |
| 🚗 **Android Auto** | Browse, search by voice, like a song or start a radio from the car. |

<details>
<summary><b>🎵 Sources</b></summary>

<br>

- **Spotify**: your own account, with its playlists, library and Connect devices. Needs Premium.
- **YouTube Music**: the whole catalogue and the music videos, with no account needed. Sign in with Google to bring in your playlists, albums and followed artists.

</details>

<details>
<summary><b>▶️ Player</b></summary>

<br>

- The cover or the song's looping canvas video behind the controls.
- Music videos: switch from the song to its video in place, without losing the queue or the position, and keep watching in picture-in-picture.
- Radio from any song, and autoplay of similar songs when the queue ends.
- Crossfade between songs, with an option to skip trailing silence.
- Sleep timer: after 5 to 60 minutes or at the end of the song, fading out before it stops.

</details>

<details>
<summary><b>🎛️ Audio effects</b></summary>

<br>

- Speed and pitch, each on its own, plus reverb.
- Presets, so "slowed + reverb" is one tap on any song.
- Karaoke: turn the voice down.
- Streaming quality that follows the connection, or a fixed one.

</details>

<details>
<summary><b>📚 Library and discovery</b></summary>

<br>

- Playlists, albums, artists and liked songs. Create, rename and delete playlists, add and remove songs, pin favourites, follow artists.
- A home page of shelves made for you, a **New** tab with releases and charts, and a **Radio** tab of stations, moods and genres.
- Search, with your recent searches kept (swipe one away to remove it).
- The music already on your phone, in a Local files shelf.

</details>

<details>
<summary><b>📥 Offline</b></summary>

<br>

- Download playlists, albums and songs, from either source. A song kept by two playlists is downloaded once.
- Downloads over Wi-Fi only, and automatic downloads of your liked songs.
- Offline mode: play only what is on the phone.

</details>

<details>
<summary><b>🟢 Spotify extras</b></summary>

<br>

- A **Connect** device: send playback to Jemci from any other device, and control your other devices from it.
- What your friends are listening to.
- Similar playlists at the end of each playlist.
- Song credits: performers, writers and producers.
- What you play is saved to your listening history, as it would be anywhere else you listen.
- Spotify links can open straight in Jemci.

</details>

<details>
<summary><b>🌍 Look and language</b></summary>

<br>

- Blur, refraction and tint are adjustable, with a lighter mode for slower phones.
- Twelve languages: English, Italian, Spanish, French, German, Portuguese, Russian, Turkish, Hindi, Korean, Japanese and Vietnamese, chosen independently of the phone's own.

</details>

<br>

## 📲 Download

<a href="https://rookieenough.github.io/Orion-Data/redirect.html?id=square"><img src="https://raw.githubusercontent.com/RookieEnough/Orion-Store/refs/heads/main/assets/orion-badge.png" height="64" alt="Get it on Orion Store"></a>

Or grab the APK from the [**latest release**](https://github.com/Jelan/Jemci/releases/latest) and install it. Jemci needs **Android 8.0 or later**.

Jemci updates itself: it checks for new releases and installs them from the settings. It is not on the Play Store and cannot be; see the [disclaimer](#%EF%B8%8F-disclaimer).

<details>
<summary><b>The first minutes after installing are slower</b></summary>

<br>

Android takes a while to optimise a freshly installed app, and until it does the interface is noticeably slower. To do it straight away, open the app once and give it a few seconds, then run this with the phone connected:

```bash
adb shell cmd package compile -m speed-profile -f dev.jelan.jemci
```

Run before the app has been opened, the command finds nothing to compile.

</details>

<br>

## 🚀 First launch

Jemci first asks where the music should come from. You can change it later in the settings.

| Source | What to expect |
| :-- | :-- |
| **YouTube Music** | Plays straight away. Signing in with Google, from the settings, is optional. |
| **Spotify** | Needs a Premium account and a few minutes of guided setup: sign in, register a free app of your own in Spotify's developer dashboard and paste its client ID. Search and a few other features go through Spotify's Web API, which limits requests per app, so with your own app the limit is yours alone. The setup walks you through every step. |

<br>

## ❓ FAQ

<details>
<summary><b>Jemci does not appear in Android Auto.</b></summary>

<br>

Android Auto only lists apps installed from the Play Store. Turn on "Unknown sources" in Android Auto's developer settings and Jemci shows up.

</details>

<details>
<summary><b>Can I use a free Spotify account?</b></summary>

<br>

No. A free account can sign in, but Spotify only streams to a client like this one with Premium. YouTube Music works with no account at all.

</details>

<details>
<summary><b>YouTube Music search works, but songs do not play.</b></summary>

<br>

YouTube changes how its streams are served every so often. Update to the latest release, which is usually where the fix is.

</details>

<br>

## ⚠️ Disclaimer

Jemci is not affiliated with, endorsed by or connected to Spotify or Google. Both sources are used on terms they do not offer: Jemci re-implements Spotify's protocol, which Spotify's Terms of Service forbid, and reads YouTube Music through the private endpoints its own web client uses. It cannot be published on the Play Store, and you use it at your own risk. There is no warranty of any kind; see the licence.

<br>

## 🛠️ Building from source

Requirements, build steps, signing, the architecture and notes on the code are in [docs/DEVELOPMENT.md](docs/DEVELOPMENT.md).

<br>

## 🙏 Credits

| Project | Licence | How it is used |
| --- | --- | --- |
| [librespot](https://github.com/librespot-org/librespot) | MIT | The Spotify engine. `librespot-core`, `librespot-playback` and `librespot-connect` are vendored with local patches. |
| [Spotify Web Playback SDK](https://developer.spotify.com/documentation/web-playback-sdk) | Spotify Developer Terms | Playback for accounts Spotify refuses audio keys, through the listener's own developer app. |
| [Metrolist](https://github.com/mostafaalagamy/Metrolist) | GPL-3.0 | Its InnerTube client, vendored as [`innertube/`](innertube/), because it is published nowhere else. Powers the signed-in YouTube Music library. |
| [NewPipeExtractor](https://github.com/TeamNewPipe/NewPipeExtractor) | GPL-3.0 | Anonymous YouTube Music search and stream URLs. |
| [lossless.wtf](https://lossless.wtf) | n/a | Synced lyrics timed to the word, asked first on both sources. |
| [LrcLib](https://lrclib.net) | n/a | Synced lyrics for the YouTube Music source, over its open API. |
| [Spicy Lyrics](https://github.com/Spikerko/spicy-lyrics) | AGPL-3.0 | The lyrics animation, ported to Compose by [@donutnotnut](https://github.com/donutnotnut) in [#50](https://github.com/Jelan/Jemci/discussions/50). |
| [Bungee](https://github.com/kupix/bungee) | MPL-2.0 | Time stretching, fetched at build time. |
| [AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass) | Apache-2.0 | The glass material; the catalog components are copied with their notice. |
| [Phosphor Icons](https://phosphoricons.com) | MIT | Every icon in the app. |
| [ebur128](https://github.com/sdroege/ebur128) | MIT | Loudness of local files, so they play at the level of the streamed tracks. |
| librespot-java | Apache-2.0 | The listening-event format, re-implemented from its `EventService` rather than copied. |
| [go-librespot](https://github.com/devgianlu/go-librespot) and [go-librespot-termux](https://github.com/SEKY443/go-librespot-termux) | GPL-3.0 | The remote sleep timer's command and state fields, the check on truncated audio keys, and how Spotify's DJ is resolved and voiced (the session service, `client-tts`, the narration metadata), re-implemented from their findings rather than copied. |

<br>

## 📄 Licence

GPL-3.0-or-later. See [LICENSE](LICENSE).

The lyrics view, [`LyricsView.kt`](app/src/main/java/dev/jelan/jemci/ui/player/LyricsView.kt), is ported from Spicy Lyrics and stays under AGPL-3.0, combined with the rest as section 13 of both licences allows.

<br>

## ⭐ Star history

<a href="https://www.star-history.com/?repos=jelan%2Fjemci&type=date&legend=top-left">
 <picture>
   <source media="(prefers-color-scheme: dark)" srcset="https://api.star-history.com/chart?repos=jelan/jemci&type=date&theme=dark&legend=top-left" />
   <source media="(prefers-color-scheme: light)" srcset="https://api.star-history.com/chart?repos=jelan/jemci&type=date&legend=top-left" />
   <img alt="Star History Chart" src="https://api.star-history.com/chart?repos=jelan/jemci&type=date&legend=top-left" />
 </picture>
</a>

<div align="center">
<br>
<sub>Made with 💜 by <a href="https://github.com/Jelan">Jelan</a></sub>
</div>
