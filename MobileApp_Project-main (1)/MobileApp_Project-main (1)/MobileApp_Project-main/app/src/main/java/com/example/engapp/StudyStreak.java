package com.example.engapp;

import java.util.Calendar;
import java.util.Date;

/**
 * Model class representing user's Study Streak
 * Tracks consecutive days of learning
 * Includes Streak Freeze feature (purchasable with XP)
 */
public class StudyStreak {
    private int currentStreak;
    private int longestStreak;
    private long lastStudyDate;
    private int streakFreezeCount;
    private boolean streakFreezeActive;
    private long streakFreezeExpiry;

    // Cost of streak freeze in XP
    public static final int STREAK_FREEZE_COST = 200;

    // Streak milestones
    public static final int STREAK_MILESTONE_7 = 7;
    public static final int STREAK_MILESTONE_14 = 14;
    public static final int STREAK_MILESTONE_30 = 30;
    public static final int STREAK_MILESTONE_60 = 60;
    public static final int STREAK_MILESTONE_100 = 100;

    public StudyStreak() {
        this.currentStreak = 0;
        this.longestStreak = 0;
        this.lastStudyDate = 0;
        this.streakFreezeCount = 0;
        this.streakFreezeActive = false;
        this.streakFreezeExpiry = 0;
    }

    public StudyStreak(int currentStreak, int longestStreak, long lastStudyDate, int streakFreezeCount) {
        this.currentStreak = currentStreak;
        this.longestStreak = longestStreak;
        this.lastStudyDate = lastStudyDate;
        this.streakFreezeCount = streakFreezeCount;
        this.streakFreezeActive = false;
        this.streakFreezeExpiry = 0;
    }

    /**
     * Record study activity for today
     * @return true if this is the first study of the day
     */
    public boolean recordStudy() {
        long today = getStartOfDay(System.currentTimeMillis());
        long lastDay = getStartOfDay(lastStudyDate);

        // If already studied today, no change
        if (today == lastDay) {
            return false;
        }

        // If studied yesterday, increment streak
        long yesterday = today - (24 * 60 * 60 * 1000);
        if (lastDay == yesterday) {
            currentStreak++;
        }
        // If missed a day but have streak freeze
        else if (lastDay < yesterday && streakFreezeActive && lastDay >= yesterday - (24 * 60 * 60 * 1000)) {
            streakFreezeActive = false;
            currentStreak++; // Continue the streak
        }
        // If missed more than one day, reset streak
        else if (lastDay < yesterday) {
            // Check if streak freeze can save us (only for 1 missed day)
            if (streakFreezeCount > 0 && lastDay == yesterday - (24 * 60 * 60 * 1000)) {
                streakFreezeCount--;
                streakFreezeActive = false;
                currentStreak++; // Continue the streak
            } else {
                currentStreak = 1; // Reset to 1 (starting new streak today)
            }
        }
        // First time studying
        else {
            currentStreak = 1;
        }

        // Update longest streak
        if (currentStreak > longestStreak) {
            longestStreak = currentStreak;
        }

        lastStudyDate = System.currentTimeMillis();
        return true;
    }

    /**
     * Check if streak is still active (studied today or yesterday)
     */
    public boolean isStreakActive() {
        if (lastStudyDate == 0) return false;

        long today = getStartOfDay(System.currentTimeMillis());
        long lastDay = getStartOfDay(lastStudyDate);
        long yesterday = today - (24 * 60 * 60 * 1000);

        return lastDay >= yesterday;
    }

    /**
     * Check if user has studied today
     */
    public boolean hasStudiedToday() {
        if (lastStudyDate == 0) return false;

        long today = getStartOfDay(System.currentTimeMillis());
        long lastDay = getStartOfDay(lastStudyDate);

        return today == lastDay;
    }

    /**
     * Check if streak is at risk (didn't study today but studied yesterday)
     */
    public boolean isStreakAtRisk() {
        if (lastStudyDate == 0) return false;

        long today = getStartOfDay(System.currentTimeMillis());
        long lastDay = getStartOfDay(lastStudyDate);
        long yesterday = today - (24 * 60 * 60 * 1000);

        return lastDay == yesterday;
    }

    /**
     * Activate streak freeze for protection
     * @return true if successfully activated
     */
    public boolean activateStreakFreeze() {
        if (streakFreezeCount > 0) {
            streakFreezeActive = true;
            streakFreezeExpiry = System.currentTimeMillis() + (24 * 60 * 60 * 1000);
            return true;
        }
        return false;
    }

    /**
     * Purchase streak freeze with XP
     * @param userXP User's XP object
     * @return true if purchase was successful
     */
    public boolean purchaseStreakFreeze(UserXP userXP) {
        if (userXP.getTotalXP() >= STREAK_FREEZE_COST) {
            userXP.setTotalXP(userXP.getTotalXP() - STREAK_FREEZE_COST);
            streakFreezeCount++;
            return true;
        }
        return false;
    }

    /**
     * Get streak display emoji based on streak length
     */
    public String getStreakEmoji() {
        if (currentStreak >= 100) return "👑🔥";
        if (currentStreak >= 60) return "💪🔥";
        if (currentStreak >= 30) return "🔥🔥🔥";
        if (currentStreak >= 14) return "🔥🔥";
        if (currentStreak >= 7) return "🔥";
        if (currentStreak >= 1) return "✨";
        return "💤";
    }

    /**
     * Get streak milestone message
     */
    public String getStreakMilestone() {
        if (currentStreak >= 100) return "🎉 100-day streak! LEGENDARY!";
        if (currentStreak >= 60) return "💪 60-day streak! Incredible dedication!";
        if (currentStreak >= 30) return "🔥 30-day streak! One month strong!";
        if (currentStreak >= 14) return "🔥 14-day streak! Two weeks warrior!";
        if (currentStreak >= 7) return "🔥 7-day streak! One week complete!";
        return null;
    }

    /**
     * Get the start of day (midnight) for a timestamp
     */
    private long getStartOfDay(long timestamp) {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(timestamp);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTimeInMillis();
    }

    // Getters and Setters
    public int getCurrentStreak() {
        return currentStreak;
    }

    public void setCurrentStreak(int currentStreak) {
        this.currentStreak = currentStreak;
    }

    public int getLongestStreak() {
        return longestStreak;
    }

    public void setLongestStreak(int longestStreak) {
        this.longestStreak = longestStreak;
    }

    public long getLastStudyDate() {
        return lastStudyDate;
    }

    public void setLastStudyDate(long lastStudyDate) {
        this.lastStudyDate = lastStudyDate;
    }

    public int getStreakFreezeCount() {
        return streakFreezeCount;
    }

    public void setStreakFreezeCount(int streakFreezeCount) {
        this.streakFreezeCount = streakFreezeCount;
    }

    public boolean isStreakFreezeActive() {
        return streakFreezeActive;
    }

    public void setStreakFreezeActive(boolean streakFreezeActive) {
        this.streakFreezeActive = streakFreezeActive;
    }

    public long getStreakFreezeExpiry() {
        return streakFreezeExpiry;
    }

    public void setStreakFreezeExpiry(long streakFreezeExpiry) {
        this.streakFreezeExpiry = streakFreezeExpiry;
    }
}

