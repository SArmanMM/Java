import java.util.Scanner;

class calc {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter first number: ");
            double num1 = input.nextDouble();
            System.out.print("Enter second number: ");
            double num2 = input.nextDouble();
            System.out.print("How would like to sum them up?\n  [ + , - , * , / ] \n> ");
            String operator = input.next();
            double result = 0;
            switch (operator) {
                case "+" -> result = num1 + num2;
                case "-" -> result = num1 - num2;
                case "*" -> result = num1 * num2;
                case "/" -> result = num1 / num2;
                default  -> System.out.println("Invalid Input!");
            }
            System.out.printf("The result is: %.2f.%n", result);
        }
    }
}