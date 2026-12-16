# Ticket architecture

[MainActivity](../src/cu/xetid/ticket/MainActivity.java) launches the client. The manifest registers separate location and notification services plus NotifyReceiver. Local geographic data ships in `app/assets/db_resources/` as province and municipality JSON files. The core package includes KRoomDatabase and Retrofit response wrappers.

[BookingRepeatType](../src/cu/xetid/ticket/feature/bookings/model/BookingRepeatType.java) associates NONE, WEEK and DATE with Android string resources. [LocationError](../src/cu/xetid/ticket/feature/bookings/model/LocationError.java) preserves four case-sensitive constants including ON. Both Java reconstructions omit Kotlin synthetic entries helpers.

## Extraction limits

JADX 1.5.6 reported 192 errors across the entire APK, including dependencies. Only the 108 Java files under `cu/` are inventoried. Obfuscated collaborators outside this namespace remain in local JADX output and smali. Apktool 3.0.3 decoded the manifest and resources. Each DEX has its own directory under `smali/`.

The inventory matches relative Java paths, annotations and explicit class mappings. A match establishes identity only. Runtime behavior remains unverified.
