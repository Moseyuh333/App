package com.example.engapp;

import java.util.HashMap;
import java.util.Map;

/**
 * Model class representing user's learning progress across different IT English areas
 * Used for the Progress Dashboard feature
 */
public class LearningProgress {
    private int backendProgress;
    private int systemDesignProgress;
    private int devOpsProgress;
    private int interviewProgress;
    private int vocabularyProgress;
    private int frontendProgress;
    private int mobileProgress;
    private int databaseProgress;
    private int securityProgress;
    private int aiMlProgress;

    // Counters for completed items
    private int videosWatched;
    private int quizzesCompleted;
    private int scenariosCompleted;
    private int techExplanationsCompleted;
    private int vocabularyLearned;
    private int totalLessonsCompleted;

    public LearningProgress() {
        this.backendProgress = 0;
        this.systemDesignProgress = 0;
        this.devOpsProgress = 0;
        this.interviewProgress = 0;
        this.vocabularyProgress = 0;
        this.frontendProgress = 0;
        this.mobileProgress = 0;
        this.databaseProgress = 0;
        this.securityProgress = 0;
        this.aiMlProgress = 0;
        this.videosWatched = 0;
        this.quizzesCompleted = 0;
        this.scenariosCompleted = 0;
        this.techExplanationsCompleted = 0;
        this.vocabularyLearned = 0;
        this.totalLessonsCompleted = 0;
    }

    /**
     * Get all progress data as a map for chart display
     */
    public Map<String, Integer> getProgressMap() {
        Map<String, Integer> progressMap = new HashMap<>();
        progressMap.put("Backend English", backendProgress);
        progressMap.put("System Design English", systemDesignProgress);
        progressMap.put("DevOps English", devOpsProgress);
        progressMap.put("Interview English", interviewProgress);
        progressMap.put("Vocabulary", vocabularyProgress);
        return progressMap;
    }

    /**
     * Get extended progress map including all categories
     */
    public Map<String, Integer> getFullProgressMap() {
        Map<String, Integer> progressMap = new HashMap<>();
        progressMap.put("Backend", backendProgress);
        progressMap.put("System Design", systemDesignProgress);
        progressMap.put("DevOps", devOpsProgress);
        progressMap.put("Interview", interviewProgress);
        progressMap.put("Vocabulary", vocabularyProgress);
        progressMap.put("Frontend", frontendProgress);
        progressMap.put("Mobile", mobileProgress);
        progressMap.put("Database", databaseProgress);
        progressMap.put("Security", securityProgress);
        progressMap.put("AI/ML", aiMlProgress);
        return progressMap;
    }

    /**
     * Calculate overall progress as an average
     */
    public int getOverallProgress() {
        int total = backendProgress + systemDesignProgress + devOpsProgress +
                    interviewProgress + vocabularyProgress;
        return total / 5;
    }

    /**
     * Update progress for a specific category
     * @param category The category name
     * @param increment Amount to increment (in percentage points)
     */
    public void updateProgress(String category, int increment) {
        switch (category.toLowerCase()) {
            case "backend":
            case "backend engineering":
                backendProgress = Math.min(100, backendProgress + increment);
                break;
            case "system design":
            case "system design / architecture":
                systemDesignProgress = Math.min(100, systemDesignProgress + increment);
                break;
            case "devops":
            case "cloud & devops":
                devOpsProgress = Math.min(100, devOpsProgress + increment);
                break;
            case "interview":
            case "interview english":
                interviewProgress = Math.min(100, interviewProgress + increment);
                break;
            case "vocabulary":
                vocabularyProgress = Math.min(100, vocabularyProgress + increment);
                break;
            case "frontend":
            case "frontend engineering":
                frontendProgress = Math.min(100, frontendProgress + increment);
                break;
            case "mobile":
            case "mobile development":
                mobileProgress = Math.min(100, mobileProgress + increment);
                break;
            case "database":
                databaseProgress = Math.min(100, databaseProgress + increment);
                break;
            case "security":
            case "cybersecurity":
                securityProgress = Math.min(100, securityProgress + increment);
                break;
            case "ai":
            case "ml":
            case "ai & machine learning":
                aiMlProgress = Math.min(100, aiMlProgress + increment);
                break;
        }
    }

    /**
     * Increment counter methods
     */
    public void incrementVideosWatched() {
        videosWatched++;
        totalLessonsCompleted++;
    }

    public void incrementQuizzesCompleted() {
        quizzesCompleted++;
        totalLessonsCompleted++;
    }

    public void incrementScenariosCompleted() {
        scenariosCompleted++;
        totalLessonsCompleted++;
    }

    public void incrementTechExplanationsCompleted() {
        techExplanationsCompleted++;
        totalLessonsCompleted++;
    }

    public void incrementVocabularyLearned() {
        vocabularyLearned++;
    }

    // Getters and Setters
    public int getBackendProgress() {
        return backendProgress;
    }

    public void setBackendProgress(int backendProgress) {
        this.backendProgress = backendProgress;
    }

    public int getSystemDesignProgress() {
        return systemDesignProgress;
    }

    public void setSystemDesignProgress(int systemDesignProgress) {
        this.systemDesignProgress = systemDesignProgress;
    }

    public int getDevOpsProgress() {
        return devOpsProgress;
    }

    public void setDevOpsProgress(int devOpsProgress) {
        this.devOpsProgress = devOpsProgress;
    }

    public int getInterviewProgress() {
        return interviewProgress;
    }

    public void setInterviewProgress(int interviewProgress) {
        this.interviewProgress = interviewProgress;
    }

    public int getVocabularyProgress() {
        return vocabularyProgress;
    }

    public void setVocabularyProgress(int vocabularyProgress) {
        this.vocabularyProgress = vocabularyProgress;
    }

    public int getFrontendProgress() {
        return frontendProgress;
    }

    public void setFrontendProgress(int frontendProgress) {
        this.frontendProgress = frontendProgress;
    }

    public int getMobileProgress() {
        return mobileProgress;
    }

    public void setMobileProgress(int mobileProgress) {
        this.mobileProgress = mobileProgress;
    }

    public int getDatabaseProgress() {
        return databaseProgress;
    }

    public void setDatabaseProgress(int databaseProgress) {
        this.databaseProgress = databaseProgress;
    }

    public int getSecurityProgress() {
        return securityProgress;
    }

    public void setSecurityProgress(int securityProgress) {
        this.securityProgress = securityProgress;
    }

    public int getAiMlProgress() {
        return aiMlProgress;
    }

    public void setAiMlProgress(int aiMlProgress) {
        this.aiMlProgress = aiMlProgress;
    }

    public int getVideosWatched() {
        return videosWatched;
    }

    public void setVideosWatched(int videosWatched) {
        this.videosWatched = videosWatched;
    }

    public int getQuizzesCompleted() {
        return quizzesCompleted;
    }

    public void setQuizzesCompleted(int quizzesCompleted) {
        this.quizzesCompleted = quizzesCompleted;
    }

    public int getScenariosCompleted() {
        return scenariosCompleted;
    }

    public void setScenariosCompleted(int scenariosCompleted) {
        this.scenariosCompleted = scenariosCompleted;
    }

    public int getTechExplanationsCompleted() {
        return techExplanationsCompleted;
    }

    public void setTechExplanationsCompleted(int techExplanationsCompleted) {
        this.techExplanationsCompleted = techExplanationsCompleted;
    }

    public int getVocabularyLearned() {
        return vocabularyLearned;
    }

    public void setVocabularyLearned(int vocabularyLearned) {
        this.vocabularyLearned = vocabularyLearned;
    }

    public int getTotalLessonsCompleted() {
        return totalLessonsCompleted;
    }

    public void setTotalLessonsCompleted(int totalLessonsCompleted) {
        this.totalLessonsCompleted = totalLessonsCompleted;
    }
}

