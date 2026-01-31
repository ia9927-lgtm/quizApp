package com.example.demo;

import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) {
        try {
            QuizQuestions quizQuestions = new QuizQuestions();
            quizQuestions.load("questionsBase.txt");
            quizQuestions.select(10);

            Quiz quiz = new Quiz(quizQuestions);
            quiz.startQuiz();
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
        }
    }
}