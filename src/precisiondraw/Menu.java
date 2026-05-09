package precisiondraw;

import java.util.Random;
import java.util.Scanner;

public class Menu {

    public static void run() {
        Scanner sc = new Scanner(System.in);
        Leaderboard leaderboard = new Leaderboard(50);
        MatchHistory history = new MatchHistory(200);

        while (true) {
            System.out.println(" -- Precision Draw --");
            System.out.println("1) Play Match (Level 3)");
            System.out.println("2) View Leaderboard");
            System.out.println("3) Search Player History");
            System.out.println("4) Compare Two Players");
            System.out.println("5) List Players With More Than X Wins");
            System.out.println("6) Run Simulation (Level 6");
            System.out.println("7) Exit");
            System.out.println("What Do You Choose: ");

            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {
                Level3FullMatch.run(leaderboard, history);
            } else if (choice.equals("2")) {
                leaderboard.print();
            } else if (choice.equals("3")) {
                System.out.println("Enter player name to search: ");
                String name = sc.nextLine().trim();
                history.printPlayerHistory(name);
            } else if (choice.equals("4")) {
                System.out.println("Enter first player name: ");
                String a = sc.nextLine().trim();

                System.out.print("Enter second player name: ");
                String b = sc.nextLine().trim();

                String aStats = leaderboard.getStatsLine(a);
                String bStats = leaderboard.getStatsLine(b);

                if (aStats == null) {
                    System.out.println("Player not found: " + a);
                } else {
                    System.out.println(aStats);
                }

                if (bStats == null) {
                    System.out.println(" Player not found: " + b);
                } else {
                    System.out.println(bStats);
                }

            } else if (choice.equals("5")) {
                System.out.println(" Enter X (show players with more than X wins): ");
                String line = sc.nextLine().trim();

                try {
                    int x = Integer.parseInt(line);
                } catch (NumberFormatException e) {
                    System.out.println(" Enter a valid whole number.");
            }
        } else if (choice.equals("6")) {
                Simulation.run(leaderboard, history, sc);

            } else if (choice.equals("7")) {
            System.out.println(" Goodbye.");
            return;

            } else {
                System.out.println(" Invalid choice.");
            }
        }
    }
}


