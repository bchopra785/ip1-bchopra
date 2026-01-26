package edu.brandeis.cosi103a.ip1;

/**
 * Abstract base class representing a card in the Dominion card game.
 * Each card has a name, cost in cryptocoins, and a value (APs or coins depending on type).
 */
public abstract class Card {
    private final String name;
    private final int cost;
    private final int value;

    /**
     * Constructs a Card with the specified properties.
     *
     * @param name  the name of the card
     * @param cost  the cost in cryptocoins to purchase this card
     * @param value the value of the card (APs for Automation cards, coins for Cryptocurrency cards)
     */
    public Card(String name, int cost, int value) {
        this.name = name;
        this.cost = cost;
        this.value = value;
    }

    /**
     * Gets the name of the card.
     *
     * @return the card's name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the cost of the card in cryptocoins.
     *
     * @return the purchase cost
     */
    public int getCost() {
        return cost;
    }

    /**
     * Gets the value of the card.
     * For Automation cards, this is Automation Points (APs).
     * For Cryptocurrency cards, this is the number of coins when played.
     *
     * @return the card's value
     */
    public int getValue() {
        return value;
    }

    /**
     * Returns a string representation of the card.
     *
     * @return a string in format "CardName (cost: X, value: Y)"
     */
    @Override
    public String toString() {
        return name + " (cost: " + cost + ", value: " + value + ")";
    }

    /**
     * Checks if two cards are equal based on their name.
     * Cards with the same name are considered equal.
     *
     * @param obj the object to compare with
     * @return true if the cards have the same name, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Card)) {
            return false;
        }
        Card other = (Card) obj;
        return this.name.equals(other.name);
    }

    /**
     * Returns hash code based on the card's name.
     *
     * @return hash code of the card's name
     */
    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
