package precisiondraw;

import java.util.Random;
import java.util.Scanner;

public class Simulation {

    private static final int ROUNDS = 4;
    private static final int START_TARGET = 40;

    public static void run(Leaderboard leaderboard, MatchHistory history, Scanner sc) {
        int matches = readIntInRange(sc, " How man simulated matches to run? (1-100): ", 1, 100);


        Random rng = new Random();


        String p1 = "SimPlayer" + (rng.nextInt(10) + 1);
        String p2 = "SimPlayer" + (rng.nextInt(10) + 1);
        while (p2.equals(p1)) p2 = "SimPlayer" + (rng.nextInt(10) + 1);

        for (int m = 1; m <= matches; m++) {
            MatchOutcome out = playMatch(p1, p2, rng);

            //  leaderboard update
            if (out.winner.equals("DRAW")) leaderboard.recordDraw(p1, p2);
            else if (out.winner.equals(p1)) leaderboard.recordMatchResult(p1, p2);
            else {
                leaderboard.recordMatchResult(p2, p1);
            }

            history.add(new MatchRecords(
                    p1, p2,
                    out.p1Score, out.p2Score,
                    out.winner));
        }


        System.out.println("Simulation finished: " + matches + " matches between " + p1 + " and " + p2);
    }


    private static MatchOutcome playMatch(String p1, String p2, Random rng) {
        Deck deck = new Deck();

        int target = START_TARGET;
        int first = rng.nextBoolean() ? 1 : 2;

        int p1TotalScore = 0;
        int p2TotalScore = 0;

        for (int round = 1; round <= ROUNDS; round++) {
            deck.resetAndShuffle(); //here we r

            // Guess
            int firstGuess = 3 + rng.nextInt(5); // 3..7
            int secondGuess = firstGuess + 2;

            if (first == 1) {
                RoundResult r1 = autoTurn(deck, target, firstGuess);
                RoundResult r2 = autoTurn(deck, target, secondGuess);

                p1TotalScore += r1.score;
                p2TotalScore += r2.score;

                target = updateTarget(target, r1.bestTotal, r2.bestTotal);
            } else {
                RoundResult r2 = autoTurn(deck, target, firstGuess);
                RoundResult r1 = autoTurn(deck, target, secondGuess);

                p1TotalScore += r1.score;
                p2TotalScore += r2.score;

                target = updateTarget(target, r1.bestTotal, r2.bestTotal);
            }

            first = (first == 1) ? 2 : 1;
        }

        String winner;
        if (p1TotalScore < p2TotalScore) winner = p1;
        else if (p2TotalScore < p1TotalScore) winner = p2;
        else winner = "Draw";

        return new MatchOutcome(p1TotalScore, p2TotalScore, winner);
    }

    private static RoundResult autoTurn(Deck deck, int target, int guess) {
        Hand hand = new Hand(guess);
        for (int i = 0; i < guess; i++) hand.add(deck.deal());

        int best = hand.bestTotalForTarget(target);
        int score = Scoring.score(best, target);

        return new RoundResult(best, score);
    }

    private static int updateTarget(int currentTarget, int p1Total, int p2Total) {
        boolean bothUnder = (p1Total < currentTarget) && (p2Total < currentTarget);
        boolean bothOver = (p1Total > currentTarget) && (p2Total > currentTarget);

        if (bothUnder) return currentTarget + 5;
        if (bothOver) return currentTarget - 5;
        return currentTarget;
    }

    private static int readIntInRange(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                int v = Integer.parseInt(line);
                if (v < min || v > max) {
                    System.out.println("Enter a number between " + min + " and " + max + ".");
                    continue;
                }
                return v;
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid whole number.");
            }
        }
    }

    private static class RoundResult {
        final int bestTotal;
        final int score;

        RoundResult(int bestTotal, int score) {
            this.bestTotal = bestTotal;
            this.score = score;
        }
    }

    private static class MatchOutcome {
        final int p1Score;
        final int p2Score;
        final String winner;

        MatchOutcome(int p1Score, int p2Score, String winner) {
            this.p1Score = p1Score;
            this.p2Score = p2Score;
            this.winner = winner;
        }
    }
}