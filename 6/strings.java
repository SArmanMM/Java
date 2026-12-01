import java.util.Scanner;


class strings {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            String[] stuff = {"apple", "orange"};
            System.out.println(stuff[0]);
            String[] items = new String[5];
            for (int i = 0; i < items.length; i++) {
                System.out.printf("\nEnter items: ");
                items[i] = input.nextLine();
            }
            boolean found = false;
            for (String i : items) {
                System.out.print(i + " ");
            }
            System.out.printf("\nEnter target: ");
            String target = input.nextLine();
            for (int i = 0; i < items.length; i++) {
                if (items[i].equals(target)) {
                    System.out.printf("\nTarget = %s", i);
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("The target isn't in the list!");
            }
        }
    }
}