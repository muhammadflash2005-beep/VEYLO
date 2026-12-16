# VEYLO

VEYLO is an independent, free remote-access platform. Initial pairing: Android controller ↔ Windows 10/11 host.

## Goals
- Secure, consent-based remote desktop access.
- Direct peer-to-peer connectivity where possible, with TURN relay fallback.
- Remote mouse and keyboard control.
- Two-way file transfer and clipboard synchronization.
- Interactive approval and explicitly configured unattended access.
- Independent operation, with a stable future integration boundary for Ray-X.

## Status
**Milestone 0 — repository foundation.** This repository currently contains architecture and protocol scaffolding. It is not yet a working remote desktop application.

## Layout
- android/ — native Kotlin controller.
- windows/ — Windows host, desktop agent and service.
- backend/ — Go API, device registry, presence and signalling.
- shared/ — versioned protocol contracts.
- infrastructure/ — PostgreSQL, coturn and deployment.
- docs/ — architecture, security, protocol and implementation decisions.

## Principles
1. Separate control-plane services from peer-to-peer data traffic.
2. Prefer direct WebRTC connectivity; use TURN when direct paths fail.
3. Gate every remote-control operation by explicit permission.
4. Never silently enable unattended access.
5. Keep device private keys on their devices.
6. Keep VEYLO independently installable and independent of Ray-X.
7. Claim platform support only after acceptance testing.

See docs/IMPLEMENTATION_PLAN.md and docs/ARCHITECTURE.md.
