package precisiondraw;

import java.util.Scanner;

public class Level2TwoPlayerOneRound {

    private static final int TARGET = 40;

    public static void run() {
        Deck deck = new Deck();
        Scanner sc = new Scanner(System.in);

        System.out.println(" -- Level 2: Two Player, One Round --");
        System.out.println("Target: " + TARGET);

        int p1Guess = readIntInRange(sc, "Player 1 - how many cards? (1-26):", 1, 26);
        int p2Guess = readIntInRange(sc, "Player 2 - how many cards? (1-26):", 1, 26);


        // One round is one fresh shuffled deck shared  by p1 and p2
        deck.resetAndShuffle();


        Hand p1Hand = new Hand(p1Guess);
        for (int i = 0; i < p1Guess; i++) p1Hand.add(deck.deal());

        Hand p2Hand = new Hand(p2Guess);
        for (int i = 0; i < p2Guess; i++) p2Hand.add(deck.deal());

        int p1Total = p1Hand.bestTotalForTarget(TARGET);
        int p2Total = p2Hand.bestTotalForTarget(TARGET);

        int p1Score = Scoring.score(p1Total, TARGET);
        int p2Score = Scoring.score(p2Total, TARGET);

        System.out.println("\n < Results >");
        System.out.println("Player 1 drew: " + p1Hand);
        System.out.println("Player 1 best total: " + p1Total + " | score: " + p1Score);

        System.out.println("Player 2 drew: " + p2Hand);
        System.out.println("Player 2 best total: " + p2Total + " | score: " + p2Score);

        System.out.println("\n < Winner >");
        if (p1Score < p2Score) {
            System.out.println("Player 1 wins the round.");
        } else if (p2Score < p1Score) {
            System.out.println("Player 2 wins the round.");
        } else {
            System.out.println("Draw");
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
