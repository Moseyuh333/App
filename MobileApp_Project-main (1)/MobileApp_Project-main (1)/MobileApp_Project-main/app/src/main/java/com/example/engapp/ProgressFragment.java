package com.example.engapp;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.charts.RadarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.data.RadarData;
import com.github.mikephil.charting.data.RadarDataSet;
import com.github.mikephil.charting.data.RadarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.formatter.PercentFormatter;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.util.ArrayList;
import java.util.List;

/**
 * Fragment displaying Progress Dashboard for IT English learning
 * Shows progress percentages for different areas with charts using MPAndroidChart
 */
public class ProgressFragment extends Fragment {

    private XPManager xpManager;
    private LearningProgress progress;

    // XP Section
    private TextView tvTotalXP, tvLevel, tvLevelTitle, tvXPProgress;
    private ProgressBar progressXP;

    // Streak Section
    private TextView tvCurrentStreak, tvLongestStreak, tvStreakStatus, tvStreakFreezeCount;
    private CardView cardStreakFreeze;

    // Progress Bars
    private ProgressBar progressBackend, progressSystemDesign, progressDevOps,
                        progressInterview, progressVocabulary;
    private TextView tvBackendPercent, tvSystemDesignPercent, tvDevOpsPercent,
                     tvInterviewPercent, tvVocabularyPercent;

    // Charts
    private BarChart barChart;
    private PieChart pieChart;

    // Stats
    private TextView tvVideosWatched, tvQuizzesCompleted, tvScenariosCompleted,
                     tvTechExplanations, tvOverallProgress;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_progress, container, false);

        xpManager = XPManager.getInstance(requireContext());

        initViews(view);
        loadData();

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadData();
    }

    private void initViews(View view) {
        // XP Section
        tvTotalXP = view.findViewById(R.id.tvTotalXP);
        tvLevel = view.findViewById(R.id.tvLevel);
        tvLevelTitle = view.findViewById(R.id.tvLevelTitle);
        tvXPProgress = view.findViewById(R.id.tvXPProgress);
        progressXP = view.findViewById(R.id.progressXP);

        // Streak Section
        tvCurrentStreak = view.findViewById(R.id.tvCurrentStreak);
        tvLongestStreak = view.findViewById(R.id.tvLongestStreak);
        tvStreakStatus = view.findViewById(R.id.tvStreakStatus);
        tvStreakFreezeCount = view.findViewById(R.id.tvStreakFreezeCount);
        cardStreakFreeze = view.findViewById(R.id.cardStreakFreeze);

        // Progress Bars
        progressBackend = view.findViewById(R.id.progressBackend);
        progressSystemDesign = view.findViewById(R.id.progressSystemDesign);
        progressDevOps = view.findViewById(R.id.progressDevOps);
        progressInterview = view.findViewById(R.id.progressInterview);
        progressVocabulary = view.findViewById(R.id.progressVocabulary);

        tvBackendPercent = view.findViewById(R.id.tvBackendPercent);
        tvSystemDesignPercent = view.findViewById(R.id.tvSystemDesignPercent);
        tvDevOpsPercent = view.findViewById(R.id.tvDevOpsPercent);
        tvInterviewPercent = view.findViewById(R.id.tvInterviewPercent);
        tvVocabularyPercent = view.findViewById(R.id.tvVocabularyPercent);

        // Charts
        barChart = view.findViewById(R.id.barChart);
        pieChart = view.findViewById(R.id.pieChart);

        // Stats
        tvVideosWatched = view.findViewById(R.id.tvVideosWatched);
        tvQuizzesCompleted = view.findViewById(R.id.tvQuizzesCompleted);
        tvScenariosCompleted = view.findViewById(R.id.tvScenariosCompleted);
        tvTechExplanations = view.findViewById(R.id.tvTechExplanations);
        tvOverallProgress = view.findViewById(R.id.tvOverallProgress);

        // Streak Freeze Purchase Button
        if (cardStreakFreeze != null) {
            cardStreakFreeze.setOnClickListener(v -> purchaseStreakFreeze());
        }
    }

    private void loadData() {
        xpManager.loadUserData(new XPManager.DataCallback() {
            @Override
            public void onSuccess() {
                if (isAdded()) {
                    requireActivity().runOnUiThread(() -> updateUI());
                }
            }

            @Override
            public void onError(String error) {
                if (isAdded()) {
                    requireActivity().runOnUiThread(() -> updateUI());
                }
            }
        });
    }

    private void updateUI() {
        UserXP userXP = xpManager.getUserXP();
        StudyStreak streak = xpManager.getStudyStreak();
        progress = xpManager.getLearningProgress();

        // Update XP Section
        tvTotalXP.setText(String.format("%,d XP", userXP.getTotalXP()));
        tvLevel.setText("Level " + userXP.getLevel());
        tvLevelTitle.setText(userXP.getLevelTitle());

        int xpForNext = userXP.getXPForNextLevel();
        int currentXP = userXP.getTotalXP();
        int xpForCurrent = userXP.getXPForCurrentLevel();
        tvXPProgress.setText(String.format("%,d / %,d XP", currentXP - xpForCurrent, xpForNext - xpForCurrent));
        progressXP.setMax(100);
        progressXP.setProgress(userXP.getProgressToNextLevel());

        // Update Streak Section
        tvCurrentStreak.setText(streak.getStreakEmoji() + " " + streak.getCurrentStreak() + " days");
        tvLongestStreak.setText("Best: " + streak.getLongestStreak() + " days");
        tvStreakFreezeCount.setText("🧊 " + streak.getStreakFreezeCount() + " Freezes");

        if (streak.hasStudiedToday()) {
            tvStreakStatus.setText("✅ You've studied today!");
            tvStreakStatus.setTextColor(getResources().getColor(R.color.accent_green));
        } else if (streak.isStreakAtRisk()) {
            tvStreakStatus.setText("⚠️ Study now to keep your streak!");
            tvStreakStatus.setTextColor(getResources().getColor(R.color.accent_orange));
        } else {
            tvStreakStatus.setText("Start learning to build your streak!");
            tvStreakStatus.setTextColor(getResources().getColor(R.color.text_secondary));
        }

        // Update Progress Bars
        updateProgressBar(progressBackend, tvBackendPercent, progress.getBackendProgress());
        updateProgressBar(progressSystemDesign, tvSystemDesignPercent, progress.getSystemDesignProgress());
        updateProgressBar(progressDevOps, tvDevOpsPercent, progress.getDevOpsProgress());
        updateProgressBar(progressInterview, tvInterviewPercent, progress.getInterviewProgress());
        updateProgressBar(progressVocabulary, tvVocabularyPercent, progress.getVocabularyProgress());

        // Update Stats
        tvVideosWatched.setText(String.valueOf(progress.getVideosWatched()));
        tvQuizzesCompleted.setText(String.valueOf(progress.getQuizzesCompleted()));
        tvScenariosCompleted.setText(String.valueOf(progress.getScenariosCompleted()));
        tvTechExplanations.setText(String.valueOf(progress.getTechExplanationsCompleted()));
        tvOverallProgress.setText(progress.getOverallProgress() + "% Complete");

        // Update Charts
        setupBarChart();
        setupPieChart();
    }

    private void updateProgressBar(ProgressBar progressBar, TextView textView, int progress) {
        progressBar.setMax(100);
        progressBar.setProgress(progress);
        textView.setText(progress + "%");
    }

    private void setupBarChart() {
        if (barChart == null || progress == null) return;

        List<BarEntry> entries = new ArrayList<>();
        entries.add(new BarEntry(0, progress.getBackendProgress()));
        entries.add(new BarEntry(1, progress.getSystemDesignProgress()));
        entries.add(new BarEntry(2, progress.getDevOpsProgress()));
        entries.add(new BarEntry(3, progress.getInterviewProgress()));
        entries.add(new BarEntry(4, progress.getVocabularyProgress()));

        BarDataSet dataSet = new BarDataSet(entries, "Learning Progress");

        // Custom colors for each bar
        int[] colors = {
            Color.parseColor("#2563EB"), // Backend - Blue
            Color.parseColor("#7C3AED"), // System Design - Purple
            Color.parseColor("#10B981"), // DevOps - Green
            Color.parseColor("#F97316"), // Interview - Orange
            Color.parseColor("#EC4899")  // Vocabulary - Pink
        };
        dataSet.setColors(colors);
        dataSet.setValueTextSize(12f);
        dataSet.setValueTextColor(Color.BLACK);

        BarData barData = new BarData(dataSet);
        barData.setBarWidth(0.7f);

        barChart.setData(barData);
        barChart.setFitBars(true);
        barChart.getDescription().setEnabled(false);
        barChart.setDrawGridBackground(false);
        barChart.setDrawBorders(false);
        barChart.getLegend().setEnabled(false);

        // X-Axis labels
        String[] labels = {"Backend", "System\nDesign", "DevOps", "Interview", "Vocab"};
        XAxis xAxis = barChart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setGranularity(1f);
        xAxis.setDrawGridLines(false);
        xAxis.setTextSize(10f);

        // Y-Axis
        YAxis leftAxis = barChart.getAxisLeft();
        leftAxis.setAxisMinimum(0f);
        leftAxis.setAxisMaximum(100f);
        leftAxis.setDrawGridLines(true);
        leftAxis.setGridColor(Color.parseColor("#E0E0E0"));

        barChart.getAxisRight().setEnabled(false);
        barChart.animateY(1000);
        barChart.invalidate();
    }

    private void setupPieChart() {
        if (pieChart == null || progress == null) return;

        List<PieEntry> entries = new ArrayList<>();

        int backend = progress.getBackendProgress();
        int systemDesign = progress.getSystemDesignProgress();
        int devOps = progress.getDevOpsProgress();
        int interview = progress.getInterviewProgress();
        int vocabulary = progress.getVocabularyProgress();

        // Only add non-zero entries
        if (backend > 0) entries.add(new PieEntry(backend, "Backend"));
        if (systemDesign > 0) entries.add(new PieEntry(systemDesign, "System Design"));
        if (devOps > 0) entries.add(new PieEntry(devOps, "DevOps"));
        if (interview > 0) entries.add(new PieEntry(interview, "Interview"));
        if (vocabulary > 0) entries.add(new PieEntry(vocabulary, "Vocabulary"));

        // If all zero, add placeholder
        if (entries.isEmpty()) {
            entries.add(new PieEntry(100, "Not Started"));
        }

        PieDataSet dataSet = new PieDataSet(entries, "");

        // Custom colors
        int[] colors = {
            Color.parseColor("#2563EB"), // Backend - Blue
            Color.parseColor("#7C3AED"), // System Design - Purple
            Color.parseColor("#10B981"), // DevOps - Green
            Color.parseColor("#F97316"), // Interview - Orange
            Color.parseColor("#EC4899")  // Vocabulary - Pink
        };
        dataSet.setColors(colors);
        dataSet.setValueTextSize(12f);
        dataSet.setValueTextColor(Color.WHITE);
        dataSet.setSliceSpace(2f);
        dataSet.setSelectionShift(5f);

        PieData pieData = new PieData(dataSet);
        pieData.setValueFormatter(new PercentFormatter(pieChart));

        pieChart.setData(pieData);
        pieChart.setUsePercentValues(true);
        pieChart.getDescription().setEnabled(false);
        pieChart.setDrawHoleEnabled(true);
        pieChart.setHoleColor(Color.WHITE);
        pieChart.setHoleRadius(40f);
        pieChart.setTransparentCircleRadius(45f);
        pieChart.setCenterText("Progress\nOverview");
        pieChart.setCenterTextSize(14f);
        pieChart.setDrawEntryLabels(false);
        pieChart.getLegend().setEnabled(true);
        pieChart.getLegend().setWordWrapEnabled(true);
        pieChart.animateY(1000);
        pieChart.invalidate();
    }

    private void purchaseStreakFreeze() {
        UserXP userXP = xpManager.getUserXP();

        if (userXP.getTotalXP() >= StudyStreak.STREAK_FREEZE_COST) {
            boolean success = xpManager.purchaseStreakFreeze();
            if (success) {
                android.widget.Toast.makeText(requireContext(),
                    "🧊 Streak Freeze purchased! (-" + StudyStreak.STREAK_FREEZE_COST + " XP)",
                    android.widget.Toast.LENGTH_SHORT).show();
                updateUI();
            }
        } else {
            android.widget.Toast.makeText(requireContext(),
                "Not enough XP! Need " + StudyStreak.STREAK_FREEZE_COST + " XP",
                android.widget.Toast.LENGTH_SHORT).show();
        }
    }
}

