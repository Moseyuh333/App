package com.example.engapp;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.SetOptions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manager class for XP System, Study Streak, and Learning Progress
 * Handles all gamification features including:
 * - XP earning and level progression
 * - Study streak tracking
 * - Badge awarding
 * - Learning progress tracking
 */
public class XPManager {
    private static final String TAG = "XPManager";
    private static final String PREFS_NAME = "xp_prefs";

    private static XPManager instance;
    private final FirebaseFirestore db;
    private final Context context;

    private UserXP userXP;
    private StudyStreak studyStreak;
    private LearningProgress learningProgress;

    // Callbacks
    public interface XPCallback {
        void onXPUpdated(int xpGained, boolean levelUp, int newLevel);
    }

    public interface DataCallback {
        void onSuccess();
        void onError(String error);
    }

    public interface BadgeCallback {
        void onBadgeEarned(Badge badge);
    }

    private XPCallback xpCallback;
    private BadgeCallback badgeCallback;

    private XPManager(Context context) {
        this.context = context.getApplicationContext();
        this.db = FirebaseFirestore.getInstance();
        this.userXP = new UserXP();
        this.studyStreak = new StudyStreak();
        this.learningProgress = new LearningProgress();
    }

    public static synchronized XPManager getInstance(Context context) {
        if (instance == null) {
            instance = new XPManager(context);
        }
        return instance;
    }

    public void setXPCallback(XPCallback callback) {
        this.xpCallback = callback;
    }

    public void setBadgeCallback(BadgeCallback callback) {
        this.badgeCallback = callback;
    }

    /**
     * Load user data from Firestore
     */
    public void loadUserData(DataCallback callback) {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null) {
            loadFromLocal();
            if (callback != null) callback.onSuccess();
            return;
        }

        String uid = user.getUid();
        db.collection("users").document(uid).get()
            .addOnSuccessListener(document -> {
                if (document.exists()) {
                    // Load XP data
                    Long totalXP = document.getLong("totalXP");
                    Long level = document.getLong("level");
                    List<String> badges = (List<String>) document.get("badges");

                    userXP = new UserXP(
                        totalXP != null ? totalXP.intValue() : 0,
                        level != null ? level.intValue() : 1,
                        badges
                    );

                    // Load Streak data
                    Long currentStreak = document.getLong("currentStreak");
                    Long longestStreak = document.getLong("longestStreak");
                    Long lastStudyDate = document.getLong("lastStudyDate");
                    Long streakFreezeCount = document.getLong("streakFreezeCount");

                    studyStreak = new StudyStreak(
                        currentStreak != null ? currentStreak.intValue() : 0,
                        longestStreak != null ? longestStreak.intValue() : 0,
                        lastStudyDate != null ? lastStudyDate : 0,
                        streakFreezeCount != null ? streakFreezeCount.intValue() : 0
                    );

                    // Load Progress data
                    Long backendProgress = document.getLong("backendProgress");
                    Long systemDesignProgress = document.getLong("systemDesignProgress");
                    Long devOpsProgress = document.getLong("devOpsProgress");
                    Long interviewProgress = document.getLong("interviewProgress");
                    Long vocabularyProgress = document.getLong("vocabularyProgress");
                    Long videosWatched = document.getLong("videosWatched");
                    Long quizzesCompleted = document.getLong("quizzesCompleted");
                    Long scenariosCompleted = document.getLong("scenariosCompleted");
                    Long techExplanationsCompleted = document.getLong("techExplanationsCompleted");

                    learningProgress = new LearningProgress();
                    if (backendProgress != null) learningProgress.setBackendProgress(backendProgress.intValue());
                    if (systemDesignProgress != null) learningProgress.setSystemDesignProgress(systemDesignProgress.intValue());
                    if (devOpsProgress != null) learningProgress.setDevOpsProgress(devOpsProgress.intValue());
                    if (interviewProgress != null) learningProgress.setInterviewProgress(interviewProgress.intValue());
                    if (vocabularyProgress != null) learningProgress.setVocabularyProgress(vocabularyProgress.intValue());
                    if (videosWatched != null) learningProgress.setVideosWatched(videosWatched.intValue());
                    if (quizzesCompleted != null) learningProgress.setQuizzesCompleted(quizzesCompleted.intValue());
                    if (scenariosCompleted != null) learningProgress.setScenariosCompleted(scenariosCompleted.intValue());
                    if (techExplanationsCompleted != null) learningProgress.setTechExplanationsCompleted(techExplanationsCompleted.intValue());

                    saveToLocal();
                }

                if (callback != null) callback.onSuccess();
            })
            .addOnFailureListener(e -> {
                Log.e(TAG, "Error loading user data: " + e.getMessage());
                loadFromLocal();
                if (callback != null) callback.onError(e.getMessage());
            });
    }

    /**
     * Save user data to Firestore
     */
    public void saveUserData() {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null) {
            saveToLocal();
            return;
        }

        String uid = user.getUid();
        Map<String, Object> data = new HashMap<>();

        // XP data
        data.put("totalXP", userXP.getTotalXP());
        data.put("level", userXP.getLevel());
        data.put("badges", userXP.getBadges());

        // Streak data
        data.put("currentStreak", studyStreak.getCurrentStreak());
        data.put("longestStreak", studyStreak.getLongestStreak());
        data.put("lastStudyDate", studyStreak.getLastStudyDate());
        data.put("streakFreezeCount", studyStreak.getStreakFreezeCount());

        // Progress data
        data.put("backendProgress", learningProgress.getBackendProgress());
        data.put("systemDesignProgress", learningProgress.getSystemDesignProgress());
        data.put("devOpsProgress", learningProgress.getDevOpsProgress());
        data.put("interviewProgress", learningProgress.getInterviewProgress());
        data.put("vocabularyProgress", learningProgress.getVocabularyProgress());
        data.put("videosWatched", learningProgress.getVideosWatched());
        data.put("quizzesCompleted", learningProgress.getQuizzesCompleted());
        data.put("scenariosCompleted", learningProgress.getScenariosCompleted());
        data.put("techExplanationsCompleted", learningProgress.getTechExplanationsCompleted());

        data.put("lastUpdated", FieldValue.serverTimestamp());

        db.collection("users").document(uid)
            .set(data, SetOptions.merge())
            .addOnSuccessListener(aVoid -> {
                Log.d(TAG, "User data saved successfully");
                saveToLocal();
            })
            .addOnFailureListener(e -> {
                Log.e(TAG, "Error saving user data: " + e.getMessage());
                saveToLocal();
            });
    }

    /**
     * Award XP for watching a video
     */
    public void awardVideoXP() {
        awardXP(UserXP.XP_WATCH_VIDEO, "video");
        learningProgress.incrementVideosWatched();
        studyStreak.recordStudy();
        saveUserData();
    }

    /**
     * Award XP for learning a vocabulary word
     */
    public void awardVocabularyXP() {
        awardXP(UserXP.XP_LEARN_VOCABULARY, "vocabulary");
        learningProgress.incrementVocabularyLearned();
        learningProgress.updateProgress("vocabulary", 1);
        studyStreak.recordStudy();
        saveUserData();
    }

    /**
     * Award XP for completing a quiz
     */
    public void awardQuizXP() {
        awardXP(UserXP.XP_COMPLETE_QUIZ, "quiz");
        learningProgress.incrementQuizzesCompleted();
        studyStreak.recordStudy();
        saveUserData();
    }

    /**
     * Award XP for completing a scenario
     */
    public void awardScenarioXP() {
        awardXP(UserXP.XP_COMPLETE_SCENARIO, "scenario");
        learningProgress.incrementScenariosCompleted();
        studyStreak.recordStudy();
        saveUserData();
    }

    /**
     * Award XP for completing a tech explanation
     */
    public void awardTechExplanationXP() {
        awardXP(UserXP.XP_TECH_EXPLANATION, "tech_explanation");
        learningProgress.incrementTechExplanationsCompleted();
        studyStreak.recordStudy();
        saveUserData();
    }

    /**
     * Award XP and check for level up
     */
    private void awardXP(int amount, String activity) {
        int oldLevel = userXP.getLevel();
        boolean levelUp = userXP.addXP(amount);
        int newLevel = userXP.getLevel();

        Log.d(TAG, "Awarded " + amount + " XP for " + activity + ". Total: " + userXP.getTotalXP() + ", Level: " + newLevel);

        // Check for XP badges
        checkXPBadges();

        // Check for streak badges
        checkStreakBadges();

        // Notify callback
        if (xpCallback != null) {
            xpCallback.onXPUpdated(amount, levelUp, newLevel);
        }
    }

    /**
     * Record study activity (for streak tracking without XP)
     */
    public void recordStudyActivity() {
        studyStreak.recordStudy();
        saveUserData();
    }

    /**
     * Update learning progress for a category
     */
    public void updateCategoryProgress(String category, int progressIncrement) {
        learningProgress.updateProgress(category, progressIncrement);
        saveUserData();
    }

    /**
     * Purchase streak freeze
     * @return true if successful
     */
    public boolean purchaseStreakFreeze() {
        if (studyStreak.purchaseStreakFreeze(userXP)) {
            saveUserData();
            return true;
        }
        return false;
    }

    /**
     * Activate streak freeze protection
     * @return true if successful
     */
    public boolean activateStreakFreeze() {
        if (studyStreak.activateStreakFreeze()) {
            saveUserData();
            return true;
        }
        return false;
    }

    /**
     * Check and award XP-based badges
     */
    private void checkXPBadges() {
        int totalXP = userXP.getTotalXP();

        checkAndAwardBadge("xp_100", totalXP >= 100);
        checkAndAwardBadge("xp_500", totalXP >= 500);
        checkAndAwardBadge("xp_1000", totalXP >= 1000);
        checkAndAwardBadge("xp_5000", totalXP >= 5000);
        checkAndAwardBadge("xp_10000", totalXP >= 10000);
    }

    /**
     * Check and award streak-based badges
     */
    private void checkStreakBadges() {
        int currentStreak = studyStreak.getCurrentStreak();

        checkAndAwardBadge("streak_7", currentStreak >= 7);
        checkAndAwardBadge("streak_14", currentStreak >= 14);
        checkAndAwardBadge("streak_30", currentStreak >= 30);
        checkAndAwardBadge("streak_60", currentStreak >= 60);
        checkAndAwardBadge("streak_100", currentStreak >= 100);
    }

    /**
     * Check condition and award badge if earned
     */
    private void checkAndAwardBadge(String badgeId, boolean condition) {
        if (condition && !userXP.hasBadge(badgeId)) {
            userXP.addBadge(badgeId);

            // Find badge details and notify
            if (badgeCallback != null) {
                for (Badge badge : Badge.getAllBadges()) {
                    if (badge.getId().equals(badgeId)) {
                        badgeCallback.onBadgeEarned(badge);
                        break;
                    }
                }
            }
        }
    }

    /**
     * Get user's earned badges with full details
     */
    public List<Badge> getEarnedBadges() {
        List<Badge> earnedBadges = new ArrayList<>();
        List<String> badgeIds = userXP.getBadges();

        if (badgeIds == null || badgeIds.isEmpty()) {
            return earnedBadges;
        }

        for (Badge badge : Badge.getAllBadges()) {
            if (badgeIds.contains(badge.getId())) {
                badge.setUnlocked(true);
                earnedBadges.add(badge);
            }
        }

        return earnedBadges;
    }

    /**
     * Save data to local SharedPreferences as backup
     */
    private void saveToLocal() {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        // XP data
        editor.putInt("totalXP", userXP.getTotalXP());
        editor.putInt("level", userXP.getLevel());

        // Streak data
        editor.putInt("currentStreak", studyStreak.getCurrentStreak());
        editor.putInt("longestStreak", studyStreak.getLongestStreak());
        editor.putLong("lastStudyDate", studyStreak.getLastStudyDate());
        editor.putInt("streakFreezeCount", studyStreak.getStreakFreezeCount());

        // Progress data
        editor.putInt("backendProgress", learningProgress.getBackendProgress());
        editor.putInt("systemDesignProgress", learningProgress.getSystemDesignProgress());
        editor.putInt("devOpsProgress", learningProgress.getDevOpsProgress());
        editor.putInt("interviewProgress", learningProgress.getInterviewProgress());
        editor.putInt("vocabularyProgress", learningProgress.getVocabularyProgress());

        editor.apply();
    }

    /**
     * Load data from local SharedPreferences
     */
    private void loadFromLocal() {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // XP data
        int totalXP = prefs.getInt("totalXP", 0);
        int level = prefs.getInt("level", 1);
        userXP = new UserXP(totalXP, level, new ArrayList<>());

        // Streak data
        int currentStreak = prefs.getInt("currentStreak", 0);
        int longestStreak = prefs.getInt("longestStreak", 0);
        long lastStudyDate = prefs.getLong("lastStudyDate", 0);
        int streakFreezeCount = prefs.getInt("streakFreezeCount", 0);
        studyStreak = new StudyStreak(currentStreak, longestStreak, lastStudyDate, streakFreezeCount);

        // Progress data
        learningProgress = new LearningProgress();
        learningProgress.setBackendProgress(prefs.getInt("backendProgress", 0));
        learningProgress.setSystemDesignProgress(prefs.getInt("systemDesignProgress", 0));
        learningProgress.setDevOpsProgress(prefs.getInt("devOpsProgress", 0));
        learningProgress.setInterviewProgress(prefs.getInt("interviewProgress", 0));
        learningProgress.setVocabularyProgress(prefs.getInt("vocabularyProgress", 0));
    }

    // Getters
    public UserXP getUserXP() {
        return userXP;
    }

    public StudyStreak getStudyStreak() {
        return studyStreak;
    }

    public LearningProgress getLearningProgress() {
        return learningProgress;
    }
}

