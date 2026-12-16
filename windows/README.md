# Windows Host

Initial support: Windows 10 and Windows 11.

Planned components:
- Desktop UI: C# / WinUI 3.
- Interactive session agent: Rust, running in the signed-in user's session.
- Background service: Rust Windows service for lifecycle and presence.
- Screen capture: Windows Graphics Capture with capability detection.
- Encoding: H.264 hardware acceleration where available, software fallback.
- Input: permission-checked Windows input integration.

The background service must not interact directly with the user's desktop. Use authenticated local IPC with restrictive ACLs.
