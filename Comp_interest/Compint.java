import java.util.Scanner;


class Compint {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)){
            System.out.println("Welcome to the bank. You can invest your money here!");
            System.out.print("Enter the interest: ");
            double r = input.nextDouble();
            System.out.print("Enter the amount that you want to deposit: ");
            double principal = input.nextDouble();
            System.out.print("How many times does it get compounded?\n1. Annually (1)\n2. Monthly (12)\n3. Daily (365)\n> ");
            int opt = input.nextInt();
            int n;
            String tt;
            switch (opt) {
                case 1:
                    n = 1;
                    tt = "Annually";
                    break;
                case 2:
                    n = 12;
                    tt = "Monthly";
                    break;
                case 3:
                    n = 365;
                    tt = "Daily";
                    break;
                default:
                    System.out.println("Invalid Input!");
                    return;
            }
            System.out.print("Enter how long you'll keep it here (in years): ");
            double time = input.nextDouble();
            double a = principal * Math.pow((1 + (r/n)), (n * time));
            System.out.printf("You are depositing $%.2f with an interest rate of %.2f %s for %.1f years. Your investments will be equivalent to $%.2f", principal, r, tt, time, a);
        }
    }
}