package edu.brandeis.cosi103a.ip1;

/**
 * Represents an Automation card in the Dominion game.
 * Automation cards contribute Automation Points (APs) to a player's score at the end of the game.
 * They are worth purchasing in order to increase your final score.
 */
public class AutomationCard extends Card {

    /**
     * Constructs an Automation card with the specified name, cost, and AP value.
     *
     * @param name  the name of the automation card
     * @param cost  the cost in cryptocoins to purchase this card
     * @param value the number of Automation Points this card contributes to the final score
     */
    public AutomationCard(String name, int cost, int value) {
        super(name, cost, value);
    }
}
