package precisiondraw;

public class Player {
    private final String name;
    private int matchScore;

    public Player(String name) {
        this.name = name;
        this.matchScore = 0;
    }

    public String getName() {
        return name;
    }

    public int getMatchScore() {
        return matchScore;
    }

    public void addToMatchScore(int roundScore) {
        matchScore += roundScore;
    }

    public void resetMatchScore() {
        matchScore = 0;
    }
}
