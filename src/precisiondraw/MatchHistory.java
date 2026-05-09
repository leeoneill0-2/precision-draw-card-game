package precisiondraw;

public class MatchHistory {

    private final MatchRecords[] records;
    private int count = 0;

    public MatchHistory(int capacity) {
        this.records = new MatchRecords[capacity];
    }

    public void add(MatchRecords record) {
        if (count >= records.length) {
            throw new IllegalStateException("Match history is full. Increase capacity");
        }
        records[count++] = record;
    }

    public void printPlayerHistory(String playerName) {
        boolean found = false;

        System.out.println(" -- Match History for " + playerName + " --");

        for (int i = 0; i < count; i++) {
            MatchRecords r = records[i];
            if (r.involvesPlayer(playerName)) {
                System.out.println(r);
                found = true;
            }
        }

        if (!found) {
            System.out.println(" No matches found for that player");
        }
    }
}
