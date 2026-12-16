# VEYLO Implementation Plan

## Product scope
Deliver a secure DeskIn-style remote access product with an Android controller and Windows host. Features: live desktop viewing, remote mouse/keyboard, touchpad gestures, remote camera, file browsing and transfer, clipboard text sync, device pairing, connection-quality controls, interactive approval and explicitly enrolled unattended access.

## Milestone 0 — Repository foundation
- [x] Create repository and architecture baseline.
- [x] Define platform scope and security principles.

## Milestone 1 — Buildable application foundation
- [x] Android Compose application shell.
- [x] Rust Windows host-agent workspace.
- [x] Go API health/readiness endpoints.
- [x] CI for Go, Rust and Android builds.
- [x] CI validated on the implementation branch.
- [x] Define versioned protocol contracts for device identity, pairing, permission scopes, session signalling, remote input, quality profiles, camera/audio requests, file transfer and clipboard.

## Milestone 2 — Identity, pairing and authorization
- [ ] Device key generation and protected local key storage.
- [ ] Account authentication and device registry.
- [ ] Short-lived pairing codes and host-side approval.
- [ ] Device revocation and key rotation.
- [ ] Interactive approval UI.
- [ ] Explicit unattended-access enrollment, scoped permissions and visible/revocable status.
- [ ] Audit events for pairing, approval, revocation and session lifecycle.

## Milestone 3 — Signalling and first connection
- [ ] Authenticated WebSocket signalling service.
- [ ] Android and Windows WebRTC peers.
- [ ] LAN direct connection and network-change recovery.
- [ ] Session expiry, keepalive, disconnect and reconnect handling.
- [ ] STUN configuration and diagnostics.

## Milestone 4 — Remote desktop viewing
- [ ] Windows Graphics Capture on supported Windows 10/11 systems.
- [ ] H.264 hardware encoding with software fallback.
- [ ] Android WebRTC video renderer and immersive viewer.
- [ ] Adaptive resolution, frame rate and bitrate.
- [ ] Pause/resume and multi-monitor selection where supported.

## Milestone 5 — Remote input and controller
- [ ] Permission-scoped pointer, click, drag, wheel and keyboard messages.
- [ ] Android touchpad, mouse buttons and scroll controls.
- [ ] Configurable one/two/three-finger gestures.
- [ ] Virtual keyboard and text entry.
- [ ] Input validation, rate limits and immediate session stop.

## Milestone 6 — Remote camera and audio
- [ ] Host camera enumeration and permission prompt.
- [ ] Camera stream negotiation and Android viewer.
- [ ] Optional remote audio capture/playback.
- [ ] Camera/audio permissions separate from screen and input permissions.
- [ ] Clear recording/streaming indicators and host-side stop controls.

## Milestone 7 — Files and clipboard
- [ ] Remote file browser with explicit filesystem boundaries.
- [ ] File offers requiring recipient acceptance.
- [ ] Chunked transfer, bounded buffers, backpressure and cancellation.
- [ ] Resume support and SHA-256 integrity verification.
- [ ] Clipboard text sync behind explicit permission.
- [ ] Transfer history and progress reporting.

## Milestone 8 — Internet connectivity and resilience
- [ ] ICE candidate exchange and direct peer connectivity.
- [ ] coturn relay fallback for restrictive NATs.
- [ ] Relay credentials scoped to short-lived sessions.
- [ ] Mobile-data, Wi-Fi handoff, packet loss and reconnect tests.
- [ ] Connection quality presets and live diagnostics.

## Milestone 9 — Release hardening
- [ ] Threat-model review, dependency scanning and security tests.
- [ ] Crash recovery and audit review.
- [ ] Signed Android APK and Windows installer.
- [ ] Windows 10/11 compatibility matrix.
- [ ] Performance, usability and end-to-end acceptance tests.

## Security invariants
- Never accept remote input without a live, authorized session and control_input permission.
- Never enable camera, audio, clipboard or file transfer implicitly.
- Unattended access is opt-in, permission-scoped, visibly indicated and revocable.
- Do not bypass UAC secure desktop, lock-screen protections or OS permission boundaries.
- Use TLS for control-plane traffic and WebRTC DTLS-SRTP/SCTP for peer traffic.
- Do not log credentials, private keys, clipboard contents or file contents.
- Either endpoint can terminate a session immediately.

## Release gates
A release is not production-ready until pairing and revocation work, unauthorized sessions are rejected, local and internet paths are tested, relay fallback is verified, screen and input are usable, transfers are integrity-checked, permissions are independently enforced, and both endpoints can terminate sessions reliably.
