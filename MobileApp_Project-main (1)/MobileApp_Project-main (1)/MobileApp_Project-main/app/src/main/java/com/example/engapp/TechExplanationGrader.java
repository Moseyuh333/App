package com.example.engapp;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TechExplanationGrader {

    public static class GradeResult {
        public int grammarScore;
        public int vocabularyScore;
        public int keywordScore;
        public int clarityScore;
        public int totalScore;
        public List<String> matchedKeywords;
        public List<String> missedKeywords;
        public String feedback;

        public GradeResult() {
            matchedKeywords = new ArrayList<>();
            missedKeywords = new ArrayList<>();
        }
    }

    /**
     * Grade the user's answer based on grammar, vocabulary, technical keywords, and clarity
     */
    public static GradeResult grade(String answer, TechQuestion question) {
        GradeResult result = new GradeResult();

        if (answer == null || answer.trim().isEmpty()) {
            result.feedback = "Please provide an answer.";
            return result;
        }

        String trimmedAnswer = answer.trim();

        // Calculate individual scores
        result.grammarScore = calculateGrammarScore(trimmedAnswer);
        result.vocabularyScore = calculateVocabularyScore(trimmedAnswer);
        result.keywordScore = calculateKeywordScore(trimmedAnswer, question.getExpectedKeywords(), result);
        result.clarityScore = calculateClarityScore(trimmedAnswer);

        // Calculate total score (weighted average)
        result.totalScore = (int) (
            result.grammarScore * 0.20 +
            result.vocabularyScore * 0.20 +
            result.keywordScore * 0.40 +
            result.clarityScore * 0.20
        );

        // Generate feedback
        result.feedback = generateFeedback(result);

        return result;
    }

    /**
     * Calculate grammar score based on:
     * - Capitalization at sentence start
     * - Proper punctuation at sentence end
     * - No double spaces
     * - Contains verbs
     */
    private static int calculateGrammarScore(String text) {
        int score = 0;
        int checks = 0;

        // Check if starts with capital letter
        checks++;
        if (Character.isUpperCase(text.charAt(0))) {
            score += 25;
        }

        // Check if ends with proper punctuation
        checks++;
        if (text.matches(".*[.!?]$")) {
            score += 25;
        }

        // Check for no double spaces
        checks++;
        if (!text.contains("  ")) {
            score += 20;
        }

        // Check for verb presence (common verbs in technical explanations)
        checks++;
        Pattern verbPattern = Pattern.compile(
            "\\b(is|are|was|were|has|have|had|do|does|did|can|could|will|would|should|" +
            "allows|enables|provides|uses|works|stores|handles|manages|creates|sends|" +
            "receives|processes|returns|performs|ensures|improves|reduces|increases)\\b",
            Pattern.CASE_INSENSITIVE
        );
        if (verbPattern.matcher(text).find()) {
            score += 30;
        }

        return Math.min(100, score);
    }

    /**
     * Calculate vocabulary score based on:
     * - Number of unique words
     * - Word variety
     * - Use of technical vocabulary
     */
    private static int calculateVocabularyScore(String text) {
        // Split into words
        String[] words = text.toLowerCase().split("\\W+");
        Set<String> uniqueWords = new HashSet<>();

        for (String word : words) {
            if (!word.isEmpty() && word.length() > 2) {
                uniqueWords.add(word);
            }
        }

        int uniqueCount = uniqueWords.size();
        int totalWords = words.length;

        // Score based on unique word count
        int score;
        if (totalWords < 10) {
            score = 30; // Too short
        } else if (uniqueCount < 15) {
            score = 50;
        } else if (uniqueCount < 25) {
            score = 70;
        } else if (uniqueCount < 40) {
            score = 85;
        } else {
            score = 100;
        }

        // Bonus for word variety ratio
        if (totalWords > 0) {
            double varietyRatio = (double) uniqueCount / totalWords;
            if (varietyRatio > 0.6) {
                score = Math.min(100, score + 10);
            }
        }

        return score;
    }

    /**
     * Calculate keyword score based on:
     * - Matching expected technical keywords
     * - Using regex for flexible matching
     */
    private static int calculateKeywordScore(String text, List<String> expectedKeywords, GradeResult result) {
        String lowerText = text.toLowerCase();
        int matchedCount = 0;

        for (String keyword : expectedKeywords) {
            // Create flexible regex pattern for each keyword
            String pattern = "\\b" + Pattern.quote(keyword.toLowerCase()).replace(" ", "\\s+") + "\\b";

            // Also check for variations
            Pattern keywordPattern = Pattern.compile(pattern, Pattern.CASE_INSENSITIVE);

            if (keywordPattern.matcher(lowerText).find() || lowerText.contains(keyword.toLowerCase())) {
                matchedCount++;
                result.matchedKeywords.add(keyword);
            } else {
                result.missedKeywords.add(keyword);
            }
        }

        if (expectedKeywords.isEmpty()) {
            return 50;
        }

        // Calculate score based on percentage of matched keywords
        double percentage = (double) matchedCount / expectedKeywords.size();

        // Give partial credit - at least 5-6 keywords for a good score
        int minExpected = Math.min(6, expectedKeywords.size());
        if (matchedCount >= minExpected) {
            return Math.min(100, (int)(percentage * 100) + 20);
        }

        return (int) (percentage * 100);
    }

    /**
     * Calculate clarity score based on:
     * - Sentence length (not too short, not too long)
     * - Number of sentences
     * - Proper sentence structure
     */
    private static int calculateClarityScore(String text) {
        // Split into sentences
        String[] sentences = text.split("[.!?]+");
        List<String> validSentences = new ArrayList<>();

        for (String sentence : sentences) {
            String trimmed = sentence.trim();
            if (!trimmed.isEmpty()) {
                validSentences.add(trimmed);
            }
        }

        if (validSentences.isEmpty()) {
            return 20;
        }

        int score = 0;

        // Check number of sentences (2-6 is ideal for an explanation)
        int sentenceCount = validSentences.size();
        if (sentenceCount >= 2 && sentenceCount <= 6) {
            score += 40;
        } else if (sentenceCount == 1) {
            score += 20;
        } else if (sentenceCount > 6) {
            score += 30;
        }

        // Calculate average words per sentence
        int totalWords = 0;
        for (String sentence : validSentences) {
            totalWords += sentence.split("\\s+").length;
        }
        double avgWordsPerSentence = (double) totalWords / validSentences.size();

        // Ideal sentence length is 10-25 words
        if (avgWordsPerSentence >= 10 && avgWordsPerSentence <= 25) {
            score += 40;
        } else if (avgWordsPerSentence >= 5 && avgWordsPerSentence < 10) {
            score += 25;
        } else if (avgWordsPerSentence > 25 && avgWordsPerSentence <= 35) {
            score += 30;
        } else {
            score += 15;
        }

        // Check for explanation structure words
        Pattern structurePattern = Pattern.compile(
            "\\b(because|therefore|however|for example|such as|which|that|this means|in other words|first|second|finally)\\b",
            Pattern.CASE_INSENSITIVE
        );
        if (structurePattern.matcher(text).find()) {
            score += 20;
        }

        return Math.min(100, score);
    }

    /**
     * Generate feedback based on the scores
     */
    private static String generateFeedback(GradeResult result) {
        StringBuilder feedback = new StringBuilder();

        // Overall assessment
        if (result.totalScore >= 80) {
            feedback.append("Excellent explanation! ");
        } else if (result.totalScore >= 60) {
            feedback.append("Good explanation! ");
        } else if (result.totalScore >= 40) {
            feedback.append("Fair explanation. ");
        } else {
            feedback.append("Needs improvement. ");
        }

        // Grammar feedback
        if (result.grammarScore < 60) {
            feedback.append("Check your grammar: start with capital letters and end with proper punctuation. ");
        }

        // Vocabulary feedback
        if (result.vocabularyScore < 60) {
            feedback.append("Try to use more varied vocabulary. ");
        }

        // Keyword feedback
        if (result.keywordScore < 60) {
            feedback.append("Include more technical terms. ");
            if (!result.missedKeywords.isEmpty()) {
                int showCount = Math.min(5, result.missedKeywords.size());
                feedback.append("Consider mentioning: ");
                for (int i = 0; i < showCount; i++) {
                    feedback.append(result.missedKeywords.get(i));
                    if (i < showCount - 1) feedback.append(", ");
                }
                feedback.append(". ");
            }
        }

        // Clarity feedback
        if (result.clarityScore < 60) {
            feedback.append("Try to structure your explanation with 2-4 clear sentences. Use connecting words like 'because', 'therefore', 'for example'.");
        }

        return feedback.toString().trim();
    }
}

