# Reconstruction checklist

- [x] Verify APK identity and extract Android artifacts
- [x] Document entry points and initial class mappings
- [x] Reconstruct booking enums, Retrofit response wrappers and Parcelable argument models
- [x] Reconstruct booking, transport and drive UI models and sealed events without obfuscated dependencies
- [x] Classify non-reconstructable and blocked sources in docs/unmapped-source-review.md
- [ ] Reconstruct models and JSON wrappers blocked on obfuscated app types (Measure, ProductRequest, TransportConduceData, BookingDetails, DeliveryPoint, q6/k5/X4 models)
- [ ] Trace booking recurrence selection
- [ ] Compare Room entities with bundled geography
- [ ] Review notification delivery and location state transitions
- [ ] Review remaining Java inventory against smali
- [ ] Validate reconstructed behavior in an isolated runtime
