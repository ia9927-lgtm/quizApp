package com.example.demo;

public class TFQQuestion implements Question {
    private String question;
    private String[] answers = {"True", "False"};
    private String correctAnswer;

    public TFQQuestion(String question, String correctAnswer) {
        this.question = question;
        this.correctAnswer = correctAnswer;
    }

    @Override
    public String getQuestion() {
        return question;
    }

    @Override
    public String[] getAllAnswers() {
        return answers;
    }

    @Override
    public String getCorrectAnswer() {
        return correctAnswer;
    }

    @Override
    public String toString() {
        return "Question: " + question + "\nAnswers: " + String.join(", ", answers);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        TFQQuestion that = (TFQQuestion) obj;
        return question.equals(that.question) &&
                correctAnswer.equals(that.correctAnswer);
    }
}