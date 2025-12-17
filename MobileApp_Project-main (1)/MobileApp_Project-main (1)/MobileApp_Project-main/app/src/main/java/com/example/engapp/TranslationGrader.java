package com.example.engapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class TranslationGrader {

    public static class GradeResult {
        public int score;
        public List<String> matchedKeywords;
        public List<String> missedKeywords;
        public String feedback;

        public GradeResult() {
            matchedKeywords = new ArrayList<>();
            missedKeywords = new ArrayList<>();
        }
    }

    public static GradeResult grade(String userTranslation, TranslationQuestion question) {
        GradeResult result = new GradeResult();

        if (userTranslation == null || userTranslation.trim().isEmpty()) {
            result.feedback = "Please provide a translation.";
            result.score = 0;
            result.missedKeywords = new ArrayList<>(question.getRequiredKeywords());
            return result;
        }

        String normalizedAnswer = normalizeText(userTranslation);

        // Check required keywords
        int requiredMatched = 0;
        for (String keyword : question.getRequiredKeywords()) {
            String normalizedKeyword = normalizeText(keyword);

            // Check if keyword is present (allow for variations)
            if (containsKeyword(normalizedAnswer, normalizedKeyword)) {
                result.matchedKeywords.add(keyword);
                requiredMatched++;
            } else {
                result.missedKeywords.add(keyword);
            }
        }

        // Calculate score based on required keywords
        int requiredCount = question.getRequiredKeywords().size();
        int requiredScore = requiredCount > 0 ? (requiredMatched * 100) / requiredCount : 0;

        // Bonus for optional keywords
        int optionalMatched = 0;
        for (String keyword : question.getOptionalKeywords()) {
            String normalizedKeyword = normalizeText(keyword);
            if (containsKeyword(normalizedAnswer, normalizedKeyword)) {
                optionalMatched++;
            }
        }

        int optionalBonus = question.getOptionalKeywords().size() > 0 ?
            (optionalMatched * 20) / question.getOptionalKeywords().size() : 0;

        // Final score (max 100)
        result.score = Math.min(100, requiredScore + optionalBonus);

        // Generate feedback
        result.feedback = generateFeedback(result, question);

        return result;
    }

    private static String normalizeText(String text) {
        // Convert to lowercase and remove extra spaces
        text = text.toLowerCase().trim().replaceAll("\\s+", " ");

        // Remove punctuation for keyword matching
        text = text.replaceAll("[^a-z0-9\\s/]", " ");

        return text;
    }

    private static boolean containsKeyword(String text, String keyword) {
        // Direct match
        if (text.contains(keyword)) {
            return true;
        }

        // Check for word boundaries (keyword as whole word)
        String pattern = "\\b" + Pattern.quote(keyword) + "\\b";
        if (Pattern.compile(pattern).matcher(text).find()) {
            return true;
        }

        // Check for variations (e.g., "deploy" matches "deployment", "deployed")
        if (keyword.length() > 4) {
            String root = keyword.substring(0, Math.min(keyword.length() - 2, keyword.length()));
            if (text.contains(root)) {
                return true;
            }
        }

        // Special cases for common variations
        if (matchesVariation(text, keyword)) {
            return true;
        }

        return false;
    }

    private static boolean matchesVariation(String text, String keyword) {
        // Database variations
        if ((keyword.equals("database") || keyword.equals("cơ sở dữ liệu")) &&
            (text.contains("database") || text.contains("db") || text.contains("co so du lieu"))) {
            return true;
        }

        // Deploy variations
        if ((keyword.equals("deploy") || keyword.equals("triển khai")) &&
            (text.contains("deploy") || text.contains("implement") || text.contains("trien khai"))) {
            return true;
        }

        // Performance variations
        if ((keyword.equals("performance") || keyword.equals("hiệu suất")) &&
            (text.contains("performance") || text.contains("hieu suat") || text.contains("efficiency"))) {
            return true;
        }

        // Cache variations
        if (keyword.equals("cache") || keyword.equals("caching")) {
            if (text.contains("cache") || text.contains("caching")) {
                return true;
            }
        }

        // Test variations
        if (keyword.contains("test") && text.contains("test")) {
            return true;
        }

        // Scale variations
        if ((keyword.equals("scale") || keyword.equals("mở rộng")) &&
            (text.contains("scale") || text.contains("scaling") || text.contains("mo rong"))) {
            return true;
        }

        return false;
    }

    private static String generateFeedback(GradeResult result, TranslationQuestion question) {
        StringBuilder feedback = new StringBuilder();

        if (result.score >= 90) {
            feedback.append("Excellent! Your translation is very accurate.");
        } else if (result.score >= 70) {
            feedback.append("Good job! Your translation captures the main meaning.");
        } else if (result.score >= 50) {
            feedback.append("Fair attempt, but some key terms are missing.");
        } else {
            feedback.append("Needs improvement. Review the required keywords.");
        }

        if (!result.missedKeywords.isEmpty()) {
            feedback.append(" Make sure to include: ").append(String.join(", ", result.missedKeywords));
        }

        // Add hint
        if (result.score < 70 && question.getHint() != null && !question.getHint().isEmpty()) {
            feedback.append("\n\nHint: ").append(question.getHint());
        }

        return feedback.toString();
    }
}

