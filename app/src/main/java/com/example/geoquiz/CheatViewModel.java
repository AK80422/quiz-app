package com.example.geoquiz;

import androidx.lifecycle.ViewModel;

public class CheatViewModel extends ViewModel {

    private boolean answerShown = false;

    private boolean answerIsTrue;

    public boolean isAnswerTrue() {
        return answerIsTrue;
    }

    public void setAnswerIsTrue(boolean answerIsTrue) {

        this.answerIsTrue = answerIsTrue;
    }

    public boolean isAnswerShown() {

        return answerShown;
    }

    public void setAnswerShown(boolean answerShown) {

        this.answerShown = answerShown;
    }
}
