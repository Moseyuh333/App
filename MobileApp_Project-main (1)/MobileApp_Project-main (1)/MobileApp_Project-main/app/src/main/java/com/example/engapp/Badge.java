package com.example.engapp;

import java.util.ArrayList;
import java.util.List;

/**
 * Model class representing a Badge that users can earn
 * Badges are achievements for different learning milestones
 */
public class Badge {
    private String id;
    private String name;
    private String description;
    private String icon;
    private String category;
    private int requiredXP;
    private int requiredStreak;
    private int requiredCompletions;
    private boolean unlocked;

    public Badge() {
        this.unlocked = false;
    }

    public Badge(String id, String name, String description, String icon, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.icon = icon;
        this.category = category;
        this.unlocked = false;
    }

    // Static method to get all available badges
    public static List<Badge> getAllBadges() {
        List<Badge> badges = new ArrayList<>();

        // Backend Badges
        badges.add(new Badge("backend_starter", "Backend Starter", "Complete 5 Backend English lessons", "🔧", "Backend"));
        badges.add(new Badge("backend_intermediate", "Backend Developer", "Complete 15 Backend English lessons", "⚙️", "Backend"));
        badges.add(new Badge("backend_master", "Backend Master", "Complete 30 Backend English lessons", "🏆", "Backend"));

        // System Design Badges
        badges.add(new Badge("design_starter", "Design Thinker", "Complete 5 System Design lessons", "📐", "System Design"));
        badges.add(new Badge("design_intermediate", "System Architect", "Complete 15 System Design lessons", "🏗️", "System Design"));
        badges.add(new Badge("design_master", "System Design Expert", "Complete 30 System Design lessons", "🎯", "System Design"));

        // DevOps Badges
        badges.add(new Badge("devops_starter", "DevOps Beginner", "Complete 5 DevOps lessons", "☁️", "DevOps"));
        badges.add(new Badge("devops_intermediate", "Cloud Engineer", "Complete 15 DevOps lessons", "🚀", "DevOps"));
        badges.add(new Badge("devops_master", "DevOps Expert", "Complete 30 DevOps lessons", "⚡", "DevOps"));

        // Interview Badges
        badges.add(new Badge("interview_starter", "Interview Ready", "Complete 5 Interview practice sessions", "💬", "Interview"));
        badges.add(new Badge("interview_intermediate", "Interview Pro", "Complete 15 Interview practice sessions", "🎤", "Interview"));
        badges.add(new Badge("interview_master", "Interview Master", "Complete 30 Interview practice sessions", "🌟", "Interview"));

        // Vocabulary Badges
        badges.add(new Badge("vocab_starter", "Word Collector", "Learn 50 vocabulary words", "📚", "Vocabulary"));
        badges.add(new Badge("vocab_intermediate", "Word Expert", "Learn 150 vocabulary words", "📖", "Vocabulary"));
        badges.add(new Badge("vocab_master", "Dictionary Master", "Learn 300 vocabulary words", "🎓", "Vocabulary"));

        // XP Badges
        badges.add(new Badge("xp_100", "First Steps", "Earn 100 XP", "⭐", "XP"));
        badges.add(new Badge("xp_500", "Rising Star", "Earn 500 XP", "🌟", "XP"));
        badges.add(new Badge("xp_1000", "XP Hunter", "Earn 1000 XP", "💫", "XP"));
        badges.add(new Badge("xp_5000", "XP Champion", "Earn 5000 XP", "🏅", "XP"));
        badges.add(new Badge("xp_10000", "XP Legend", "Earn 10000 XP", "🏆", "XP"));

        // Streak Badges
        badges.add(new Badge("streak_7", "Week Warrior", "Maintain a 7-day streak", "🔥", "Streak"));
        badges.add(new Badge("streak_14", "Fortnight Fighter", "Maintain a 14-day streak", "🔥🔥", "Streak"));
        badges.add(new Badge("streak_30", "Monthly Master", "Maintain a 30-day streak", "🔥🔥🔥", "Streak"));
        badges.add(new Badge("streak_60", "Dedication Hero", "Maintain a 60-day streak", "💪", "Streak"));
        badges.add(new Badge("streak_100", "Century Champion", "Maintain a 100-day streak", "👑", "Streak"));

        // Special Badges
        badges.add(new Badge("early_bird", "Early Bird", "Complete a lesson before 8 AM", "🌅", "Special"));
        badges.add(new Badge("night_owl", "Night Owl", "Complete a lesson after 10 PM", "🦉", "Special"));
        badges.add(new Badge("weekend_warrior", "Weekend Warrior", "Learn on both Saturday and Sunday", "🎮", "Special"));
        badges.add(new Badge("perfect_score", "Perfect Score", "Get 100% on any quiz", "💯", "Special"));
        badges.add(new Badge("english_speaker", "English Speaker", "Complete all speaking exercises", "🗣️", "Special"));

        return badges;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getRequiredXP() {
        return requiredXP;
    }

    public void setRequiredXP(int requiredXP) {
        this.requiredXP = requiredXP;
    }

    public int getRequiredStreak() {
        return requiredStreak;
    }

    public void setRequiredStreak(int requiredStreak) {
        this.requiredStreak = requiredStreak;
    }

    public int getRequiredCompletions() {
        return requiredCompletions;
    }

    public void setRequiredCompletions(int requiredCompletions) {
        this.requiredCompletions = requiredCompletions;
    }

    public boolean isUnlocked() {
        return unlocked;
    }

    public void setUnlocked(boolean unlocked) {
        this.unlocked = unlocked;
    }
}

