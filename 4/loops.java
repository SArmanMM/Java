import java.util.Scanner;

class loops {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter number of rows: ");
            int rows = input.nextInt();
            System.out.print("Enter number of columns: ");
            int columns = input.nextInt();
            System.out.print("Enter the symbol you want to type: ");
            String symbol = input.next();
            for (int i = 1; i <= rows ; i++) {
                for (int j = 1 ; j <= columns ; j++) {
                    System.out.print(symbol);
                }
                System.out.println();
            }
        }
    }
}