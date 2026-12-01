import java.util.Random;
import java.util.Scanner;

class quiz {
    public static void main(String[] args) {
        System.out.printf("\n                      Quiz Time!\n                Time to take your quiz!");
        System.out.printf("\n    There will be 5 questions that you need to answer!");
        System.out.printf("\n    -------------------- Begin! ----------------------");
        String[] question = {"What is the tallest mountain?", "Who invented the light bulb?", "How many planets are there in our solar system?", "GOAT of basketball?", "Best selling video game?"};
        String[][] options ={{"1. Everest", "2. Damavand", "3. Rushmore", "4. Shirkooh"},
                            {"1. Albert Einstein", "2. Thomas Edison", "3. Nikola Tesla", "4. Bachoka Rasoulyan"},
                            {"1. 7", "2. 8", "3. 9", "4. 8.5"},
                            {"1. Lebron James", "2. Michael Jordan", "3. Stephen Curry", "4. Victor Wembanyama"},
                            {"1. Minecraft", "2. Fortnite", "3. Call Of Duty", "4. Angry Birds"}};
        questions(question, options);
    }
    static void questions(String[] a, String[][] b) {
        try (Scanner input = new Scanner(System.in)) {
            Random random = new Random();
            boolean[] used = new boolean[a.length];
            System.out.println();
            int score = 0;
            for (int i = 0; i < a.length; i++) {
                int index;
                do { 
                    index = random.nextInt(a.length);
                } while (used[index]);
                used[index] = true;
                System.out.println("\n" + (i + 1) + ". " + a[index]);
                for (String option : b[index]) {
                    System.out.println(" " + option);
                }
                System.out.printf("\nAnswer: ");
                int answer = input.nextInt();
                switch (index) {
                    case 0 -> {
                        if (answer == 4) {
                            score++;
                        }
                    }
                    case 1 -> {
                        if (answer == 4) {
                            score++;
                        }
                    }
                    case 2 -> {
                        if (answer == 4) {
                            score++;
                        }
                    }
                    case 3 -> {
                        if (answer == 3) {
                            score++;
                        }
                    }
                    case 4 -> {
                        if (answer == 1) {
                            score++;
                        }
                    }
                }
            }
            System.out.printf("\nScore: %d / %d", score, a.length);
        }
    }
}