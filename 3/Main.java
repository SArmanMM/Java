
import java.util.Scanner;


class Main{
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)){
            System.out.print("Enter a text: ");
            String txt = input.nextLine();
            int len = txt.length();
            char ltr = txt.charAt(0);
            int index = txt.indexOf("A");
            int lastIndex = txt.lastIndexOf("a");
            //txt = txt.toUpperCase();
            // txt = txt.toLowerCase();
            txt = txt.trim();
            //txt = txt.replace("o", "a")
            System.out.printf("The message: %s\nLength of message: %d\nThe first letter: %s\nThe index of 'A': %d\nThe last index of 'a': %d\n", txt, len, ltr, index, lastIndex);

            System.out.print("Enter your Email: ");
            String email = input.nextLine();
            if (email.contains("@")) {
                String name = email.substring(0, email.indexOf("@"));
                String domain = email.substring((email.indexOf("@") + 1));
                System.out.printf("Name: %s\nDomain: %s", name, domain);
            }
            else {
                System.out.println("Not a valid Email!");
            }
        }
    }
}