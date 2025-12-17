package com.example.engapp;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.List;

public class ProfileFragment extends Fragment {
    private CircleImageView ivAvatar;
    private TextView tvName, tvEmail;
    private Button btnLogout;
    private FirebaseAuth auth;

    // XP & Level views
    private TextView tvTotalXP, tvLevel, tvLevelTitle, tvXPProgress;
    private ProgressBar progressXP;

    // Streak views
    private TextView tvCurrentStreak, tvStreakStatus;

    // Badges
    private RecyclerView recyclerBadges;
    private BadgeAdapter badgeAdapter;
    private TextView tvBadgeCount;

    private XPManager xpManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        auth = FirebaseAuth.getInstance();
        xpManager = XPManager.getInstance(requireContext());

        ivAvatar = view.findViewById(R.id.ivAvatar);
        tvName = view.findViewById(R.id.tvName);
        tvEmail = view.findViewById(R.id.tvEmail);
        btnLogout = view.findViewById(R.id.btnLogout);

        // XP & Level views
        tvTotalXP = view.findViewById(R.id.tvTotalXP);
        tvLevel = view.findViewById(R.id.tvLevel);
        tvLevelTitle = view.findViewById(R.id.tvLevelTitle);
        tvXPProgress = view.findViewById(R.id.tvXPProgress);
        progressXP = view.findViewById(R.id.progressXP);

        // Streak views
        tvCurrentStreak = view.findViewById(R.id.tvCurrentStreak);
        tvStreakStatus = view.findViewById(R.id.tvStreakStatus);

        // Badges
        recyclerBadges = view.findViewById(R.id.recyclerBadges);
        tvBadgeCount = view.findViewById(R.id.tvBadgeCount);

        if (recyclerBadges != null) {
            recyclerBadges.setLayoutManager(new GridLayoutManager(getContext(), 3));
        }

        loadUserInfo();
        loadXPData();

        btnLogout.setOnClickListener(v -> showLogoutDialog());

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadXPData();
    }

    private void loadUserInfo() {
        FirebaseUser user = auth.getCurrentUser();
        if (user != null) {
            // Hiển thị tên
            String displayName = user.getDisplayName();
            tvName.setText(displayName != null ? displayName : "User");

            // Hiển thị email
            String email = user.getEmail();
            tvEmail.setText(email != null ? email : "No email");

            // Load avatar
            String photoUrl = user.getPhotoUrl() != null ? user.getPhotoUrl().toString() : null;
            if (photoUrl != null && !photoUrl.isEmpty()) {
                Glide.with(this)
                        .load(photoUrl)
                        .placeholder(R.drawable.avatar_circle_bg)
                        .error(R.drawable.avatar_circle_bg)
                        .into(ivAvatar);
            }
        }
    }

    private void loadXPData() {
        xpManager.loadUserData(new XPManager.DataCallback() {
            @Override
            public void onSuccess() {
                if (isAdded()) {
                    requireActivity().runOnUiThread(() -> updateXPUI());
                }
            }

            @Override
            public void onError(String error) {
                if (isAdded()) {
                    requireActivity().runOnUiThread(() -> updateXPUI());
                }
            }
        });
    }

    private void updateXPUI() {
        UserXP userXP = xpManager.getUserXP();
        StudyStreak streak = xpManager.getStudyStreak();

        // Update XP Section
        if (tvTotalXP != null) {
            tvTotalXP.setText(String.format("%,d XP", userXP.getTotalXP()));
        }
        if (tvLevel != null) {
            tvLevel.setText("Level " + userXP.getLevel());
        }
        if (tvLevelTitle != null) {
            tvLevelTitle.setText(userXP.getLevelTitle());
        }

        if (progressXP != null && tvXPProgress != null) {
            int xpForNext = userXP.getXPForNextLevel();
            int currentXP = userXP.getTotalXP();
            int xpForCurrent = userXP.getXPForCurrentLevel();
            tvXPProgress.setText(String.format("%,d / %,d XP to next level",
                currentXP - xpForCurrent, xpForNext - xpForCurrent));
            progressXP.setMax(100);
            progressXP.setProgress(userXP.getProgressToNextLevel());
        }

        // Update Streak Section
        if (tvCurrentStreak != null) {
            tvCurrentStreak.setText(streak.getStreakEmoji() + " " + streak.getCurrentStreak() + " day streak");
        }
        if (tvStreakStatus != null) {
            if (streak.hasStudiedToday()) {
                tvStreakStatus.setText("✅ You've studied today!");
                tvStreakStatus.setTextColor(getResources().getColor(R.color.accent_green));
            } else if (streak.isStreakAtRisk()) {
                tvStreakStatus.setText("⚠️ Study now to keep your streak!");
                tvStreakStatus.setTextColor(getResources().getColor(R.color.accent_orange));
            } else {
                tvStreakStatus.setText("Start learning today!");
                tvStreakStatus.setTextColor(getResources().getColor(R.color.text_secondary));
            }
        }

        // Update Badges
        List<Badge> earnedBadges = xpManager.getEarnedBadges();
        if (tvBadgeCount != null) {
            tvBadgeCount.setText(earnedBadges.size() + " Badges Earned");
        }
        if (recyclerBadges != null) {
            if (badgeAdapter == null) {
                badgeAdapter = new BadgeAdapter(getContext(), earnedBadges);
                recyclerBadges.setAdapter(badgeAdapter);
            } else {
                badgeAdapter.updateBadges(earnedBadges);
            }
        }
    }

    private void showLogoutDialog() {
        new AlertDialog.Builder(getContext())
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    auth.signOut();
                    Toast.makeText(getContext(), "Logged out successfully", Toast.LENGTH_SHORT).show();
                    
                    // Chuyển về LoginActivity
                    Intent intent = new Intent(getActivity(), LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    if (getActivity() != null) {
                        getActivity().finish();
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }
}
