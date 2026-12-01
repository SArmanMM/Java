import java.util.Scanner; // Imports the "input" command.

public class main { // Always needed!
    public static void main(String[] args) { // Always needed!
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("We are going to calculate the area of a triangle!"); // Prints
            Double height;
            Double base;
            Double area;
            System.out.print("Enter the height: ");
            height = input.nextDouble(); // Input heigth
            System.out.print("Now enter the base: ");
            base = input.nextDouble();
            area = (height * base)/2;
            System.out.print("The area of the triangle is: " + area + "cm !");
            input.close(); // Closes the input model which is better to always close!
        } // Creates the input model
    }
}