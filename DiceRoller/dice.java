import java.util.Random;
import java.util.Scanner;

class dice {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.printf("\nNumber of rolls: ");
            int times = input.nextInt();
            int z = 0;
            int sum = 0;
            for (int i = 0; i < times; i++) {
                z++;
                int roll = rndm();
                System.out.printf("\nRoll %d: %d", z, roll);
                sum += roll;
                art(roll);
            }
            System.out.printf("\nSum: %d", sum);
        }
    }
    static int rndm() {
        Random random = new Random();
        int num = random.nextInt(1, 7);
        return num;
    }
    static void art(int a) {
        String dice;
        switch (a) {
            case 1 -> dice = """
            |---------------|
            |               |
            |               |
            |       ●       |
            |               |
            |               |
            |---------------|
            """;
            case 2 -> dice = """
            |---------------|
            | ●             |
            |               |
            |               |
            |               |
            |             ● |
            |---------------|
            """;
            case 3 -> dice = """
            |---------------|
            | ●             |
            |               |
            |       ●       |
            |               |
            |             ● |
            |---------------|
            """;
            case 4 -> dice = """
            |---------------|
            | ●           ● |
            |               |
            |               |
            |               |
            | ●           ● |
            |---------------|
            """;
            case 5 -> dice = """
            |---------------|
            | ●           ● |
            |               |
            |       ●       |
            |               |
            | ●           ● |
            |---------------|
            """;
            case 6 -> dice = """
            |---------------|
            | ●           ● |
            |               |
            | ●           ● |
            |               |
            | ●           ● |
            |---------------|
            """;
            default -> dice = "";
        }
        System.out.printf("\n%s", dice);
    }
}