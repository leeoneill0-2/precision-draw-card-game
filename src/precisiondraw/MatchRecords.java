package precisiondraw;

public class MatchRecords {
    private final String player1;
    private final String player2;
    private final int player1TotalScore;
    private final int player2TotalScore;
    private final String winner;

    public MatchRecords(String player1, String player2, int player1TotalScore, int player2TotalScore, String winner) {
        this.player1 = player1;
        this.player2 = player2;
        this.player1TotalScore = player1TotalScore;
        this.player2TotalScore = player2TotalScore;
        this.winner = winner;
    }

    public String getPlayer1() {
        return player1;
    }
    public String getPlayer2() {
        return player2;
    }

    public int getPlayer1TotalScore() {
        return player1TotalScore;
    }

    public int getPlayer2TotalScore() {
        return player2TotalScore;
    }

    public String getWinner() {
        return winner;
    }

    public boolean involvesPlayer(String name) {
        return player1.equalsIgnoreCase(name) || player2.equalsIgnoreCase(name);
    }

    @Override
    public String toString() {
        return player1 + " (" + player1TotalScore + ") vs " +
                player2 + "(" + player2TotalScore + ") | Winner: " + winner;
    }

}
