package com.uol.lostfound;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

/**
 * One place that gives both screens the same DatabaseReference to the "LostFound" node.
 */
public final class FirebaseRefs {

    // Realtime Database URL, copied from the Firebase Console (Realtime Database → Data tab)
    public static final String DATABASE_URL = "https://uol-lostfound-default-rtdb.europe-west1.firebasedatabase.app";

    // The node that holds every post: LostFound/<push key> → LostItem
    public static final String NODE_LOST_FOUND = "LostFound";

    private FirebaseRefs() {
    }

    public static DatabaseReference lostFound() {
        return FirebaseDatabase.getInstance(DATABASE_URL).getReference(NODE_LOST_FOUND);
    }
}
