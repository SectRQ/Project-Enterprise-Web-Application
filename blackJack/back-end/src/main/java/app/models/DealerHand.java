package app.models;

import java.util.List;

public class DealerHand {
    private List<Card> hand;

    public DealerHand() {
    }

    public DealerHand(List<Card> hand) {
        this.hand = hand;
    }

    public List<Card> getHand() {
        return hand;
    }

    public void setHand(List<Card> hand) {
        this.hand = hand;
    }
}