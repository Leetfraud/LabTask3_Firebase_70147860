package com.uol.lostfound;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Scenario 2 — the live board.
 * Shows every post from LostFound as a card, newest first, and stays live.
 * Tapping a card marks that item as Returned for everyone.
 */
public class MainActivity extends AppCompatActivity implements LostItemAdapter.OnItemClickListener {

    private final ArrayList<LostItem> itemList = new ArrayList<>();
    private LostItemAdapter adapter;
    private TextView tvEmpty;
    private ProgressBar progress;

    private DatabaseReference ref;              // points to the "LostFound" node
    private ValueEventListener boardListener;   // kept in a field so we can remove it in onDestroy()

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        tvEmpty = findViewById(R.id.tvEmpty);
        progress = findViewById(R.id.progress);

        // "Post an Item" opens the form (Scenario 1)
        Button btnPostAnItem = findViewById(R.id.btnPostAnItem);
        btnPostAnItem.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, PostItemActivity.class)));

        // RecyclerView + adapter (Lab 7)
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new LostItemAdapter(itemList, this);
        recyclerView.setAdapter(adapter);

        ref = FirebaseRefs.lostFound();

        // Step 2: the live read. onDataChange() runs once now and again on every change under LostFound.
        boardListener = new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                progress.setVisibility(View.GONE);

                itemList.clear();
                for (DataSnapshot child : snapshot.getChildren()) {
                    LostItem item = child.getValue(LostItem.class);
                    if (item != null) {
                        itemList.add(item);
                    }
                }
                // push() keys are time-ordered, so reversing puts the newest post on top
                Collections.reverse(itemList);
                adapter.notifyDataSetChanged();

                // Step 4: empty-board message when LostFound has no children
                tvEmpty.setVisibility(snapshot.hasChildren() ? View.GONE : View.VISIBLE);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                progress.setVisibility(View.GONE);
                Toast.makeText(MainActivity.this,
                        "Database error: " + error.getMessage(), Toast.LENGTH_LONG).show();
            }
        };
        ref.addValueEventListener(boardListener);
    }

    // Step 3: tapping a card writes "Returned" to that item's status child only
    @Override
    public void onItemClick(LostItem item) {
        if ("Returned".equals(item.getStatus())) {
            Toast.makeText(this, item.getItemName() + " is already returned", Toast.LENGTH_SHORT).show();
            return;
        }
        ref.child(item.getId()).child("status").setValue("Returned");
        Toast.makeText(this, item.getItemName() + " marked as Returned", Toast.LENGTH_SHORT).show();
    }

    // Step 4: stop listening when the screen is destroyed, so we don't leak the listener
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (boardListener != null) {
            ref.removeEventListener(boardListener);
        }
    }
}
