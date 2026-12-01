import java.util.Scanner;

class func {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter name: ");
            String name = input.nextLine();
            System.out.print("Enter age: ");
            int age = input.nextInt();
            na(name, age);
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.print("\n\n\nEnter number that you want to square: ");
            double num = input.nextDouble();
            System.out.printf("\n%.2f Sqaured is %.2f", num, square(num));
        }
    }
    static void na(String b, int c) {
        System.out.printf("Hello %s you are %d years old!", b, c);
    }
    static double square(double a) {
        double sq = Math.pow(a, 2);
        return sq;
    }
}