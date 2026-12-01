
import java.util.Scanner;


class WC {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter your weight: ");
            double weight = input.nextDouble();
            System.out.print("Is it in pounds or kilos?\n1. Pounds (lbs)\n2. Kilograms (kgs)\n> ");
            int ogUnit = input.nextInt();
            System.out.print("What unit do you want to convert it into?\n1. Pounds (lbs)\n2. Kilograms (kgs)\n> ");
            int nUnit = input.nextInt();
            double neWeight = 0;
            if (ogUnit == 1) {
                if (nUnit == 1) {
                    neWeight = weight * 1;
                }
                else {
                    neWeight = weight / 2.205;
                }
            }
            else if (ogUnit == 2) {
                if (nUnit == 1) {
                    neWeight = weight * 2.205;
                }
                else {
                    neWeight = weight * 1;
                }
            }
            System.out.printf("Here is your converted weight: %.2f.%n", neWeight);
        }
    }
}