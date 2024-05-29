package app.models;

import jakarta.persistence.Entity;

public class Card {
    private String value;
    private String suit;

    public Card() {
    }

    public Card(String value, String suit) {
        this.value = value;
        this.suit = suit;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getSuit() {
        return suit;
    }

    public void setSuit(String suit) {
        this.suit = suit;
    }

    @Override
    public String toString() {
        return suit + ":" + value;
    }

    public static Card fromString(String cardString) {
        String[] parts = cardString.split(":");
        return new Card(parts[0], parts[1]);
    }
}
