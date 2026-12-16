# Development setup

## Requirements
- Go 1.22+
- Rust stable toolchain
- JDK 17
- Android SDK platform 35 and Android Gradle tooling

## CI
GitHub Actions runs backend tests and vet, Windows agent compilation, and Android debug assembly. A green CI run proves only that these scaffolds compile; it does not prove remote access works.

## Security review rules
- Do not commit signing keys, API credentials, TURN secrets or private device keys.
- Do not expose a control endpoint before authentication, authorization and audit coverage exist.
- Keep desktop capture and input in the logged-in interactive Windows session.
- Host approval must precede interactive control.
