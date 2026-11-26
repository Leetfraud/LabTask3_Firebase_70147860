package com.uol.lostfound;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DatabaseReference;

/**
 * Scenario 1 — the Post Item screen.
 * Reads the form, refuses empty fields, and writes one LostItem under LostFound/<push key>.
 */
public class PostItemActivity extends AppCompatActivity {

    private EditText etItemName, etLocation, etContact;
    private RadioGroup rgType;
    private Button btnPost;

    private DatabaseReference ref;   // points to the "LostFound" node

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_post_item);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        etItemName = findViewById(R.id.etItemName);
        etLocation = findViewById(R.id.etLocation);
        etContact = findViewById(R.id.etContact);
        rgType = findViewById(R.id.rgType);
        btnPost = findViewById(R.id.btnPost);

        ref = FirebaseRefs.lostFound();

        btnPost.setOnClickListener(v -> postItem());
    }

    private void postItem() {
        String itemName = etItemName.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        String contact = etContact.getText().toString().trim();

        // Step 3: refuse empty fields with setError()
        if (TextUtils.isEmpty(itemName)) {
            etItemName.setError("Item name is required");
            etItemName.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(location)) {
            etLocation.setError("Location is required");
            etLocation.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(contact)) {
            etContact.setError("Contact is required");
            etContact.requestFocus();
            return;
        }

        String type = (rgType.getCheckedRadioButtonId() == R.id.rbFound) ? "Found" : "Lost";

        // Step 4: push() makes a new unique key; we keep it as the item's id
        String key = ref.push().getKey();
        if (key == null) {
            Toast.makeText(this, "Could not create a key", Toast.LENGTH_SHORT).show();
            return;
        }

        LostItem item = new LostItem(key, itemName, type, location, contact, "Open");

        // Stop double-taps while the write is in progress
        btnPost.setEnabled(false);
        btnPost.setText(R.string.posting);

        // setValue() writes the post under LostFound/<key>.
        // The completion listener runs once the SERVER confirms (or rejects) the write.
        ref.child(key).setValue(item, (error, dbRef) -> {
            if (error == null) {
                Toast.makeText(PostItemActivity.this, "Item posted", Toast.LENGTH_SHORT).show();
                finish();   // back to the board
            } else {
                Toast.makeText(PostItemActivity.this,
                        "Error: " + error.getMessage(), Toast.LENGTH_LONG).show();
                btnPost.setEnabled(true);
                btnPost.setText(R.string.post_item);
            }
        });
    }
}
