package com.example.demo;

import java.util.List;
import java.util.Scanner;

/**
 * The Quiz class manages the quiz flow, presenting questions to the user,
 * evaluating their answers, and calculating their final score.
 */
public class Quiz {
    private QuizQuestions quizQuestions; // Holds the list of questions for the quiz
    private int score = 0; // Keeps track of the user's score

    public Quiz(QuizQuestions quizQuestions) {
        this.quizQuestions = quizQuestions;
    }

    /**
     * Starts the quiz, displays questions, collects user answers, and calculates the final score.
     */
    public void startQuiz() {
        Scanner scanner = new Scanner(System.in);
        List<Question> questions = quizQuestions.getSelectedQuestions();

        System.out.println("Starting the quiz...");

        // Loop through each question and handle user input
        for (int i = 0; i < questions.size(); i++) {
            Question question = questions.get(i);
            System.out.println("\nQuestion " + (i + 1) + ": " + question.getQuestion());
            String[] answers = question.getAllAnswers();

            // Display all answer options
            for (int j = 0; j < answers.length; j++) {
                System.out.println((j + 1) + ". " + answers[j]);
            }

            // Get the user's answer and validate it
            System.out.print("Your answer (enter the number corresponding to your choice): ");
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
            int userChoice = scanner.nextInt();
            scanner.nextLine();

            // Check if the user's answer is correct
            if (userChoice >= 1 && userChoice <= answers.length) {
                String userAnswer = answers[userChoice - 1];
                if (userAnswer.equalsIgnoreCase(question.getCorrectAnswer())) {
                    System.out.println("Correct!");
                    score++; // Increment score for correct answers
                } else {
                    System.out.println("Incorrect! The correct answer is: " + question.getCorrectAnswer());
                }
            } else {
                System.out.println("Invalid choice. Skipping this question.");
            }
        }

        // Display the final score after all questions are answered
        System.out.println("\nQuiz ended! Your score is: " + score + "/" + questions.size());
    }
}