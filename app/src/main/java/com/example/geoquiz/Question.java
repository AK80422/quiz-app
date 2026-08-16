package com.example.geoquiz;

public class Question {

    private final int textResId;
    private boolean answered;
    private final boolean answerTrue;

    private Boolean selectedAnswer;

    public Question(int textResId, boolean answerTrue) {
        this.textResId = textResId;

        this.answered = false;

        this.answerTrue = answerTrue;

        this.selectedAnswer = null;
    }

    public int getTextResId() {

        return textResId;
    }

    public boolean isAnswerTrue() {

        return answerTrue;
    }

    public boolean isAnswered() {

        return answered;
    }

    public void setAnswered(boolean answered) {

        this.answered = answered;
    }

    public Boolean getSelectedAnswer() {

        return selectedAnswer;
    }

    public void setSelectedAnswer(Boolean selectedAnswer) {

        this.selectedAnswer = selectedAnswer;
    }

    public boolean isCorrect() {

        return selectedAnswer != null && selectedAnswer == answerTrue;
    }
}
