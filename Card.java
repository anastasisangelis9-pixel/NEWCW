package src;

public class Card {
    // Preferred value of card  
    private final int value;

    // Creates new card with given value - throws error if value is negative
    public Card(int value) {
        if (value < 0) throw new IllegalArgumentException("Card value cannot be negative");
        this.value = value;
    }

    // Returns numeric value of card - used by players and decks to compare and discard cards 
    public int getValue(){
        return value;
    }

    // Return's card's string value as string (for output and logging)
    @Override
    public String toString(){
        return String.valueOf(value);
    }
}
