package com.example.engapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/**
 * Adapter for displaying badges in a RecyclerView
 */
public class BadgeAdapter extends RecyclerView.Adapter<BadgeAdapter.BadgeViewHolder> {

    private Context context;
    private List<Badge> badges;

    public BadgeAdapter(Context context, List<Badge> badges) {
        this.context = context;
        this.badges = badges;
    }

    @NonNull
    @Override
    public BadgeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_badge, parent, false);
        return new BadgeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BadgeViewHolder holder, int position) {
        Badge badge = badges.get(position);

        holder.tvIcon.setText(badge.getIcon());
        holder.tvName.setText(badge.getName());
        holder.tvDescription.setText(badge.getDescription());

        // Set opacity based on unlocked status
        if (badge.isUnlocked()) {
            holder.cardBadge.setAlpha(1.0f);
            holder.tvLocked.setVisibility(View.GONE);
        } else {
            holder.cardBadge.setAlpha(0.5f);
            holder.tvLocked.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public int getItemCount() {
        return badges != null ? badges.size() : 0;
    }

    public void updateBadges(List<Badge> newBadges) {
        this.badges = newBadges;
        notifyDataSetChanged();
    }

    static class BadgeViewHolder extends RecyclerView.ViewHolder {
        CardView cardBadge;
        TextView tvIcon, tvName, tvDescription, tvLocked;

        public BadgeViewHolder(@NonNull View itemView) {
            super(itemView);
            cardBadge = itemView.findViewById(R.id.cardBadge);
            tvIcon = itemView.findViewById(R.id.tvBadgeIcon);
            tvName = itemView.findViewById(R.id.tvBadgeName);
            tvDescription = itemView.findViewById(R.id.tvBadgeDescription);
            tvLocked = itemView.findViewById(R.id.tvLocked);
        }
    }
}

