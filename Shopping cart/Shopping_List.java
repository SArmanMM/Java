import java.util.Scanner;


class Shopping_List{
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            String item;
            int amount;
            double price;
            double total;
            double gst = 0.05;
            System.out.print("Enter the item: ");
            item = input.nextLine();
            System.out.print("Enter the amount of the item that you want: ");
            amount = input.nextInt();
            System.out.print("Enter the price: ");
            price = input.nextDouble();
            total = (price * amount) + (price * gst);
            System.out.printf("You've bought %d %s(s) for the price of %.2f.%n", amount, item, total); /* IMPORTANT: This line has "printf" instead of "print" or "println". 
            %d -------> Integer
            %s -------> String
            %.2f -----> Rounds the double to two decimal points
            %.2f.%n --> It adds a new line. Since "printf" doesn't automatically add one unlike "println".
            */
        }
        
    }
}