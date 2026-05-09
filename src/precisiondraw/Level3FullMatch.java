package precisiondraw;

import java.util.Random;
import java.util.Scanner;

public class Level3FullMatch {

    private static final int ROUNDS = 4;
    private static final int START_TARGET = 40;

    public static void run(Leaderboard leaderboard, MatchHistory history) {
        Deck deck = new Deck();
        Scanner sc = new Scanner(System.in);
        Random rng = new Random();

        System.out.println(" -- Level 3: Full Match with Dynamically Changing Target --");

        // Ask names once a match
        String p1Name = readNonEmpty(sc, "Enter Player 1 name: ");
        String p2Name = readNonEmpty(sc, "Enter Player 2 name: ");
        while (p2Name.equalsIgnoreCase(p1Name)) {
            System.out.println("Names must be different.");
            p2Name = readNonEmpty(sc, "Enter Player 2 name: ");
        }

        if (leaderboard.exists(p1Name)) {
            System.out.println(" Welcome back, " + p1Name + ".");
        } else {
            System.out.println(" New player: " + p2Name + ".");
        }

        int target = START_TARGET;

        int firstPlayer = rng.nextBoolean() ? 1 : 2;

        Player p1 = new Player(p1Name);
        Player p2 = new Player(p2Name);

        for (int round = 1; round <= ROUNDS; round++) {
            System.out.println(" -- Round " + round + " --");
            System.out.println("Target: " + target);
            System.out.println("First player: " + (firstPlayer == 1 ? p1Name : p2Name));

            // Reshuffle after each round
            deck.resetAndShuffle();

            RoundResult rr = playRound(sc, deck, target, firstPlayer, p1Name, p2Name);

            p1.addToMatchScore(rr.p1Score);
            p2.addToMatchScore(rr.p2Score);

            System.out.println("\nRound summary:");
            System.out.println(p1Name + " best total: " + rr.p1BestTotal + " | round score: " + rr.p1Score);
            System.out.println(p2Name + " best total: " + rr.p2BestTotal + " | round score: " + rr.p2Score);

            target = updateTarget(target, rr.p1BestTotal, rr.p2BestTotal);

            // Alternates first player next round
            firstPlayer = (firstPlayer == 1) ? 2 : 1;
        }

        System.out.println("\n< Match Result (lowest total score wins) >");
        System.out.println(p1.getName() + " total score: " + p1.getMatchScore());
        System.out.println(p2.getName() + " total score: " + p2.getMatchScore());

        if (p1.getMatchScore() < p2.getMatchScore()) {
            System.out.println(p1.getName() + " wins the match!");
        } else if (p2.getMatchScore() < p1.getMatchScore()) {
            System.out.println(p2Name + " wins the match!");
        } else {
            System.out.println(" Draw Game.");
        }
        if (p1.getMatchScore() < p2.getMatchScore()) {
            leaderboard.recordMatchResult(p1.getName(), p2.getName());
        } else if (p2.getMatchScore() < p1.getMatchScore()) {
            leaderboard.recordMatchResult(p2.getName(), p1.getName());
        } else {
            leaderboard.recordDraw(p1.getName(), p2.getName());
        }
        leaderboard.print();

        String winnerName;
        if (p1.getMatchScore() < p2.getMatchScore()) {
            winnerName = p1.getName();
        } else if (p2.getMatchScore() < p1.getMatchScore()) {
            winnerName = p2.getName();
        } else {
            winnerName = "DRAW";
        }

        history.add(new MatchRecords(
                p1.getName(),
                p2.getName(),
                p1.getMatchScore(),
                p2.getMatchScore(),
                winnerName
        ));

    }

    private static RoundResult playRound(Scanner sc, Deck deck, int target, int firstPlayer, String p1Name, String p2Name) {
        int remainingCards = 52;

        TurnResult tFirst;
        TurnResult tSecond;

        if (firstPlayer == 1) {
            // Player 1 goes first
            tFirst = takeTurn(sc, deck, target, p1Name, remainingCards);
            remainingCards -= tFirst.guess;

            System.out.println("\nSecond player sees the first players outcome before choosing.");

            tSecond = takeTurn(sc, deck, target, p2Name, remainingCards);

            return new RoundResult(tFirst.score, tSecond.score, tFirst.bestTotal, tSecond.bestTotal);
        } else {

            tFirst = takeTurn(sc, deck, target, p2Name, remainingCards);
            remainingCards -= tFirst.guess;

            System.out.println("\n(Second player sees the first player's outcome before choosing.)");

            tSecond = takeTurn(sc, deck, target, p1Name, remainingCards);


            return new RoundResult(tSecond.score, tFirst.score, tSecond.bestTotal, tFirst.bestTotal);
        }
    }

    private static TurnResult takeTurn(Scanner sc, Deck deck, int target, String name, int maxGuess) {
        System.out.println(name + " turn. Target = " + target);


        if (maxGuess < 1) maxGuess = 1;

        int guess = readIntInRange(sc, name + ", how many cards do you draw? (1-" + maxGuess + "): ", 1, maxGuess);

        Hand hand = new Hand(guess);
        for (int i = 0; i < guess; i++) {
            hand.add(deck.deal());
        }

        int bestTotal = hand.bestTotalForTarget(target);
        int score = Scoring.score(bestTotal, target);

        System.out.println(name + " guessed: " + guess);
        System.out.println(name + " drew: " + hand);
        System.out.println(name + " best total: " + bestTotal + " | round score: " + score);

        return new TurnResult(guess, bestTotal, score);
    }

    private static int updateTarget(int currentTarget, int p1Total, int p2Total) {
        boolean p1Under = p1Total < currentTarget;
        boolean p2Under = p2Total < currentTarget;
        boolean p1Over = p1Total > currentTarget;
        boolean p2Over = p2Total > currentTarget;

        if (p1Under && p2Under) return currentTarget + 5;
        if (p1Over && p2Over) return currentTarget - 5;
        return currentTarget;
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

    private static String readNonEmpty(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Name cannot be blank.");
        }
    }

    private static class TurnResult {
        final int guess;
        final int bestTotal;
        final int score;

        TurnResult(int guess, int bestTotal, int score) {
            this.guess = guess;
            this.bestTotal = bestTotal;
            this.score = score;
        }
    }

    private static class RoundResult {
        final int p1Score;
        final int p2Score;
        final int p1BestTotal;
        final int p2BestTotal;

        RoundResult(int p1Score, int p2Score, int p1BestTotal, int p2BestTotal) {
            this.p1Score = p1Score;
            this.p2Score = p2Score;
            this.p1BestTotal = p1BestTotal;
            this.p2BestTotal = p2BestTotal;
        }
    }
}
