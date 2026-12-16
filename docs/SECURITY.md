# VEYLO Security Baseline

## Trust model
The user owns each host device and explicitly controls which controller devices may connect. The backend handles account and rendezvous functions but must not be able to read protected peer traffic.

## Required controls
- TLS for API and signalling.
- WebRTC secure transport.
- Device public-key identity; private keys never uploaded.
- Short-lived access and session tokens.
- Pairing confirmation and device revocation.
- Permission-scoped sessions.
- Host approval for interactive sessions.
- Explicit opt-in, visible state and revocation for unattended access.
- Rate limits for login, pairing and session requests.
- Strict IPC ACLs between Windows service and interactive agent.
- Safe file-transfer paths, filename validation, size limits and integrity checks.

## Explicit non-goals
- No stealth access.
- No silent activation of unattended access.
- No bypass of OS security prompts or secure desktop.
- No collection of file contents for analytics.
- No custom cryptographic algorithms.

## Threat-model checkpoints
Account takeover, stolen refresh tokens, malicious paired devices, signalling spoofing, replayed session requests, relay compromise, malicious filenames, local IPC abuse and compromised host processes.
