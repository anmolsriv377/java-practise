import java.sql.SQLOutput;
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random rm = new Random();
        int difficulty;
        int min = 1;
        int max;
        int randomNo;
        int guess;
        int attempts = 0;
        boolean playAgain = true;

        System.out.println("Welcome to number guessing game!!!");

        while(true) {
            System.out.print("Choose difficulty(1 -> Easy, 2 -> Medium, 3 -> Hard): ");
            difficulty = sc.nextInt();
            if (difficulty >= 1 && difficulty <= 3){
                break;
            }
            System.out.println("Enter a valid difficulty!!!");
        }

        max = difficultyCheck(difficulty);
        randomNo = rm.nextInt(min, max+1);

        while(playAgain){
            do {
                System.out.println("Guess the number: ");
                guess = sc.nextInt();
                attempts++;
                if(guess > randomNo)
                    System.out.println("TOO HIGH!!!");
                else if(guess < randomNo)
                    System.out.println("TOO LOW!!!");
                else
                    System.out.printf("Correct! You guessed the correct no. i.e., %d and the no. of attempts you took is %d \n", randomNo, attempts);

            } while (randomNo != guess);
            System.out.print("Do you want to play again?(true/false): ");
            playAgain = sc.nextBoolean();
        }


        sc.close();


    }

    public static int difficultyCheck(int difficulty) {
        if (difficulty == 1)
            return 10;
        else if (difficulty == 2)
            return 100;
        else
            return 500;
    }
}
