import java.util.Random;
import java.util.Scanner;

public class GuessingGame {

    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);


        Random random = new Random();
        boolean playAgain = true;


        System.out.println("🎯 Welcome to the Guessing Game!");
        while (playAgain) {
            System.out.println("\nSelect Difficulty Level:");
            System.out.println("1.Easy (1-50)");
            System.out.println("2.Medium(1-100)");
            System.out.println("3.Hard(1-100)");
            System.out.println("Enter choice(1-3):");
            int level = scanner.nextInt();
            int maxNumber;
            switch (level) {
                case 1 -> maxNumber = 50;
                case 2 -> maxNumber = 100;
                case 3 -> maxNumber = 200;
                default -> {
                    System.out.println("Invalid choice ! Defaulting to Medium (1-100).");
                    maxNumber = 100;
                }
            }
            int secretNumber = random.nextInt(maxNumber) + 1;
            int guess = 0;
            int attempts = 0;

            System.out.println("\nI have selected a number between 1 and " + maxNumber + ".");
            System.out.println("Try to guess it!");


            while (guess != secretNumber) {
                System.out.print("Enter your guess: ");
                guess = scanner.nextInt();
                attempts++;

                if (guess < secretNumber) {
                    System.out.println("Too low! Try again.");
                } else if (guess > secretNumber) {
                    System.out.println("Too high! Try again.");
                } else {
                    System.out.println("🎉 Congratulations! You guessed the number.");
                    System.out.println("Number of attempts: " + attempts);
                }
            }
            System.out.print("Do you want to play again? (Y/N): ");
            String response = scanner.next();
            playAgain = response.equalsIgnoreCase("y");
        }
        System.out.println("Thank you for playing! GoodBye.");
        scanner.close();
    }
}

