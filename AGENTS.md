# Repository guide

- Study Ticket (`cu.xetid.ticket`). Keep raw JADX files in src/ and reviewed Java in app/src/main/java/.
- Read [architecture](docs/architecture.md) for scope, evidence and decompiler limits.
- [Security analysis](docs/security.md) documents Android permissions, configuration and review limits.
- [Unmapped source review](docs/unmapped-source-review.md) classifies generated, empty and blocked sources.
- Keep APKs, full JADX exports and smali archives local. Record class links in mappings/classes.json.
- Update TODO.md and run make inventory after reconstruction changes.
- Add dated CHANGELOG.md entries with APK filename and SHA-256. Link new docs here.
