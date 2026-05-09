package precisiondraw;

public class Leaderboard {

    private final Entry[] entries;
    private int count = 0;

    public Leaderboard(int capacity) {
        this.entries = new Entry[capacity];
    }

    public void recordMatchResult(String winnerName, String loserName) {
        Entry winner = getOrCreate(winnerName);
        Entry loser = getOrCreate(loserName);

        winner.matches++;
        winner.wins++;

        loser.matches++;
    }

    public void print() {
        if (count == 0) {
            System.out.println("Leaderboard is empty");
            return;
        }

        sortByWinsDescThenNameAsc();

        System.out.println(" < Leaderboard - Wins DESC - >");
        System.out.println("# | Players | Wins | Matches");

        for (int i = 0; i < count; i++) {
            Entry e = entries[i];
            System.out.println((i + 1) + " | " + e.name + " | " + e.wins + " | " + e.matches);
        }
    }

    private Entry getOrCreate(String name) {
        int idx = indexOf(name);
        if (idx != -1) return entries[idx];

        if (count >= entries.length) {
            throw new IllegalStateException("Leaderboard full, Increase capacity.");
        }

        Entry e = new Entry(name);
        entries[count++] = e;
        return e;
    }

    private int indexOf(String name) {
        for (int i = 0; i < count; i++) {
            if (entries[i].name.equalsIgnoreCase(name)) return i;
        }
        return -1;
    }

    public boolean exists(String name) {
        return indexOf(name) != -1;
    }

    public String getStatsLine(String name) {
        int idx = indexOf(name);
        if (idx == -1) return null;

        Entry e = entries[idx];
        return e.name + " | Wins: " + e.wins + " | Matches: " + e.matches;
    }

    public void printPlayersWithMoreThanWins(int minWinsExclusive) {
        boolean found = false;

        System.out.println("\nPlayers with more than " + minWinsExclusive + " wins:");

        for (int i = 0; i < count; i++) {
            Entry e = entries[i];
            if (e.wins > minWinsExclusive) {
                System.out.println(e.name + " | Wins: " + e.wins + " | Matches: " + e.matches);
                found = true;
            }
        }

        if (!found) {
            System.out.println("None found.");
        }
    }


    private void sortByWinsDescThenNameAsc() {
        for (int i = 1; i < count; i++) {
            Entry key = entries[i];
            int j = i - 1;

            while (j >= 0 && compare(entries[j], key) > 0) {
                entries[j + 1] = entries[j];
                j--;
            }
            entries[j + 1] = key;
        }
    }

    private int compare(Entry a, Entry b) {
        if (a.wins != b.wins) {
            return (b.wins - a.wins);
        }
        return a.name.compareToIgnoreCase(b.name);
    }

    private static class Entry {
        final String name;
        int wins = 0;
        int matches = 0;

        Entry(String name) {
            this.name = name;
        }
    }

    public void recordDraw(String player1, String player2) {
        Entry a = getOrCreate(player1);
        Entry b = getOrCreate(player2);

        a.matches++;
        b.matches++;
    }
}
