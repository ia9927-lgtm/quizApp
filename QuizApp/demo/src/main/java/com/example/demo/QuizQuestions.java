package com.example.demo;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class QuizQuestions {
    private List<Question> allQuestions = new ArrayList<>();
    private List<Question> selectedQuestions = new ArrayList<>();

    public void load(String filename) throws FileNotFoundException {
        File file = new File(filename);
        Scanner scanner = new Scanner(file);

        System.out.println("Reading questions from file: " + filename);

        while (scanner.hasNextLine()) {
            // Read the question
            String questionText = scanner.nextLine().trim();
            if (questionText.isEmpty()) {
                System.out.println("Warning: Empty question line detected. Skipping...");
                continue; // Skip empty lines
            }
            System.out.println("Question: " + questionText);

            // Read the answers
            if (!scanner.hasNextLine()) {
                System.out.println("Error: Incomplete question. Missing answers.");
                break;
            }
            String[] answers = scanner.nextLine().trim().split(",");
            System.out.println("Answers: " + String.join(", ", answers));

            // Read the correct answer
            if (!scanner.hasNextLine()) {
                System.out.println("Error: Incomplete question. Missing correct answer.");
                break;
            }
            String correctAnswer = scanner.nextLine().trim();
            System.out.println("Correct Answer: " + correctAnswer);

            // Add the question to the list
            if (answers.length == 2) {
                allQuestions.add(new TFQQuestion(questionText, correctAnswer));
            } else {
                allQuestions.add(new MCQQuestion(questionText, answers, correctAnswer));
            }
        }
        scanner.close();

        System.out.println("Total questions loaded: " + allQuestions.size());
    }

    public void select(int numberOfQuestions) {
        Collections.shuffle(allQuestions);
        selectedQuestions = allQuestions.subList(0, Math.min(numberOfQuestions, allQuestions.size()));
        System.out.println("Selected " + selectedQuestions.size() + " questions for the quiz.");
    }

    public List<Question> getSelectedQuestions() {
        return selectedQuestions;
    }
}