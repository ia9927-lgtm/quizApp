package com.example.demo;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.animation.AnimationTimer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * The QuizApp class is a JavaFX-based quiz application that tests users on Java-related questions.
 * It includes a timer, score tracking, and a leaderboard to display top scores.
 */
public class QuizApp extends Application {
    // Quiz state variables
    private int timeLeft = 60; // Time limit for the quiz
    private int score = 0; // Tracks the user's score
    private int currentQuestionIndex = 0; // Tracks the current question index

    // UI components
    private Label timerLabel = new Label("Time: " + timeLeft); // Displays the remaining time
    private Label questionLabel = new Label(); // Displays the current question
    private Label scoreLabel = new Label("Score: " + score); // Displays the user's score
    private Label rulesLabel = new Label("Welcome to the Java Quiz! \nRules: Answer all questions within the time limit. Good luck!"); // Displays rules and instructions
    private Label progressLabel = new Label("Progress: 0%"); // Displays the quiz progress

    private Button startButton = new Button("Start Quiz"); // Starts the quiz
    private Button submitButton = new Button("Submit Answer"); // Submits the selected answer
    private Button leaderboardButton = new Button("View Leaderboard"); // Displays the leaderboard
    private Button restartButton = new Button("Restart Quiz"); // Restarts the quiz

    private TextField usernameField = new TextField(); // Input field for the username
    private VBox answerBox = new VBox(5); // Container for answer options
    private ListView<String> leaderboardList = new ListView<>(); // Displays the leaderboard
    private List<String> leaderboard = new ArrayList<>(); // Stores leaderboard entries

    // Custom fonts and colors
    private Font titleFont = Font.font("Arial", FontWeight.BOLD, 30); // Font for titles
    private Font questionFont = Font.font("Arial", FontWeight.NORMAL, 24); // Font for questions
    private Color themeColor = Color.DARKBLUE; // Primary theme color
    private Color accentColor = Color.ORANGE; // Accent color for highlights

    // Questions and answers (Java-related)
    private String[] questions = {
            "What is the correct syntax to declare a variable in Java?",
            "Which keyword is used to define a class in Java?",
            "What is the default value of an int variable in Java?",
            "Which of the following is NOT a primitive data type in Java?",
            "What is the output of 'System.out.println(5 + \"5\");'?",
            "Which method is the entry point of a Java program?",
            "What is the purpose of the 'static' keyword in Java?",
            "Which collection class allows duplicate elements?",
            "What does the 'final' keyword mean in Java?",
            "Which exception is thrown when dividing an integer by zero?"
    };

    private String[][] answers = {
            {"int x = 5;", "x = 5;", "var x = 5;", "Integer x = 5;"},
            {"class", "interface", "struct", "object"},
            {"0", "1", "null", "undefined"},
            {"int", "String", "boolean", "double"},
            {"10", "55", "\"55\"", "Error"},
            {"main()", "start()", "init()", "run()"},
            {"To define a constant", "To allow method overriding", "To create a class-level variable or method", "To prevent inheritance"},
            {"ArrayList", "HashSet", "TreeSet", "HashMap"},
            {"The variable cannot be changed", "The method cannot be overridden", "The class cannot be extended", "All of the above"},
            {"ArithmeticException", "NullPointerException", "ArrayIndexOutOfBoundsException", "IllegalArgumentException"}
    };

    private String[] correctAnswers = {
            "int x = 5;", "class", "0", "String", "55",
            "main()", "To create a class-level variable or method", "ArrayList", "All of the above", "ArithmeticException"
    };

    private AnimationTimer timer; // Timer object for countdown
    private String selectedAnswer = ""; // Tracks the user's selected answer

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Java Quiz");

        // Create a layout and add components
        VBox root = new VBox(10);
        root.setPadding(new Insets(15));
        root.setAlignment(Pos.CENTER);

        // Customize components
        rulesLabel.setFont(titleFont);
        rulesLabel.setTextFill(themeColor);
        rulesLabel.setAlignment(Pos.CENTER);
        questionLabel.setFont(questionFont);
        questionLabel.setTextFill(accentColor);
        questionLabel.setAlignment(Pos.CENTER);
        timerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        timerLabel.setTextFill(Color.RED);
        scoreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        scoreLabel.setTextFill(themeColor);
        progressLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        progressLabel.setTextFill(accentColor);

        // Configure the leaderboard ListView
        leaderboardList.setEditable(false);
        leaderboardList.setMaxWidth(500);
        leaderboardList.setMaxHeight(200);
        leaderboardList.setVisible(false);

        // Increase button size and style
        startButton.setPrefSize(200, 50);
        startButton.setStyle("-fx-background-color: darkblue; -fx-text-fill: white;");
        submitButton.setPrefSize(200, 50);
        submitButton.setStyle("-fx-background-color: orange; -fx-text-fill: white;");
        leaderboardButton.setPrefSize(200, 50);
        leaderboardButton.setStyle("-fx-background-color: darkblue; -fx-text-fill: white;");
        restartButton.setPrefSize(200, 50);
        restartButton.setStyle("-fx-background-color: orange; -fx-text-fill: white;");

        // Increase the size of the username text field
        usernameField.setPrefSize(300, 40);
        usernameField.setFont(Font.font("Arial", FontWeight.NORMAL, 20));

        // Add components to the layout
        root.getChildren().addAll(
                rulesLabel, new Label("Enter your username:"), usernameField,
                timerLabel, questionLabel, scoreLabel, progressLabel,
                answerBox, startButton, submitButton, leaderboardButton, restartButton,
                leaderboardList
        );

        // Set the scene and show the stage
        Scene scene = new Scene(root, 600, 700);
        primaryStage.setScene(scene);
        primaryStage.show();

        // Disable buttons initially
        submitButton.setDisable(true);
        leaderboardButton.setDisable(true);
        restartButton.setDisable(true);

        // Start the quiz when the "Start Quiz" button is clicked
        startButton.setOnAction(event -> {
            String username = usernameField.getText().trim();
            if (username.isEmpty()) {
                rulesLabel.setText("Please enter a username to start the quiz!");
                rulesLabel.setTextFill(Color.RED);
            } else {
                rulesLabel.setText("Quiz started! Good luck, " + username + "!");
                rulesLabel.setTextFill(themeColor);
                startButton.setDisable(true);
                usernameField.setDisable(true);
                submitButton.setDisable(false);
                loadQuestion();
                startTimer();
            }
        });

        // Submit the answer when the "Submit Answer" button is clicked
        submitButton.setOnAction(event -> {
            if (!selectedAnswer.isEmpty()) {
                checkAnswer(selectedAnswer);
                currentQuestionIndex++;

                if (currentQuestionIndex < questions.length) {
                    loadQuestion();
                } else {
                    endQuiz();
                }
            } else {
                rulesLabel.setText("Please select an answer before submitting!");
                rulesLabel.setTextFill(Color.RED);
            }
        });

        // Show the leaderboard when the "View Leaderboard" button is clicked
        leaderboardButton.setOnAction(event -> showLeaderboard());

        // Restart the quiz when the "Restart Quiz" button is clicked
        restartButton.setOnAction(event -> restartQuiz());
    }

    /**
     * Loads the current question and displays it along with the answer options.
     */
    private void loadQuestion() {
        answerBox.getChildren().clear();
        questionLabel.setText(questions[currentQuestionIndex]);
        selectedAnswer = ""; // Reset the selected answer

        for (String answer : answers[currentQuestionIndex]) {
            Button answerButton = new Button(answer);
            answerButton.setFont(questionFont);
            answerButton.setTextFill(themeColor);
            answerButton.setOnAction(event -> {
                selectedAnswer = answer; // Update the selected answer
            });
            answerBox.getChildren().add(answerButton);
        }

        double progress = (double) (currentQuestionIndex + 1) / questions.length * 100;
        progressLabel.setText("Progress: " + String.format("%.0f%%", progress));
    }

    /**
     * Checks if the user's answer is correct and updates the score.
     *
     * @param userAnswer The answer selected by the user.
     */
    private void checkAnswer(String userAnswer) {
        if (userAnswer.equals(correctAnswers[currentQuestionIndex])) {
            score++;
            scoreLabel.setText("Score: " + score);
        }
    }

    /**
     * Starts the countdown timer for the quiz.
     */
    private void startTimer() {
        if (timer != null) {
            timer.stop();
        }

        timer = new AnimationTimer() {
            private long lastUpdate = 0;

            @Override
            public void handle(long now) {
                if (now - lastUpdate >= 1_000_000_000) {
                    timeLeft--;
                    timerLabel.setText("Time: " + timeLeft);

                    if (timeLeft <= 0) {
                        stop();
                        endQuiz();
                    }

                    lastUpdate = now;
                }
            }
        };

        timer.start();
    }

    /**
     * Ends the quiz, stops the timer, and displays the leaderboard.
     */
    private void endQuiz() {
        if (timer != null) {
            timer.stop();
        }

        answerBox.getChildren().clear();
        questionLabel.setText("");
        timerLabel.setText("");
        scoreLabel.setText("");
        progressLabel.setText("");
        rulesLabel.setText("");

        showLeaderboard();
        leaderboardList.setVisible(true);

        submitButton.setDisable(true);
        leaderboardButton.setDisable(false);
        restartButton.setDisable(false);

        String username = usernameField.getText().trim();
        leaderboard.add(username + ": " + score);
        Collections.sort(leaderboard, Comparator.comparingInt(s -> -Integer.parseInt(s.split(": ")[1])));
    }

    /**
     * Displays the leaderboard with the top scores.
     */
    private void showLeaderboard() {
        leaderboardList.getItems().clear();
        leaderboardList.getItems().add("🏆 Leaderboard 🏆");
        for (int i = 0; i < Math.min(5, leaderboard.size()); i++) {
            leaderboardList.getItems().add((i + 1) + ". " + leaderboard.get(i));
        }

        leaderboardList.setVisible(true);
    }

    /**
     * Restarts the quiz by resetting all variables and UI components.
     */
    private void restartQuiz() {
        timeLeft = 60;
        score = 0;
        currentQuestionIndex = 0;

        timerLabel.setText("Time: " + timeLeft);
        scoreLabel.setText("Score: " + score);
        progressLabel.setText("Progress: 0%");
        questionLabel.setText("");
        answerBox.getChildren().clear();
        leaderboardList.setVisible(false);

        startButton.setDisable(false);
        submitButton.setDisable(true);
        restartButton.setDisable(true);
        usernameField.setDisable(false);
        usernameField.clear();

        if (timer != null) {
            timer.stop();
        }
    }
}