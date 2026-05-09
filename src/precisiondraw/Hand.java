package precisiondraw;

public class Hand {
    private final Card[] cards;
    private int size = 0;

    public Hand(int maxCards) {
        this.cards = new Card[maxCards];
    }
    public void add(Card card) {
        if (size >= cards.length) {
            throw new IllegalStateException("Hand is full");
        }
        cards[size++] = card;
    }

    public int size() {
        return size;
    }

    public Card get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid card index");
        }
        return cards[index];
    }

    public int bestTotalForTarget(int target) {
        int total = 0;
        int aceCount = 0;

        for (int i = 0; i < size; i++) {
            Card c =cards[i];
            total += c.getValue();
            if (c.getRank() == 14) aceCount++;
        }

        int bestTotal = total;
        int bestScore = Scoring.score(bestTotal, target);

        for (int flips = 1; flips <= aceCount; flips++) {
            int candidateTotal = total - (10 * flips);
            int candidateScore = Scoring.score(candidateTotal, target);

            if (candidateScore < bestScore) {
                bestScore = candidateScore;
                bestTotal = candidateTotal;
            }
        }

        return bestTotal;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            sb.append(cards[i]);
            if (i < size - 1) sb.append(" ");
        }
        return sb.toString();
    }
}
