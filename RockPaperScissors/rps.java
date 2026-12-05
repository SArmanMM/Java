import java.util.Random;
import java.util.Scanner;

class rps {
    public static void main(String[] args) throws InterruptedException {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("\n1 --> Rock\n2 --> Paper\n3 --> Scissors\n");
            t(2000);
            int b = 1;
            while (b == 1) { 
                System.out.print("\nRock");
                t(530);
                System.out.print("\nPaper");
                t(530);
                System.out.print("\nScissors");
                t(530);
                System.out.print("\nSHOOT!");
                System.out.print("\n> ");
                int playerChoice = input.nextInt() - 1;
                while (playerChoice < 0 || playerChoice > 2) {
                    System.out.println("\nInvalid Input");
                    playerChoice = input.nextInt() - 1;
                }
                game(playerChoice);
                System.out.print("\nDo you want to play again? (Y/N)\n> ");
                String yn = input.next().toUpperCase();
                while (true) {
                    if (yn.equals("Y")) {
                        System.out.print("\nLet's play again!");
                        break;
                    }
                    else if (yn.equals("N")) {
                        System.out.print("\nOk Bye Bye! :3");
                        b = 2;
                        break;
                    }
                    else {
                        System.out.print("\nInvalid Input!\n> ");
                        yn = input.next().toUpperCase();
                    }
                }
            }
        }
    }
    static String game(int a) {
        Random random = new Random();
        String[] options = {"Rock", "Paper", "Scissors"};
        int rndm = random.nextInt(3);
        String compChoice = options[rndm];
        System.out.println("\nComputer: " + compChoice);
        if (a == rndm) {
            System.out.print("\nTie!");
        }
        else if ((a == 1 && rndm == 0) || (a == 2 && rndm == 1) || (a == 0 && rndm == 2)) {
            System.out.print("\nYou win... >=(");
        }
        else {
            System.out.print("\nYou LOSE! XD");
        }
        return compChoice;
    }
    static void t(int a) throws InterruptedException {
        Thread.sleep(a);
    }
}