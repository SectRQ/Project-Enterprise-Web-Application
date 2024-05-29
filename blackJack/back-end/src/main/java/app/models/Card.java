package app.models;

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
        if (cardString == null || cardString.isEmpty()) {
            throw new IllegalArgumentException("Input string cannot be null or empty");
        }

        String[] parts = cardString.split(":");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Input string must be in the format 'suit:value'");
        }

        return new Card(parts[1].trim(), parts[0].trim());
    }
}
