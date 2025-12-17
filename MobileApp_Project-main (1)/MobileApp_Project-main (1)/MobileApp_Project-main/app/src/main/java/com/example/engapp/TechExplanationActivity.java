package com.example.engapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import java.util.List;
import java.util.Random;

public class TechExplanationActivity extends AppCompatActivity {

    private ImageView btnBack;
    private TextView tvTopic, tvQuestion, tvSampleAnswerContent;
    private EditText etAnswer;
    private Button btnSubmit, btnNewQuestion, btnShowSample;
    private CardView cardScore, cardSampleAnswer;
    private LinearLayout layoutScoreDetails;

    // Score views
    private TextView tvTotalScore, tvGrammarScore, tvVocabScore, tvKeywordScore, tvClarityScore;
    private ProgressBar progressGrammar, progressVocab, progressKeyword, progressClarity;
    private TextView tvMatchedKeywords, tvFeedback;

    private List<TechQuestion> allQuestions;
    private TechQuestion currentQuestion;
    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tech_explanation);

        initViews();
        setupListeners();
        loadQuestions();
        showNewQuestion();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        tvTopic = findViewById(R.id.tvTopic);
        tvQuestion = findViewById(R.id.tvQuestion);
        etAnswer = findViewById(R.id.etAnswer);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnNewQuestion = findViewById(R.id.btnNewQuestion);
        btnShowSample = findViewById(R.id.btnShowSample);
        cardScore = findViewById(R.id.cardScore);
        cardSampleAnswer = findViewById(R.id.cardSampleAnswer);
        tvSampleAnswerContent = findViewById(R.id.tvSampleAnswerContent);
        layoutScoreDetails = findViewById(R.id.layoutScoreDetails);

        // Score views
        tvTotalScore = findViewById(R.id.tvTotalScore);
        tvGrammarScore = findViewById(R.id.tvGrammarScore);
        tvVocabScore = findViewById(R.id.tvVocabScore);
        tvKeywordScore = findViewById(R.id.tvKeywordScore);
        tvClarityScore = findViewById(R.id.tvClarityScore);
        progressGrammar = findViewById(R.id.progressGrammar);
        progressVocab = findViewById(R.id.progressVocab);
        progressKeyword = findViewById(R.id.progressKeyword);
        progressClarity = findViewById(R.id.progressClarity);
        tvMatchedKeywords = findViewById(R.id.tvMatchedKeywords);
        tvFeedback = findViewById(R.id.tvFeedback);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());

        btnSubmit.setOnClickListener(v -> gradeAnswer());

        btnNewQuestion.setOnClickListener(v -> showNewQuestion());

        btnShowSample.setOnClickListener(v -> toggleSampleAnswer());
    }

    private void loadQuestions() {
        allQuestions = TechQuestion.getAllQuestions();
    }

    private void showNewQuestion() {
        // Select random question
        currentQuestion = allQuestions.get(random.nextInt(allQuestions.size()));

        // Update UI
        tvTopic.setText(currentQuestion.getTopic());
        tvQuestion.setText(currentQuestion.getQuestion());
        etAnswer.setText("");
        tvSampleAnswerContent.setText(currentQuestion.getSampleAnswer());

        // Hide score and sample answer
        cardScore.setVisibility(View.GONE);
        cardSampleAnswer.setVisibility(View.GONE);
        btnShowSample.setText("Show Sample Answer");
    }

    private void gradeAnswer() {
        String answer = etAnswer.getText().toString().trim();

        if (answer.isEmpty()) {
            etAnswer.setError("Please write your answer first");
            return;
        }

        // Grade the answer
        TechExplanationGrader.GradeResult result = TechExplanationGrader.grade(answer, currentQuestion);

        // Show score card
        cardScore.setVisibility(View.VISIBLE);

        // Update total score
        tvTotalScore.setText(result.totalScore + "/100");

        // Update individual scores
        tvGrammarScore.setText(result.grammarScore + "%");
        tvVocabScore.setText(result.vocabularyScore + "%");
        tvKeywordScore.setText(result.keywordScore + "%");
        tvClarityScore.setText(result.clarityScore + "%");

        // Update progress bars
        progressGrammar.setProgress(result.grammarScore);
        progressVocab.setProgress(result.vocabularyScore);
        progressKeyword.setProgress(result.keywordScore);
        progressClarity.setProgress(result.clarityScore);

        // Show matched keywords
        if (!result.matchedKeywords.isEmpty()) {
            StringBuilder keywords = new StringBuilder("✓ Keywords found: ");
            for (int i = 0; i < result.matchedKeywords.size(); i++) {
                keywords.append(result.matchedKeywords.get(i));
                if (i < result.matchedKeywords.size() - 1) {
                    keywords.append(", ");
                }
            }
            tvMatchedKeywords.setText(keywords.toString());
            tvMatchedKeywords.setVisibility(View.VISIBLE);
        } else {
            tvMatchedKeywords.setText("No technical keywords found");
            tvMatchedKeywords.setVisibility(View.VISIBLE);
        }

        // Show feedback
        tvFeedback.setText(result.feedback);

        // Award XP for completing tech explanation (+50 XP)
        XPManager xpManager = XPManager.getInstance(this);
        xpManager.awardTechExplanationXP();

        // Update category progress based on question topic
        String topic = currentQuestion.getTopic();
        if (topic != null && !topic.isEmpty()) {
            // Map topics to categories
            String category = mapTopicToCategory(topic);
            xpManager.updateCategoryProgress(category, 5);
        }

        android.widget.Toast.makeText(this, "+50 XP for tech explanation! 💡", android.widget.Toast.LENGTH_SHORT).show();

        // Scroll to show results
        cardScore.post(() -> cardScore.getParent().requestChildFocus(cardScore, cardScore));
    }

    private void toggleSampleAnswer() {
        if (cardSampleAnswer.getVisibility() == View.VISIBLE) {
            cardSampleAnswer.setVisibility(View.GONE);
            btnShowSample.setText("Show Sample Answer");
        } else {
            cardSampleAnswer.setVisibility(View.VISIBLE);
            btnShowSample.setText("Hide Sample Answer");
        }
    }

    /**
     * Map tech question topics to progress categories
     */
    private String mapTopicToCategory(String topic) {
        String topicLower = topic.toLowerCase();

        // Backend related
        if (topicLower.contains("api") || topicLower.contains("rest") ||
            topicLower.contains("database") || topicLower.contains("sql") ||
            topicLower.contains("server") || topicLower.contains("backend")) {
            return "backend";
        }

        // System Design related
        if (topicLower.contains("microservice") || topicLower.contains("architecture") ||
            topicLower.contains("scalability") || topicLower.contains("cache") ||
            topicLower.contains("load balancing") || topicLower.contains("system design")) {
            return "system design";
        }

        // DevOps related
        if (topicLower.contains("docker") || topicLower.contains("kubernetes") ||
            topicLower.contains("ci/cd") || topicLower.contains("deployment") ||
            topicLower.contains("devops") || topicLower.contains("cloud")) {
            return "devops";
        }

        // Default to backend
        return "backend";
    }
}

