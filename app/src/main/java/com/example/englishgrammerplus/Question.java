package com.example.englishgrammerplus;

public class Question {
    String q;
    String[] options;
    int correctIndex;

    public Question(String q, String[] options, int correctIndex) {
        this.q = q;
        this.options = options;
        this.correctIndex = correctIndex;
    }
}
