import java.util.Arrays;
import java.util.Scanner;

public class QuizGameTwoDArray {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String[] questions = {"What is the main function of a router?",
                              "Which part of the computer is considered the brain?",
                              "What year was Facebook launched?",
                              "Who is known as the father of computers?",
                              "What was the first programming language?"};

        String[][] options = {{"1. Storing files", "2. Encrypting data", "3. Directing internet traffic", "4. Managing passwords"},
                             {"1. CPU", "2. Hard Drive", "3. RAM", "4. GPU"},
                             {"1. 2000", "2. 2004", "3. 2006", "4. 2008"},
                             {"1. Steve Jobs", "2. Bill Gates", "3. Alan Turing", "4. Charles Babbage"},
                             {"1. COBOL", "2. C", "3. Fortran", "4. Assembly"}};

        int[] answers = {3, 1, 2, 4, 3};

        int score = 0;
        int guess;

        System.out.println("******************************");
        System.out.println("Welcome to 2-D array quiz game");
        System.out.println("******************************");

        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);
            for (int j = 0; j < options[i].length; j++) {
                System.out.println(options[i][j]);
            }
            System.out.print("Enter the correct option(1/2/3/4): ");
            guess = scanner.nextInt();
            if(guess == answers[i]){
                score++;
                System.out.println("************************");
                System.out.println("Good! Correct answer: " + answers[i]);
                System.out.println("************************");
            }
            else {
                System.out.println("**********************************************");
                System.out.println("Sorry! Wrong answer. The correct answer is: " + answers[i]);
                System.out.println("**********************************************");
            }
        }

        System.out.print("Your final score is: " + score);

        scanner.close();
    }
}
