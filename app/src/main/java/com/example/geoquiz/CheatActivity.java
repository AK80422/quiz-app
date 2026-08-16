package com.example.geoquiz;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

public class CheatActivity extends AppCompatActivity {

    private static final String EXTRA_ANSWER_IS_TRUE = "com.example.geoquiz.answer_is_true";
    private static final String EXTRA_ANSWER_SHOWN = "com.example.geoquiz.answer_shown";

    private Button showAnswerButton;

    private ImageButton backButton;

    private TextView answerTextView;

    private CheatViewModel cheatViewModel;

    public static Intent newIntent(Context packageContext, boolean answerIsTrue) {
        Intent intent = new Intent(packageContext, CheatActivity.class);

        intent.putExtra(EXTRA_ANSWER_IS_TRUE, answerIsTrue);

        return intent;
    }

    public static boolean wasAnswerShown(Intent result) {
        if (result == null) {
            return false;
        }

        return result.getBooleanExtra(EXTRA_ANSWER_SHOWN, false);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_cheat);

        cheatViewModel = new ViewModelProvider(this).get(CheatViewModel.class);


        if (savedInstanceState == null) {
            boolean answerIsTrue = getIntent().getBooleanExtra(EXTRA_ANSWER_IS_TRUE, false);

            cheatViewModel.setAnswerIsTrue(answerIsTrue);
        }

        answerTextView = findViewById(R.id.answer_text_view);

        showAnswerButton = findViewById(R.id.show_answer_button);

        backButton = findViewById(R.id.back_button);

        backButton.setOnClickListener(v -> finish());


        if (cheatViewModel.isAnswerShown()) {
            showAnswer();

            setAnswerShownResult(true);
        }

        showAnswerButton.setOnClickListener(v -> {
            cheatViewModel.setAnswerShown(true);

            showAnswer();
            setAnswerShownResult(true);
        });
    }

    private void showAnswer() {
        int answerTextResId = cheatViewModel.isAnswerTrue() ? R.string.true_button
                : R.string.false_button;
        answerTextView.setText(answerTextResId);

        showAnswerButton.setEnabled(false);
    }

    private void setAnswerShownResult(boolean isAnswerShown) {
        Intent data = new Intent();

        data.putExtra(EXTRA_ANSWER_SHOWN, isAnswerShown);
        setResult(RESULT_OK, data);
    }
}
