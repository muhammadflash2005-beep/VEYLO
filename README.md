# VEYLO

VEYLO is a free, consent-based remote-access platform. Initial pairing target: Android controller ↔ Windows 10/11 host.

## Repository status

Milestone 0 is complete. Milestone 1 implementation is in progress on `milestone-1/implementation`. The repository contains buildable Android, Windows-agent and Go API foundations plus CI. It is **not yet a usable remote desktop product**: pairing, identity, signalling, WebRTC media, input and file transfer remain under implementation.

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
cargo run -p veylo-host-agent -- --update-check
```

Android:
```sh
cd android
gradle assembleDebug
```

The API currently exposes `GET /healthz` and `GET /readyz`. No credentials, pairing or remote-control endpoints are exposed yet.

## Release and update pipeline

Pushing a version tag such as `v0.1.1` starts `.github/workflows/release.yml`. It builds a signed Android release APK, builds the Windows x64 host-agent ZIP, calculates SHA-256 checksums and publishes a GitHub Release. The Android app's Auto Updates section checks the latest public release. The Windows host agent supports `--update-check` and prints the release page when an update is available.

The updater currently **checks and directs the user to the release**; it does not silently install or replace application files. Android installation remains subject to Android's package-installer confirmation. Windows package replacement/installer automation is not yet implemented. The Windows executable is currently a development host-agent scaffold, not a remote-access host.

### Required GitHub Actions secrets

Create these four repository secrets under **Settings → Secrets and variables → Actions**:

- `ANDROID_KEYSTORE_BASE64`: Base64-encoded contents of the release signing keystore.
- `ANDROID_KEYSTORE_PASSWORD`: keystore password.
- `ANDROID_KEY_ALIAS`: signing key alias.
- `ANDROID_KEY_PASSWORD`: signing key password.

Generate the keystore locally with Java's `keytool` (keep it backed up securely; never commit it):
```sh
keytool -genkeypair -v -keystore veylo-release.jks -alias veylo -keyalg RSA -keysize 2048 -validity 10000
base64 -w 0 veylo-release.jks
```
Copy the base64 output into `ANDROID_KEYSTORE_BASE64`; enter the passwords and alias as the other three secrets. On Windows PowerShell, use `[Convert]::ToBase64String([IO.File]::ReadAllBytes("veylo-release.jks"))` to produce the base64 value.

**No GitHub API token, Firebase key, or paid API key is required** for public release checks or GitHub Actions publishing. The release workflow uses the automatically provided `GITHUB_TOKEN`. Never place private tokens or signing passwords in app source code.

### Publish a release

After adding the four secrets, create and push a new version tag from the implementation branch:
```sh
git tag v0.1.1
git push origin v0.1.1
```
The workflow publishes `VEYLO-android.apk`, `VEYLO-windows-x64.zip` and `SHA256SUMS.txt` to the GitHub Releases page. Use a new tag for every release; do not reuse a version tag.

## Security

No stealth access, silent unattended access, OS security bypass, or custom cryptography. Interactive host approval is required. Unattended access, if added, must be explicitly enabled by the host owner, visibly indicated, scoped and revocable.
