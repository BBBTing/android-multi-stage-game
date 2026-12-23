package com.example.assianment;

public class QuestionHelper {
    public int getRandomNumber(int min, int max) {
        return (int) ((Math.random() * (max - min + 1)) + min);
    }
}
