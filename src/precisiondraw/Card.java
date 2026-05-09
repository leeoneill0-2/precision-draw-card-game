package precisiondraw;

public class Card {
    private final int rank;

    public Card(int rank) {
        this.rank = rank;
    }

    public int getRank() {
        return rank;
    }

    public int getValue() {
        if (rank >= 2 && rank <= 10) return rank;
        if (rank>= 11 && rank <= 13) return 10;
        return 11;
    }

    @Override
    public String toString() {
        return switch (rank) {
            case 11 -> "J";
            case 12 -> "Q";
            case 13 -> "K";
            case 14 -> "A";
            default -> String.valueOf(rank);
        };
    }

}
