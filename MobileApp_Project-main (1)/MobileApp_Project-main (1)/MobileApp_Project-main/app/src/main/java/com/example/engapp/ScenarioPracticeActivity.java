package com.example.engapp;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ScenarioPracticeActivity extends AppCompatActivity {
    private TextView tvScenarioTitle, tvScenarioDescription, tvQuizQuestion;
    private TextView tvResult, tvExplanation;
    private RecyclerView recyclerDialogue;
    private RadioGroup radioGroupOptions;
    private Button btnSubmitQuiz, btnNextScenario;
    private CardView cardResult;
    private ImageView btnBack;
    private LinearLayout layoutQuiz;

    private List<Scenario> scenarios;
    private int currentScenarioIndex = 0;
    private Scenario currentScenario;
    private ScenarioDialogueAdapter dialogueAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scenario_practice);

        initViews();
        loadScenarios();
        setupListeners();
        displayScenario();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        tvScenarioTitle = findViewById(R.id.tvScenarioTitle);
        tvScenarioDescription = findViewById(R.id.tvScenarioDescription);
        recyclerDialogue = findViewById(R.id.recyclerDialogue);
        layoutQuiz = findViewById(R.id.layoutQuiz);
        tvQuizQuestion = findViewById(R.id.tvQuizQuestion);
        radioGroupOptions = findViewById(R.id.radioGroupOptions);
        btnSubmitQuiz = findViewById(R.id.btnSubmitQuiz);
        cardResult = findViewById(R.id.cardResult);
        tvResult = findViewById(R.id.tvResult);
        tvExplanation = findViewById(R.id.tvExplanation);
        btnNextScenario = findViewById(R.id.btnNextScenario);

        recyclerDialogue.setLayoutManager(new LinearLayoutManager(this));
    }

    private void loadScenarios() {
        scenarios = Scenario.getAllScenarios();
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());

        btnSubmitQuiz.setOnClickListener(v -> submitQuiz());

        btnNextScenario.setOnClickListener(v -> {
            currentScenarioIndex++;
            if (currentScenarioIndex >= scenarios.size()) {
                currentScenarioIndex = 0; // Loop back to first scenario
                Toast.makeText(this, "Starting from the beginning", Toast.LENGTH_SHORT).show();
            }
            displayScenario();
        });
    }

    private void displayScenario() {
        if (scenarios == null || scenarios.isEmpty()) {
            Toast.makeText(this, "No scenarios available", Toast.LENGTH_SHORT).show();
            return;
        }

        currentScenario = scenarios.get(currentScenarioIndex);

        // Set title and description
        tvScenarioTitle.setText(currentScenario.getTitle());
        tvScenarioDescription.setText(currentScenario.getDescription());

        // Display dialogue
        dialogueAdapter = new ScenarioDialogueAdapter(this, currentScenario.getDialogues());
        recyclerDialogue.setAdapter(dialogueAdapter);

        // Display quiz
        tvQuizQuestion.setText(currentScenario.getQuizQuestion());
        radioGroupOptions.removeAllViews();

        List<String> options = currentScenario.getQuizOptions();
        for (int i = 0; i < options.size(); i++) {
            RadioButton radioButton = new RadioButton(this);
            radioButton.setText(options.get(i));
            radioButton.setId(i);
            radioButton.setPadding(16, 16, 16, 16);
            radioButton.setTextSize(14);
            radioGroupOptions.addView(radioButton);
        }

        // Reset UI
        cardResult.setVisibility(View.GONE);
        layoutQuiz.setVisibility(View.VISIBLE);
        btnSubmitQuiz.setEnabled(true);
        radioGroupOptions.clearCheck();
    }

    private void submitQuiz() {
        int selectedId = radioGroupOptions.getCheckedRadioButtonId();

        if (selectedId == -1) {
            Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show();
            return;
        }

        btnSubmitQuiz.setEnabled(false);

        boolean isCorrect = selectedId == currentScenario.getCorrectAnswerIndex();

        // Show result
        cardResult.setVisibility(View.VISIBLE);

        if (isCorrect) {
            tvResult.setText("✓ Correct!");
            tvResult.setTextColor(getResources().getColor(R.color.success_green));
        } else {
            tvResult.setText("✗ Incorrect");
            tvResult.setTextColor(Color.parseColor("#F44336"));

            // Highlight correct answer
            RadioButton correctButton = (RadioButton) radioGroupOptions.getChildAt(currentScenario.getCorrectAnswerIndex());
            if (correctButton != null) {
                correctButton.setTextColor(getResources().getColor(R.color.success_green));
            }
        }

        tvExplanation.setText(currentScenario.getQuizExplanation());

        // Award XP for completing scenario (+30 XP)
        XPManager xpManager = XPManager.getInstance(this);
        xpManager.awardScenarioXP();
        xpManager.updateCategoryProgress("interview", 3);
        Toast.makeText(this, "+30 XP for completing scenario! 🎭", Toast.LENGTH_SHORT).show();

        // Disable all radio buttons after submission
        for (int i = 0; i < radioGroupOptions.getChildCount(); i++) {
            radioGroupOptions.getChildAt(i).setEnabled(false);
        }
    }
}

