# VEYLO Protocol Baseline

## Versioning
All application messages and contracts carry a protocol version. Breaking changes require a new major version or explicitly negotiated capability.

## Logical channels
- signalling: session request, SDP offer/answer, ICE candidates
- control: session state, permissions, keepalive, disconnect
- input: pointer, button, wheel and keyboard events
- video: Windows-to-Android screen stream
- transfer: file offers, bounded chunks, acknowledgements and completion
- clipboard: permission-gated text updates

## Session states
OFFLINE → ONLINE → REQUESTED → AUTHORIZING → NEGOTIATING → CONNECTING → CONNECTED → RECONNECTING → DISCONNECTED

Every transition defines authorization, timeout, retry and terminal error behaviour.

## Input rules
Accept input only for a connected session with control_input permission. Validate message size, event type, key/button codes and rate. Reject input after expiry or revocation.

## Transfer rules
Transfers require transfer_files permission and recipient acceptance. Use bounded chunks, backpressure, cancellation, resumable identifiers and integrity verification. Initial chunk target: 256 KiB, subject to testing.

## Error categories
AUTH_FAILED, DEVICE_OFFLINE, DEVICE_REVOKED, SESSION_DENIED, SESSION_EXPIRED, PERMISSION_DENIED, NETWORK_UNREACHABLE, RELAY_UNAVAILABLE, PROTOCOL_MISMATCH, TRANSFER_INTEGRITY_FAILED.
