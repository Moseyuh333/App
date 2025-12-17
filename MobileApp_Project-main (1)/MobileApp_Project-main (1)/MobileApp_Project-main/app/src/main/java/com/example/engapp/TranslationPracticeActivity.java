package com.example.engapp;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import java.util.List;

public class TranslationPracticeActivity extends AppCompatActivity {
    private TextView tvInstructionTitle, tvTranslationType, tvSourceText;
    private LinearLayout layoutKeywords;
    private EditText etTranslation;
    private Button btnSubmit, btnShowAnswer, btnNextQuestion;
    private CardView cardResult;
    private TextView tvScore, tvCorrectAnswer, tvFeedback;
    private LinearLayout layoutFeedback;
    private ImageView btnBack;

    private List<TranslationQuestion> questions;
    private int currentQuestionIndex = 0;
    private TranslationQuestion currentQuestion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_translation_practice);

        initViews();
        loadQuestions();
        setupListeners();
        displayQuestion();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        tvInstructionTitle = findViewById(R.id.tvInstructionTitle);
        tvTranslationType = findViewById(R.id.tvTranslationType);
        tvSourceText = findViewById(R.id.tvSourceText);
        layoutKeywords = findViewById(R.id.layoutKeywords);
        etTranslation = findViewById(R.id.etTranslation);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnShowAnswer = findViewById(R.id.btnShowAnswer);
        btnNextQuestion = findViewById(R.id.btnNextQuestion);
        cardResult = findViewById(R.id.cardResult);
        tvScore = findViewById(R.id.tvScore);
        tvCorrectAnswer = findViewById(R.id.tvCorrectAnswer);
        tvFeedback = findViewById(R.id.tvFeedback);
        layoutFeedback = findViewById(R.id.layoutFeedback);
    }

    private void loadQuestions() {
        questions = TranslationQuestion.getAllQuestions();
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());

        btnSubmit.setOnClickListener(v -> submitTranslation());

        btnShowAnswer.setOnClickListener(v -> showAnswer());

        btnNextQuestion.setOnClickListener(v -> {
            currentQuestionIndex++;
            if (currentQuestionIndex >= questions.size()) {
                currentQuestionIndex = 0;
                Toast.makeText(this, "Starting from the beginning", Toast.LENGTH_SHORT).show();
            }
            displayQuestion();
        });
    }

    private void displayQuestion() {
        if (questions == null || questions.isEmpty()) {
            Toast.makeText(this, "No questions available", Toast.LENGTH_SHORT).show();
            return;
        }

        currentQuestion = questions.get(currentQuestionIndex);

        // Set instruction title and type
        if (currentQuestion.isVietnameseToEnglish()) {
            tvInstructionTitle.setText("Translate Vietnamese → English");
            tvTranslationType.setText("🇻🇳 → 🇬🇧");
        } else {
            tvInstructionTitle.setText("Translate English → Vietnamese");
            tvTranslationType.setText("🇬🇧 → 🇻🇳");
        }

        // Set source text
        tvSourceText.setText(currentQuestion.getSourceText());

        // Display required keywords
        layoutKeywords.removeAllViews();

        TextView keywordTitle = new TextView(this);
        keywordTitle.setText("💡 Required Keywords:");
        keywordTitle.setTextSize(14);
        keywordTitle.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
        keywordTitle.setPadding(0, 0, 0, 16);
        layoutKeywords.addView(keywordTitle);

        LinearLayout keywordsContainer = new LinearLayout(this);
        keywordsContainer.setOrientation(LinearLayout.HORIZONTAL);
        keywordsContainer.setPadding(0, 0, 0, 8);

        // Add keyword badges
        for (String keyword : currentQuestion.getRequiredKeywords()) {
            TextView keywordBadge = createKeywordBadge(keyword, true);
            keywordsContainer.addView(keywordBadge);
        }

        layoutKeywords.addView(keywordsContainer);

        // Optional keywords
        if (!currentQuestion.getOptionalKeywords().isEmpty()) {
            TextView optionalTitle = new TextView(this);
            optionalTitle.setText("✨ Optional Keywords (Bonus):");
            optionalTitle.setTextSize(12);
            optionalTitle.setTextColor(ContextCompat.getColor(this, R.color.text_secondary));
            optionalTitle.setPadding(0, 8, 0, 8);
            layoutKeywords.addView(optionalTitle);

            LinearLayout optionalContainer = new LinearLayout(this);
            optionalContainer.setOrientation(LinearLayout.HORIZONTAL);

            for (String keyword : currentQuestion.getOptionalKeywords()) {
                TextView keywordBadge = createKeywordBadge(keyword, false);
                optionalContainer.addView(keywordBadge);
            }

            layoutKeywords.addView(optionalContainer);
        }

        // Reset UI
        etTranslation.setText("");
        etTranslation.setEnabled(true);
        cardResult.setVisibility(View.GONE);
        btnSubmit.setEnabled(true);
        btnShowAnswer.setEnabled(true);
    }

    private TextView createKeywordBadge(String keyword, boolean isRequired) {
        TextView badge = new TextView(this);
        badge.setText(keyword);
        badge.setTextSize(12);
        badge.setPadding(16, 8, 16, 8);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 8, 8);
        badge.setLayoutParams(params);

        if (isRequired) {
            badge.setBackgroundColor(ContextCompat.getColor(this, R.color.primary_blue));
            badge.setTextColor(Color.WHITE);
        } else {
            badge.setBackgroundColor(ContextCompat.getColor(this, R.color.accent_orange));
            badge.setTextColor(Color.WHITE);
        }

        return badge;
    }

    private void submitTranslation() {
        String userTranslation = etTranslation.getText().toString().trim();

        if (userTranslation.isEmpty()) {
            Toast.makeText(this, "Please enter your translation", Toast.LENGTH_SHORT).show();
            return;
        }

        // Grade the translation
        TranslationGrader.GradeResult result = TranslationGrader.grade(userTranslation, currentQuestion);

        // Show result
        cardResult.setVisibility(View.VISIBLE);
        tvScore.setText(result.score + "%");

        // Color based on score
        int scoreColor;
        if (result.score >= 80) {
            scoreColor = ContextCompat.getColor(this, R.color.success_green);
        } else if (result.score >= 60) {
            scoreColor = ContextCompat.getColor(this, R.color.warning_orange);
        } else {
            scoreColor = ContextCompat.getColor(this, R.color.error_red);
        }
        tvScore.setTextColor(scoreColor);

        // Show feedback
        layoutFeedback.setVisibility(View.VISIBLE);
        tvFeedback.setText(result.feedback);

        // Award XP for completing translation (+20 XP for quiz)
        XPManager xpManager = XPManager.getInstance(this);
        xpManager.awardQuizXP();
        xpManager.updateCategoryProgress("vocabulary", 2);
        Toast.makeText(this, "+20 XP for translation practice! 🌐", Toast.LENGTH_SHORT).show();

        // Disable input after submission
        etTranslation.setEnabled(false);
        btnSubmit.setEnabled(false);
        btnShowAnswer.setEnabled(false);
    }

    private void showAnswer() {
        tvCorrectAnswer.setText("Correct answer:\n" + currentQuestion.getCorrectTranslation());
        tvCorrectAnswer.setVisibility(View.VISIBLE);
        cardResult.setVisibility(View.VISIBLE);

        // Show hint
        if (currentQuestion.getHint() != null && !currentQuestion.getHint().isEmpty()) {
            layoutFeedback.setVisibility(View.VISIBLE);
            tvFeedback.setText("Hint: " + currentQuestion.getHint());
        }
    }
}

