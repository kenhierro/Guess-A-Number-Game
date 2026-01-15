import java.util.Random;
import java.util.Scanner;

public class GuessNumberGame {

    private int secretNumber;
    private Scanner scanner;
    private Random random;

    public GuessNumberGame() {
        scanner = new Scanner(System.in);
        random = new Random();
        generateNumber();
    }

    private void generateNumber() {
        secretNumber = random.nextInt(10) + 1;
    }

    public void play() {

        System.out.println("================================");
        System.out.println("     GUESS A NUMBER GAME");
        System.out.println("================================");

        while (true) {
            System.out.print("\nGuess a number (1-10): ");
            int guess = scanner.nextInt();

            if (guess == secretNumber) {

                System.out.println("--------------------------------");
                System.out.println("       CONGRATS YOU WIN!");
                System.out.println("--------------------------------");

                System.out.println(" Restarting the game...");
                System.out.println("--------------------------------");

                generateNumber();

            } else {

                System.out.println("--------------------------------");
                System.out.println("   WRONG NUMBER, TRY AGAIN!");
                System.out.println("--------------------------------");
            }
        }
    }
}

