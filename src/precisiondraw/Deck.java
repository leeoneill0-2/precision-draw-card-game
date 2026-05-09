package precisiondraw;

import java.util.Random;

public class Deck {
    private final Card[] cards = new Card[52];
    private int topIndex = 0;
    private final Random rng = new Random();

    public Deck() {
        resetAndShuffle();
    }

    public void resetAndShuffle() {
        int idx = 0;


        for (int rank = 2; rank <= 14; rank++) {
            for (int i = 0; i < 4; i++) {
                cards[idx++] = new Card(rank);
            }
        }

        shuffle();
        topIndex = 0;
    }

    public Card deal() {
        if (topIndex >= cards.length) {
            resetAndShuffle();
        }
        return cards[topIndex++];

    }

    private void shuffle() {
        for (int i = cards.length - 1; i > 0; i--){
            int j = rng.nextInt(i+1);
            Card tmp = cards[i];
            cards[i] = cards[j];
            cards[j] = tmp;
        }
    }
}
