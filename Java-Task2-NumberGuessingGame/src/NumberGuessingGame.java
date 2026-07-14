import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        ArrayList<String> scoreBoard = new ArrayList<>();

        boolean playAgain = true;
        int round = 1;

        System.out.println("=================================");
        System.out.println("     NUMBER GUESSING GAME");
        System.out.println("=================================");

        while (playAgain) {

            int randomNumber = random.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 7;
            boolean guessed = false;

            System.out.println("\nRound " + round);
            System.out.println("--------------------------");
            System.out.println("Guess the number between 1 and 100");
            System.out.println("Maximum Attempts: " + maxAttempts);

            while (attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");
                int guess = sc.nextInt();

                attempts++;

                if (guess == randomNumber) {

                    System.out.println("\nCorrect!");
                    System.out.println("You guessed it in " + attempts + " attempts.");

                    scoreBoard.add("Round " + round + " : Guessed in " + attempts + " attempts");

                    guessed = true;
                    break;

                } else if (guess > randomNumber) {

                    System.out.println("Too High!");

                } else {

                    System.out.println("Too Low!");
                }

                System.out.println("Attempts Left : " + (maxAttempts - attempts));
            }

            if (!guessed) {

                System.out.println("\nYou Lost!");
                System.out.println("Correct Number was : " + randomNumber);

                scoreBoard.add("Round " + round + " : Lost");
            }

            System.out.print("\nDo you want to Play Again? (Y/N): ");
            char choice = sc.next().toUpperCase().charAt(0);

            if (choice != 'Y') {
                playAgain = false;
            }

            round++;
        }

        System.out.println("\n==============================");
        System.out.println("        SCORE SUMMARY");
        System.out.println("==============================");

        for (String score : scoreBoard) {
            System.out.println(score);
        }

        System.out.println("\nThank You for Playing!");
        sc.close();
    }
}

