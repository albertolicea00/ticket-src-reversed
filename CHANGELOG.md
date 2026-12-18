# Changelog

## 2026-12-17 — Ticket - v2.2.0.apk — SHA-256: `964f3b9817e41cee77bea8a55c6da86971c3674147c2b0e38db008ba3fd31e2b`

- Reconstructed 17 model classes: booking enums, BeneficiaryDTO, LocationUiState, DeliveryPointUi, Retrofit response wrappers, RulesValueDTO, LinkArgs and PaymentArgs.
- Resolved the shared Parcelable creators for LinkArgs and PaymentArgs from smali.
- Compiled reviewed Java with javac against android-36, Gson and androidx.annotation using a local R stub.
- Recorded 19 class mappings and added model reconstruction tasks to TODO.md.

## 2026-12-16 — Ticket - v2.2.0.apk — SHA-256: `964f3b9817e41cee77bea8a55c6da86971c3674147c2b0e38db008ba3fd31e2b`

- Added the security analysis and linked it from the project overview.
- Extracted 108 application Java files, manifest, resources and assets. Archived local smali.
- Documented Android entry points and mapped 2 initial Java reconstructions.
- Added verification, search, progress and inventory tooling and cross-repository links.
- Excluded local analysis outputs, signing files and compiled artifacts from Git.
- Redacted the Maps API key from the manifest and repeat extractions.
- Limited tracked resources to base Android XML and selected text assets. Full decoded resources remain local.
