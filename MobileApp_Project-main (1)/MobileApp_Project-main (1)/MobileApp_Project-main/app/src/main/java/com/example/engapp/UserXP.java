package com.example.engapp;

import java.util.ArrayList;
import java.util.List;

/**
 * Model class representing user's XP (Experience Points) data
 * XP is earned through various learning activities:
 * - +10 XP: Watch video
 * - +20 XP: Complete quiz
 * - +30 XP: Complete scenario practice
 * - +50 XP: Explain technical question
 */
public class UserXP {
    private int totalXP;
    private int level;
    private List<String> badges;
    private long lastUpdated;

    // XP thresholds for each level (1-50)
    // Level 1: 0 XP, Level 2: 100 XP, Level 3: 250 XP, etc.
    private static final int[] LEVEL_THRESHOLDS = generateLevelThresholds();

    // XP rewards for different activities
    public static final int XP_WATCH_VIDEO = 10;
    public static final int XP_LEARN_VOCABULARY = 5;
    public static final int XP_COMPLETE_QUIZ = 20;
    public static final int XP_COMPLETE_SCENARIO = 30;
    public static final int XP_TECH_EXPLANATION = 50;

    // Max level
    public static final int MAX_LEVEL = 50;

    public UserXP() {
        this.totalXP = 0;
        this.level = 1;
        this.badges = new ArrayList<>();
        this.lastUpdated = System.currentTimeMillis();
    }

    public UserXP(int totalXP, int level, List<String> badges) {
        this.totalXP = totalXP;
        this.level = level;
        this.badges = badges != null ? badges : new ArrayList<>();
        this.lastUpdated = System.currentTimeMillis();
    }

    private static int[] generateLevelThresholds() {
        int[] thresholds = new int[MAX_LEVEL + 1];
        thresholds[0] = 0;
        thresholds[1] = 0;

        for (int i = 2; i <= MAX_LEVEL; i++) {
            // Progressive XP requirement: each level needs more XP
            thresholds[i] = thresholds[i - 1] + (i * 50);
        }
        return thresholds;
    }

    /**
     * Add XP and recalculate level
     * @param xp Amount of XP to add
     * @return true if level up occurred
     */
    public boolean addXP(int xp) {
        int oldLevel = this.level;
        this.totalXP += xp;
        this.level = calculateLevel(this.totalXP);
        this.lastUpdated = System.currentTimeMillis();
        return this.level > oldLevel;
    }

    /**
     * Calculate level based on total XP
     */
    public static int calculateLevel(int totalXP) {
        for (int i = MAX_LEVEL; i >= 1; i--) {
            if (totalXP >= LEVEL_THRESHOLDS[i]) {
                return i;
            }
        }
        return 1;
    }

    /**
     * Get XP required for next level
     */
    public int getXPForNextLevel() {
        if (level >= MAX_LEVEL) {
            return LEVEL_THRESHOLDS[MAX_LEVEL];
        }
        return LEVEL_THRESHOLDS[level + 1];
    }

    /**
     * Get XP required for current level
     */
    public int getXPForCurrentLevel() {
        return LEVEL_THRESHOLDS[level];
    }

    /**
     * Get progress percentage towards next level (0-100)
     */
    public int getProgressToNextLevel() {
        if (level >= MAX_LEVEL) {
            return 100;
        }

        int currentLevelXP = getXPForCurrentLevel();
        int nextLevelXP = getXPForNextLevel();
        int xpInCurrentLevel = totalXP - currentLevelXP;
        int xpNeeded = nextLevelXP - currentLevelXP;

        return (int) ((xpInCurrentLevel * 100.0) / xpNeeded);
    }

    /**
     * Get level title/rank based on level
     */
    public String getLevelTitle() {
        if (level <= 5) return "Beginner";
        if (level <= 10) return "Learner";
        if (level <= 15) return "Intermediate";
        if (level <= 20) return "Advanced";
        if (level <= 25) return "Expert";
        if (level <= 30) return "Master";
        if (level <= 35) return "Guru";
        if (level <= 40) return "Legend";
        if (level <= 45) return "Champion";
        return "IT English Pro";
    }

    // Getters and Setters
    public int getTotalXP() {
        return totalXP;
    }

    public void setTotalXP(int totalXP) {
        this.totalXP = totalXP;
        this.level = calculateLevel(totalXP);
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public List<String> getBadges() {
        return badges;
    }

    public void setBadges(List<String> badges) {
        this.badges = badges;
    }

    public void addBadge(String badge) {
        if (badges == null) {
            badges = new ArrayList<>();
        }
        if (!badges.contains(badge)) {
            badges.add(badge);
        }
    }

    public boolean hasBadge(String badge) {
        return badges != null && badges.contains(badge);
    }

    public long getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(long lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
}

