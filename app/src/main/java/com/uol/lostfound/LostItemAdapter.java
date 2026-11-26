package com.uol.lostfound;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;

import android.content.res.ColorStateList;

import java.util.List;

/**
 * Scenario 2 — turns each LostItem in the list into one item_lost.xml card.
 */
public class LostItemAdapter extends RecyclerView.Adapter<LostItemAdapter.ViewHolder> {

    // Lab Task 2 — click listener interface, implemented by MainActivity
    public interface OnItemClickListener {
        void onItemClick(LostItem item);
    }

    private final List<LostItem> items;
    private final OnItemClickListener listener;

    public LostItemAdapter(List<LostItem> items, OnItemClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    // 1) Inflate one card layout
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_lost, parent, false);
        return new ViewHolder(view);
    }

    // 2) Put one item's data into the card
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        LostItem item = items.get(position);

        holder.tvItemName.setText(item.getItemName());
        holder.tvType.setText(item.getType());
        holder.tvLocation.setText("📍 " + item.getLocation());
        holder.tvContact.setText("📞 " + item.getContact());
        holder.tvStatus.setText(item.getStatus());

        // Red chip for Lost, green chip for Found
        int typeColor = "Found".equals(item.getType()) ? R.color.found : R.color.lost;
        ViewCompat.setBackgroundTintList(holder.tvType,
                ColorStateList.valueOf(ContextCompat.getColor(holder.itemView.getContext(), typeColor)));

        // Returned cards look different: grey background, faded content, grey status chip
        boolean returned = "Returned".equals(item.getStatus());
        int cardColor = returned ? R.color.card_returned : R.color.card_open;
        int statusColor = returned ? R.color.returned : R.color.open;
        holder.card.setCardBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), cardColor));
        ViewCompat.setBackgroundTintList(holder.tvStatus,
                ColorStateList.valueOf(ContextCompat.getColor(holder.itemView.getContext(), statusColor)));
        holder.card.setAlpha(returned ? 0.6f : 1f);
        holder.card.setCardElevation(returned ? 0f : dp(holder.itemView, 4));

        holder.itemView.setOnClickListener(v -> listener.onItemClick(item));
    }

    // 3) How many cards to show
    @Override
    public int getItemCount() {
        return items.size();
    }

    private static float dp(View v, int value) {
        return value * v.getResources().getDisplayMetrics().density;
    }

    // Static inner ViewHolder — finds the card's views once and keeps them
    public static class ViewHolder extends RecyclerView.ViewHolder {
        final CardView card;
        final TextView tvItemName, tvType, tvLocation, tvContact, tvStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            card = itemView.findViewById(R.id.cardItem);
            tvItemName = itemView.findViewById(R.id.tvItemName);
            tvType = itemView.findViewById(R.id.tvType);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvContact = itemView.findViewById(R.id.tvContact);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }
}
