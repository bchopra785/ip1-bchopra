package edu.brandeis.cosi103a.ip1;

/**
 * Represents a Cryptocurrency card in the Dominion game.
 * Cryptocurrency cards provide coins when played during the buy phase.
 * These coins are used to purchase new cards from the supply.
 */
public class CryptocurrencyCard extends Card {

    /**
     * Constructs a Cryptocurrency card with the specified name, cost, and coin value.
     *
     * @param name  the name of the cryptocurrency card
     * @param cost  the cost in cryptocoins to purchase this card
     * @param value the number of coins this card provides when played
     */
    public CryptocurrencyCard(String name, int cost, int value) {
        super(name, cost, value);
    }
}
