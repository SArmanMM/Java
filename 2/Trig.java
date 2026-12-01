import java.util.Random;
import java.util.Scanner;


class Trig{
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)){
            Random rndm = new Random();

            System.out.print("Enter the starting range: ");
            int r1 = input.nextInt();

            System.out.print("Enter the finishing range: ");
            int r2 = input.nextInt();

            double num1 = rndm.nextInt(r1, r2);
            System.out.printf("Your first random number is %.2f.%n", num1);

            System.out.print("Enter the starting range of the second random number: ");
            int r3 = input.nextInt();

            System.out.print("Enter the finishing range of the second random number: ");
            int r4 = input.nextInt();

            double num2 = rndm.nextInt(r3, r4);
            System.out.printf("Your second random number is %.2f.%n", num2);

            System.out.println("These two random numbers are now considered as the sides a and b of a right angle triangle.");
            double hyp = Math.sqrt(Math.pow(num1, 2) + Math.pow(num2, 2));
            System.out.printf("The hypotneus of side a = %.2fcm and side b = %.2fcm is c = %.2fcm%n", num1, num2, hyp);
        }
    }
}