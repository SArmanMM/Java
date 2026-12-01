import java.util.Scanner;

class bnkap {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int g = 1;
            System.out.print("\n\n|----- Banking App -----|\n\n");
            double balance = 0;
            while (g == 1) {
                menu();
                System.out.print("\n\nOption: ");
                int opt = input.nextInt();
                switch (opt) {
                    case 1 -> ShBlnc(balance);
                    case 2 -> {
                        System.out.printf("\nWithdraw amount: $");
                        double wAmount = input.nextDouble();
                        balance = wd(balance, wAmount);
                        ShBlnc(balance);
                    }
                    case 3 -> {
                        System.out.printf("\nDeposit amount: $");
                        double dAmount = input.nextDouble();
                        balance = depo(balance, dAmount);
                        ShBlnc(balance);
                    }
                    case 4 -> g = 4;
                    default -> System.out.printf("\nInvalid Input!\n");
                }
            }
        }
    }
    static void menu() {
        System.out.print("\n1. Show balance");
        System.out.print("\n2. Withdraw");
        System.out.print("\n3. Deposit");
        System.out.print("\n4. EXIT");
    }
    static void ShBlnc(double a) {
        System.out.printf("\nBalance: $%.2f.%n", a);
    }
    static double wd(double a, double b) {
        double sum = a - b;
        if (a < b) {
            System.out.print("\nThis amount is more than what you have!\n");
            sum = a;
        }
        return sum;
    }
    static double depo(double a, double b) {
        double sum = a + b;
        return sum;
    }
}