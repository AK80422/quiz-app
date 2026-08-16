package com.example.geoquiz;

import androidx.lifecycle.ViewModel;

public class QuizViewModel extends ViewModel {

    private final Question[] questionBank = new Question[]{
            new Question(R.string.question_australia, true),

            new Question(R.string.question_oceans, true),

            new Question(R.string.question_mideast, false),

            new Question(R.string.question_africa, true),

            new Question(R.string.question_americas, false),
    };

    private int currentIndex = 0;

    private final boolean[] cheatedQuestions = new boolean[questionBank.length];

    private boolean quizSubmitted = false;

    private static final int TOTAL_MARKS = 100;
    private final int pointsPerQuestion =
            TOTAL_MARKS / questionBank.length;

    public Question getCurrentQuestion() {

        return questionBank[currentIndex];
    }

    public int getCurrentIndex() {

        return currentIndex;
    }

    public int getQuestionCount() {

        return questionBank.length;
    }

    public boolean isFirstQuestion() {

        return currentIndex == 0;
    }

    public boolean isLastQuestion() {

        return currentIndex == questionBank.length - 1;
    }

    public void moveToNext() {
        if (!isLastQuestion()) {

            currentIndex++;
        }
    }

    public void moveToPrevious() {
        if (!isFirstQuestion()) {

            currentIndex--;
        }
    }


    public void recordAnswer(boolean userAnswer) {
        Question question = getCurrentQuestion();
        question.setAnswered(true);
        question.setSelectedAnswer(userAnswer);
    }

    public boolean isCurrentQuestionCheater() {
        return cheatedQuestions[currentIndex];
    }

    public void setCurrentQuestionCheater(boolean cheated) {

        cheatedQuestions[currentIndex] = cheated;
    }

    public boolean isAnyQuestionCheated() {
        for (boolean cheated : cheatedQuestions) {

            if (cheated) {
                return true;
            }
        }
        return false;
    }

    public boolean isQuizSubmitted() {

        return quizSubmitted;
    }

    public void setQuizSubmitted(boolean quizSubmitted) {

        this.quizSubmitted = quizSubmitted;
    }

    public int getScore() {
        int score = 0;

        for (Question question : questionBank) {

            if (question.isCorrect()) {

                score += pointsPerQuestion;
            }
        }
        return score;
    }

    public int getTotalMarks() {
        return TOTAL_MARKS;
    }
}
