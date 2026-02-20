import java.util.Scanner;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Guess the number between 1 and 100");
        int numberToGuess = (int) (Math.random() * 100) + 1;
        int numberOfTries = 0;
        int guess;
        boolean win = false;

        Random rand = new Random();
        while (!win) {
            System.out.println("Enter your guess: ");
            guess = input.nextInt();
            numberOfTries++;

            if (guess == numberToGuess) {
                win = true;
                System.out.println("Congratulations! You guessed the number in " + numberOfTries + " tries.");
            } else if (guess < numberToGuess) {
                System.out.println("Too low! Try again.");
            } else {
                System.out.println("Too high! Try again.");
            }


        }
    }
}