<p align="center"><img src="assets/readme/logo.png" width="190" alt="MATRIX VPN"></p>

<h1 align="center">MATRIX VPN</h1>

<p align="center"><b>An Android VPN with eight connection methods</b><br>Fast, secure and simple · version 6.6</p>

<p align="center">English · <a href="README.md">فارسی</a></p>

<p align="center">
  <img src="assets/readme/home-idle.jpg" width="31%" alt="Home">
  <img src="assets/readme/menu.jpg" width="31%" alt="Menu">
  <img src="assets/readme/home-connected.jpg" width="31%" alt="Connected">
</p>

## About

MATRIX VPN routes all traffic of the phone (through Android's `VpnService` and a TUN tunnel) over the connection method you pick. Every app uses it without a separate proxy setup, and you switch the method with one tap on the home screen.

## Features

- **Eight methods on one screen:** Lantern, WoW, WireGuard, MASQUE, SHARD, Foxy, Tor and Psiphon.
- **Live home screen:** status, session time, exit IP, speed and totals, latency and ping strength.
- **DNS mode** next to the main mode, switched from the top bar.
- **Five app colours**, picked from the menu.
- **Languages:** Persian, English, Chinese and Russian.
- **Tools:** endpoint scanner, automatic MTU, traffic monitor, per-app routing, profiles, logs and backup.

## Methods

| Method | Use |
|---|---|
| WireGuard | Direct WARP path for networks where UDP works |
| MASQUE | WARP over HTTP/3 |
| WoW | Nested WARP-over-WARP path |
| Psiphon | Resilient path with automatic operator and CDN fronting |
| Tor | Direct, or with Bridge, Meek and Snowflake |
| Foxy | Independent transport with an account |
| SHARD | Node-pool path with rotation and health checks |
| Lantern | Lantern path |

A connection is shown as "connected" only after real data has passed through the tunnel.

## Install

Android 8.0 (API 26) or newer. After building, download the APK from **Actions → Artifacts** (or Releases) and install it. Android asks for VPN permission on first use.

## Build

1. Put this repository in your own account.
2. Run the "Build MATRIX VPN" workflow in the **Actions** tab (it also runs on every push).
3. Download the `MATRIX-VPN-apk` artifact when it finishes.

Each build is signed with a fresh key, so uninstall the old version before installing a new one. The application id is `com.matrix.vpn`.

## License

Released under the **GNU AGPL-3.0** (see `LICENSE`). Bundled components keep their own licences (`THIRD_PARTY_NOTICES.md`, `licenses/`). MATRIX VPN is based on MSN-GUARD; as the AGPL requires, the original author's name and the licence are kept in the licence section.
