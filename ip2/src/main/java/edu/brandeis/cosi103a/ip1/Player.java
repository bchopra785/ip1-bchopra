package edu.brandeis.cosi103a.ip1;

/**
 * Represents a player in the Dominion card game.
 * Each player maintains a draw pile, a hand of cards, and a discard pile.
 * The player's deck consists of all these piles combined.
 */
public class Player {
    private final String name;
    private Deck drawPile;      // Cards to be drawn
    private Deck hand;          // Cards currently in hand
    private Deck discardPile;   // Cards that have been played or are waiting to be recycled

    /**
     * Constructs a Player with the specified name.
     *
     * @param name the player's name
     */
    public Player(String name) {
        this.name = name;
        this.drawPile = new Deck();
        this.hand = new Deck();
        this.discardPile = new Deck();
    }

    /**
     * Gets the player's name.
     *
     * @return the player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the draw pile (cards to be drawn).
     *
     * @return the draw pile
     */
    public Deck getDrawPile() {
        return drawPile;
    }

    /**
     * Gets the player's current hand.
     *
     * @return the hand
     */
    public Deck getHand() {
        return hand;
    }

    /**
     * Gets the discard pile.
     *
     * @return the discard pile
     */
    public Deck getDiscardPile() {
        return discardPile;
    }

    /**
     * Adds a card to the player's starter deck (directly to draw pile or discard pile).
     * Used during game initialization to set up the player's starting hand.
     *
     * @param card the card to add
     */
    public void addCardToStarter(Card card) {
        drawPile.add(card);
    }

    /**
     * Deals a new hand of 5 cards.
     * First, the current hand is moved to the discard pile.
     * Then, 5 cards are drawn from the draw pile.
     * If the draw pile has fewer than 5 cards, the discard pile is shuffled and added to the draw pile.
     */
    public void dealNewHand() {
        // Move current hand to discard pile
        while (!hand.isEmpty()) {
            discardPile.add(hand.drawTop());
        }

        // Draw 5 cards
        for (int i = 0; i < 5; i++) {
            // If draw pile is empty, shuffle discard pile and make it the draw pile
            if (drawPile.isEmpty()) {
                while (!discardPile.isEmpty()) {
                    drawPile.add(discardPile.drawTop());
                }
                drawPile.shuffle();
            }

            // Draw a card if available
            if (!drawPile.isEmpty()) {
                hand.add(drawPile.drawTop());
            }
        }
    }

    /**
     * Plays a card from the player's hand (removes it from hand and returns it).
     * Used during the buy phase to play cryptocurrency cards for coins.
     *
     * @param index the index of the card in the hand to play
     * @return the played card, or null if the index is invalid
     */
    public Card playCard(int index) {
        if (index < 0 || index >= hand.size()) {
            return null;
        }
        return hand.remove(index);
    }

    /**
     * Purchases a card by adding it to the discard pile.
     * Purchased cards go to the discard pile and will be shuffled into the draw pile later.
     *
     * @param card the card to purchase
     */
    public void purchaseCard(Card card) {
        discardPile.add(card);
    }

    /**
     * Discards a played card to the discard pile.
     *
     * @param card the card to discard
     */
    public void discardCard(Card card) {
        discardPile.add(card);
    }

    /**
     * Returns the total number of Automation Points (APs) in the player's entire deck.
     * This includes cards in the draw pile, hand, and discard pile.
     * Only Automation cards contribute to APs.
     *
     * @return the total APs in the player's deck
     */
    public int getTotalAPs() {
        int totalAPs = 0;

        // Count APs from draw pile
        for (Card card : drawPile.getAllCards()) {
            if (card instanceof AutomationCard) {
                totalAPs += card.getValue();
            }
        }

        // Count APs from hand
        for (Card card : hand.getAllCards()) {
            if (card instanceof AutomationCard) {
                totalAPs += card.getValue();
            }
        }

        // Count APs from discard pile
        for (Card card : discardPile.getAllCards()) {
            if (card instanceof AutomationCard) {
                totalAPs += card.getValue();
            }
        }

        return totalAPs;
    }

    /**
     * Initializes the player's starting deck with the given cards and shuffles it.
     * This should be called after all starter cards have been added via addCardToStarter().
     */
    public void shuffleStarterDeck() {
        drawPile.shuffle();
    }
}
