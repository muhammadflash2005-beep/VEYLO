# VEYLO

VEYLO is a free, consent-based remote-access platform. Initial pairing target: Android controller ↔ Windows 10/11 host.

## Repository status

Milestone 0 is complete. Milestone 1 implementation has started on the `milestone-1/implementation` branch. This branch adds buildable Android, Windows-agent and Go API foundations plus CI. It is **not yet a usable remote desktop product**: pairing, identity, signalling, WebRTC media, input, transfer and TURN are still under implementation.

## Components

- `android/`: native Kotlin + Jetpack Compose controller.
- `windows/`: Rust host-agent workspace; interactive desktop agent and service separation will be added before production use.
- `backend/`: Go API foundation.
- `shared/proto/`: versioned protocol contracts.
- `docs/`: architecture, security and implementation decisions.

## Local checks

Backend:
```sh
cd backend
go test ./...
go run ./cmd/veylo-api
```

Windows agent:
```sh
cd windows
cargo check --workspace
cargo run -p veylo-host-agent -- --check
```

Android:
```sh
cd android
gradle assembleDebug
```

The API currently exposes `GET /healthz` and `GET /readyz`. No credentials, pairing or remote-control endpoints are exposed yet.\n\n## Updates\n\nThe Android app includes an update-check section that reads the latest public GitHub Release metadata from `muhammadflash2005-beep/VEYLO`. It opens the official release page for a user-confirmed download; it does not silently install APKs. Basic public-release checks require no API key or GitHub token. A production updater still needs signed release artifacts, checksum/signature verification, and a Windows installer update flow.

## Security

No stealth access, silent unattended access, OS security bypass, or custom cryptography. Interactive host approval is required. Unattended access, if added, must be explicitly enabled by the host owner, visibly indicated, scoped and revocable.
