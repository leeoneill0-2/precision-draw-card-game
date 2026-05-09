package precisiondraw;

import java.util.Scanner;

public class Level1SinglePlayerRound {
    private static final int TARGET = 40;

    public static void run() {
        Deck deck = new Deck();
        Scanner sc = new Scanner(System.in);

        System.out.println(" -- Precision Draw  |  Level 1: Single Player Round --");
        System.out.println("Target: " + TARGET);

        int guess = readIntInRange(sc,"How many cards do you want to draw? (1-52): ", 1, 52);

        // Level 1 will simulate one player's round
        deck.resetAndShuffle();
        Hand hand = new Hand(guess);

        for (int i = 0; i < guess; i++) {
            hand.add(deck.deal());
        }

        int bestTotal = hand.bestTotalForTarget(TARGET);
        int score = Scoring.score(bestTotal, TARGET);

        System.out.println("\nYou drew: " + hand);
        System.out.println("Best total (Ace optimised): " + bestTotal);
        System.out.println("Score: " + score);

        if (bestTotal == TARGET) {
            System.out.println("Perfect! (5 point reward has been applied)");
        } else if (bestTotal < TARGET) {
            System.out.println("Undershot by " + (TARGET - bestTotal));
        } else {
            System.out.println("Overshot by " + (bestTotal - TARGET) + " (double penalty has been applied)");
        }


    }

    private static int readIntInRange(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();

            try {
                int value = Integer.parseInt(line);
                if (value < min || value > max) {
                    System.out.println("Enter a number between " + min + " and " + max + ".");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid whole number.");
            }

        }
    }
}
