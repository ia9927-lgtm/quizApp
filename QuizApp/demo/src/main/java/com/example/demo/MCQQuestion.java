package com.example.demo;
import java.util.Arrays;

public class MCQQuestion implements Question {
    private String question;
    private String[] answers;
    private String correctAnswer;

    public MCQQuestion(String question, String[] answers, String correctAnswer) {
        this.question = question;
        this.answers = answers;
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
        return "Question: " + question + "\nOptions: " + Arrays.toString(answers);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        MCQQuestion that = (MCQQuestion) obj;
        return question.equals(that.question) && correctAnswer.equals(that.correctAnswer);
    }
}
