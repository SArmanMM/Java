import java.util.Random;
import java.util.Scanner;

class num {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            Random rndm = new Random();
            System.out.println("Welcome to the number guessing game!");
            System.out.print("Enter first range: ");
            int rng1 = input.nextInt();
            System.out.print("Enter second range: ");
            int rng2 = input.nextInt();
            System.out.print("Number of guesses: ");
            int guess_limit = input.nextInt();
            int secNum = rndm.nextInt(rng1, rng2);
            int g = 1;
            System.out.printf("Guess limit: %d\n", guess_limit);
            System.out.print("Enter guess: ");
            int guess = input.nextInt();
            while (g == 1) {
                if (guess == secNum) {
                    System.out.println("YOU GUESSED CORRECTLY!!!");
                    g = 2;
                }
                else if (guess != secNum) {
                    System.out.println("Wrong!");
                    guess_limit -= 1;
                    if (guess > secNum) {
                        System.out.println("Maybe guess lower...");
                    }
                    else if (guess < secNum) {
                        System.out.println("Maybe guess higher...");
                    }
                    if (guess_limit <= 0) {
                        System.out.printf("You lost!\nThe number was: %d\n", secNum);
                        g = 2;
                    }
                if (guess_limit > 0) {
                    System.out.print("Enter guess: ");
                    guess = input.nextInt();
                }
                }
            }
        }
    }
}