# UOL Lost & Found Board

Mobile Application Development (CS02310) — Lab Task 03, Section S.

An Android app (Java) where students post lost or found items to a shared board backed by the Firebase Realtime Database.

- **Post Item screen** (`PostItemActivity`): form with item name, Lost/Found, location and contact. Writes each post to `LostFound/<push key>` with `push()` + `setValue()`.
- **Live board** (`MainActivity`): a RecyclerView of CardViews filled by `addValueEventListener()`, newest first. Tapping a card sets that item's `status` to `Returned`.

## Run it

1. Add your own `app/google-services.json` (not included in this repo).
2. Set `DATABASE_URL` in `FirebaseRefs.java` to your Realtime Database URL.
3. Open in Android Studio and run.
