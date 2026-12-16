# VEYLO System Architecture

## Scope
Initial release: Android controller and Windows 10/11 host. Support local-network and internet connections. Provide interactive approval and owner-configured unattended access.

## Control plane
Authentication, device registration, public-key identity, revocation, presence, pairing, session authorization, WebRTC signalling, ICE candidate exchange, audit events and update metadata.

## Data plane
Windows-to-Android screen video; Android-to-Windows input; bidirectional file transfer; clipboard messages; WebRTC direct connectivity and TURN relay fallback. Backend should not proxy ordinary screen frames or file payloads when direct peer connectivity is available.

## Components

### Android controller
Native Kotlin/Jetpack Compose. Authentication, trusted-device list, session request, WebRTC client, remote viewer, touch-to-mouse mapping, virtual keyboard, file UI and diagnostics.

### Windows host
Separate interactive desktop agent and background service. The interactive agent owns screen capture, encoding and input integration in the logged-in user's session. The service owns lifecycle, device presence and coordination. Use authenticated local IPC with restrictive ACLs. A Windows service must not be assumed to interact directly with the user's desktop.

### Backend
Go modular monolith: auth, devices, pairing, presence, sessions, signalling, audit and update metadata.

### Infrastructure
PostgreSQL, WebSocket signalling, STUN and coturn. Keep deployment provider-neutral.

## Connection lifecycle
1. Controller authenticates and selects a registered host.
2. Backend checks ownership, presence and revocation.
3. Host receives a session request.
4. Interactive mode requires explicit host approval.
5. Unattended mode requires prior owner-configured trust, scoped permissions and revocable credentials.
6. Endpoints exchange SDP and ICE candidates through signalling.
7. ICE attempts direct connectivity; TURN is used if necessary.
8. Session authorization and permissions are validated before data channels become active.
9. Either endpoint can terminate the session; revocation blocks future sessions.

## Security boundaries
- TLS for API and signalling.
- WebRTC DTLS-SRTP/SCTP transport security.
- Device private keys remain local.
- Short-lived session authorization.
- Permission scopes: view_screen, control_input, transfer_files, clipboard.
- Unattended access is opt-in, visibly indicated and revocable.
- No bypass of UAC secure desktop, lock-screen protections or OS permission boundaries.
- Audit security-sensitive actions without logging secrets or file contents.

## Performance
Start with H.264 and capability-based hardware encoding. Adapt resolution, frame rate and bitrate to network conditions. Prioritize control messages over bulk transfer. Bound buffers and apply backpressure. Measure setup time, latency, frame rate, bitrate, CPU and memory.

## Ray-X integration boundary
VEYLO remains independently installable and operable. Future Ray-X integration uses versioned SDK/API contracts. Do not assume shared databases or credentials; identity federation is a separate future design.
