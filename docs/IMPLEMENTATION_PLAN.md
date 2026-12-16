# VEYLO Implementation Plan

## Milestone 0 — Repository foundation
- [x] Create repository and architecture baseline.
- [x] Define initial platform scope and security principles.

## Milestone 1 — Buildable application foundation (in progress)
- [x] Add Android Compose application shell.
- [x] Add Rust Windows host-agent workspace.
- [x] Add Go API with health/readiness endpoints.
- [x] Add CI for Go, Rust and Android builds.
- [ ] Validate CI on the implementation branch.
- [ ] Add device identity and key registration.
- [ ] Add account authentication and device registry.
- [ ] Add pairing, approval and revocation.

## Milestone 2 — First connection
- [ ] Implement authenticated WebSocket signalling.
- [ ] Implement Android and Windows WebRTC peers.
- [ ] Establish local-network direct connection.
- [ ] Add diagnostics and session lifecycle.

## Milestone 3 — Remote viewing
- [ ] Windows Graphics Capture on supported Windows 10/11 builds.
- [ ] H.264 encoding with hardware capability detection and fallback.
- [ ] Android remote video renderer.
- [ ] Adaptive bitrate/resolution and telemetry.

## Milestone 4 — Remote input
- [ ] Permission-scoped pointer, button, wheel and keyboard events.
- [ ] Android touchpad and virtual keyboard.
- [ ] Session termination and input-rate limits.

## Milestone 5 — Internet connectivity
- [ ] STUN/ICE configuration.
- [ ] coturn deployment and relay fallback.
- [ ] NAT, mobile-data, network-change and recovery tests.

## Milestone 6 — Transfers and clipboard
- [ ] Chunked, bounded file transfer with cancellation and integrity checks.
- [ ] Resume support.
- [ ] Clipboard text sync behind explicit permission.

## Milestone 7 — Authorization and hardening
- [ ] Interactive approval.
- [ ] Explicit unattended-access enrollment and revocation.
- [ ] Threat-model review, dependency scanning and security tests.
- [ ] Crash recovery, abuse controls and audit review.

## Milestone 8 — Release candidate
- [ ] Signed Android APK and Windows installer.
- [ ] Automated integration tests.
- [ ] Windows 10/11 compatibility matrix.
- [ ] Performance and security acceptance tests.

## Release gates
No release is production-ready until unauthorized sessions are rejected, revocation works, local and internet paths are tested, TURN fallback is verified, transfers are integrity-checked, and either endpoint can terminate sessions reliably.
