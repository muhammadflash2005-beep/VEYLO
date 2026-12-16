# VEYLO Implementation Plan

## Milestone 0 — Repository foundation
- [x] Create repository and architecture baseline.
- [x] Define initial platform scope and security principles.
- [ ] Add buildable Android, Windows and Go starter projects.
- [ ] Add CI and local development instructions.

## Milestone 1 — Protocol and identity
- Define versioned protobuf contracts.
- Define device identity and key registration.
- Implement authentication and device registry.
- Implement pairing, revocation and presence.
- Add protocol compatibility tests.

## Milestone 2 — First connection
- Implement WebSocket signalling.
- Implement Android and Windows WebRTC peers.
- Establish local-network direct connection.
- Add connection diagnostics and session lifecycle.

## Milestone 3 — Remote viewing
- Implement Windows Graphics Capture on supported Windows 10/11 builds.
- Implement H.264 encoding with capability detection and fallback.
- Render remote video in Android.
- Add adaptive bitrate/resolution and performance telemetry.

## Milestone 4 — Remote input
- Implement pointer, button, wheel and keyboard messages.
- Enforce per-session input permissions.
- Add touchpad and virtual keyboard UI.
- Test input mapping and session termination.

## Milestone 5 — Internet connectivity
- Add STUN/ICE configuration.
- Deploy coturn and test TURN fallback.
- Test restrictive NATs, mobile data, network changes and recovery.

## Milestone 6 — Transfers and clipboard
- Chunked, bounded file transfer with cancellation and integrity verification.
- Resume support after interruption.
- Clipboard text synchronization behind explicit permission.

## Milestone 7 — Authorization and hardening
- Interactive approval.
- Explicit unattended-access enrollment and revocation.
- Threat-model review, dependency scanning and security testing.
- Crash recovery, abuse controls and audit review.

## Milestone 8 — Release candidate
- Signed Android APK and Windows installer.
- Automated integration tests.
- Windows 10/11 compatibility matrix.
- Performance and security acceptance tests.
- Release documentation and rollback plan.

## Release gates
No release is production-ready until unauthorized sessions are rejected, revocation works, local and internet paths are tested, TURN fallback is verified, transfers are integrity-checked, and either endpoint can terminate sessions reliably.
