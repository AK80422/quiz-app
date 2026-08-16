package com.example.geoquiz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {

    private View quizContainer;
    private View resultContainer;

    private TextView questionNumberTextView;
    private TextView questionTextView;
    private TextView cheatWarningTextView;
    private Button trueButton;
    private Button falseButton;
    private Button cheatButton;
    private Button nextButton;
    private Button prevButton;

    private TextView scoreTextView;
    private TextView resultCheatWarningTextView;
    private Button closeQuizButton;

    private QuizViewModel quizViewModel;


    private final ActivityResultLauncher<Intent> cheatLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                boolean cheated = result.getResultCode() == RESULT_OK
                        &&
                        CheatActivity.wasAnswerShown(result.getData());
                if (cheated) {
                    quizViewModel.setCurrentQuestionCheater(true);

                    updateQuestion();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        quizViewModel = new ViewModelProvider(this).get(QuizViewModel.class);

        quizContainer = findViewById(R.id.quiz_container);

        resultContainer = findViewById(R.id.result_container);

        questionNumberTextView = findViewById(R.id.question_number_text_view);
        questionTextView = findViewById(R.id.question_text_view);
        cheatWarningTextView = findViewById(R.id.cheat_warning_text_view);
        trueButton = findViewById(R.id.true_button);
        falseButton = findViewById(R.id.false_button);
        cheatButton = findViewById(R.id.cheat_button);

        prevButton = findViewById(R.id.prev_button);
        nextButton = findViewById(R.id.next_button);

        scoreTextView = findViewById(R.id.score_text_view);
        resultCheatWarningTextView = findViewById(R.id.result_cheat_warning_text_view);

        closeQuizButton = findViewById(R.id.close_quiz_button);

        trueButton.setOnClickListener(v -> onAnswer(true));

        falseButton.setOnClickListener(v -> onAnswer(false));

        cheatButton.setOnClickListener(v -> {
            boolean answerIsTrue = quizViewModel.getCurrentQuestion().isAnswerTrue();

            Intent intent = CheatActivity.newIntent(MainActivity.this, answerIsTrue);
            cheatLauncher.launch(intent);
        });

        prevButton.setOnClickListener(v -> {
            quizViewModel.moveToPrevious();

            updateQuestion();
        });

        nextButton.setOnClickListener(v -> {
            if (quizViewModel.isLastQuestion()) {
                submitQuiz();
            } else {
                quizViewModel.moveToNext();
                updateQuestion();
            }
        });

          closeQuizButton.setOnClickListener(v -> finishAffinity());

        if (quizViewModel.isQuizSubmitted()) {
            showResult();
        } else {
            updateQuestion();
        }
    }

    private void onAnswer(boolean userAnswer) {
        quizViewModel.recordAnswer(userAnswer);
        updateQuestion();
    }

    private void updateQuestion() {
        Question question = quizViewModel.getCurrentQuestion();

        int currentNumber = quizViewModel.getCurrentIndex() + 1;

        int totalQuestions = quizViewModel.getQuestionCount();

        questionNumberTextView.setText(
                getString(R.string.question_number_format, currentNumber, totalQuestions));
        questionTextView.setText(question.getTextResId());

        boolean answered = question.isAnswered();
        trueButton.setEnabled(!answered);
        falseButton.setEnabled(!answered);

        prevButton.setEnabled(!quizViewModel.isFirstQuestion());

        boolean isLast = quizViewModel.isLastQuestion();
        nextButton.setText(isLast ? R.string.submit_button : R.string.next_button);
        nextButton.setCompoundDrawablesRelativeWithIntrinsicBounds(
                0, 0, isLast ? R.drawable.ic_check : R.drawable.ic_arrow_forward, 0);

        cheatWarningTextView.setVisibility(
                quizViewModel.isCurrentQuestionCheater() ? View.VISIBLE : View.GONE);
    }

    private void submitQuiz() {
        quizViewModel.setQuizSubmitted(true);

        showResult();
    }

    private void showResult() {
        quizContainer.setVisibility(View.GONE);

        resultContainer.setVisibility(View.VISIBLE);

        scoreTextView.setText(getString(
                R.string.score_format, quizViewModel.getScore(), quizViewModel.getTotalMarks()));

        resultCheatWarningTextView.setVisibility(
                quizViewModel.isAnyQuestionCheated() ? View.VISIBLE : View.GONE);
    }
}
