package edu.brandeis.cosi103a.ip1;

import java.util.Random;

/**
 * Represents the Dominion card game engine.
 * Manages the shared supply, players, turns, and game state.
 * The game is fully automated with no human input required.
 */
public class CardGame {
    // Card definitions for the supply
    private static final String BITCOIN = "Bitcoin";
    private static final String ETHEREUM = "Ethereum";
    private static final String DOGECOIN = "Dogecoin";
    private static final String METHOD = "Method";
    private static final String MODULE = "Module";
    private static final String FRAMEWORK = "Framework";

    private static final int BITCOIN_COST = 0;
    private static final int BITCOIN_VALUE = 1;
    private static final int ETHEREUM_COST = 3;
    private static final int ETHEREUM_VALUE = 2;
    private static final int DOGECOIN_COST = 6;
    private static final int DOGECOIN_VALUE = 3;
    private static final int METHOD_COST = 2;
    private static final int METHOD_VALUE = 1;
    private static final int MODULE_COST = 5;
    private static final int MODULE_VALUE = 3;
    private static final int FRAMEWORK_COST = 8;
    private static final int FRAMEWORK_VALUE = 6;

    // Supply quantities
    private static final int BITCOIN_SUPPLY = 60;
    private static final int ETHEREUM_SUPPLY = 40;
    private static final int DOGECOIN_SUPPLY = 30;
    private static final int METHOD_SUPPLY = 14;
    private static final int MODULE_SUPPLY = 8;
    private static final int FRAMEWORK_SUPPLY = 8;

    // Starter deck composition
    private static final int STARTER_BITCOINS = 7;
    private static final int STARTER_METHODS = 3;

    private Deck supply;
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private int currentPlayerIndex;
    private Random random;
    private int frameworksPurchased;

    /**
     * Constructs a new CardGame with two players.
     *
     * @param player1Name the name of the first player
     * @param player2Name the name of the second player
     */
    public CardGame(String player1Name, String player2Name) {
        this.random = new Random();
        this.supply = new Deck(random);
        this.player1 = new Player(player1Name);
        this.player2 = new Player(player2Name);
        this.currentPlayerIndex = random.nextInt(2); // Randomly choose starting player
        this.currentPlayer = (currentPlayerIndex == 0) ? player1 : player2;
        this.frameworksPurchased = 0;

        initializeSupply();
        initializePlayerDecks();
    }

    /**
     * Initializes the shared supply with all available cards.
     */
    private void initializeSupply() {
        // Cryptocurrency cards
        for (int i = 0; i < BITCOIN_SUPPLY; i++) {
            supply.add(new CryptocurrencyCard(BITCOIN, BITCOIN_COST, BITCOIN_VALUE));
        }
        for (int i = 0; i < ETHEREUM_SUPPLY; i++) {
            supply.add(new CryptocurrencyCard(ETHEREUM, ETHEREUM_COST, ETHEREUM_VALUE));
        }
        for (int i = 0; i < DOGECOIN_SUPPLY; i++) {
            supply.add(new CryptocurrencyCard(DOGECOIN, DOGECOIN_COST, DOGECOIN_VALUE));
        }

        // Automation cards
        for (int i = 0; i < METHOD_SUPPLY; i++) {
            supply.add(new AutomationCard(METHOD, METHOD_COST, METHOD_VALUE));
        }
        for (int i = 0; i < MODULE_SUPPLY; i++) {
            supply.add(new AutomationCard(MODULE, MODULE_COST, MODULE_VALUE));
        }
        for (int i = 0; i < FRAMEWORK_SUPPLY; i++) {
            supply.add(new AutomationCard(FRAMEWORK, FRAMEWORK_COST, FRAMEWORK_VALUE));
        }

        supply.shuffle();
    }

    /**
     * Initializes each player's starter deck and deals their initial hand.
     */
    private void initializePlayerDecks() {
        // Player 1 starter deck: 7 Bitcoins + 3 Methods
        for (int i = 0; i < STARTER_BITCOINS; i++) {
            Card card = findAndRemoveCardFromSupply(BITCOIN);
            player1.addCardToStarter(card);
        }
        for (int i = 0; i < STARTER_METHODS; i++) {
            Card card = findAndRemoveCardFromSupply(METHOD);
            player1.addCardToStarter(card);
        }
        player1.shuffleStarterDeck();
        player1.dealNewHand();

        // Player 2 starter deck: 7 Bitcoins + 3 Methods
        for (int i = 0; i < STARTER_BITCOINS; i++) {
            Card card = findAndRemoveCardFromSupply(BITCOIN);
            player2.addCardToStarter(card);
        }
        for (int i = 0; i < STARTER_METHODS; i++) {
            Card card = findAndRemoveCardFromSupply(METHOD);
            player2.addCardToStarter(card);
        }
        player2.shuffleStarterDeck();
        player2.dealNewHand();
    }

    /**
     * Finds a card with the specified name in the supply and removes it.
     * Used to draw cards from the supply for players.
     *
     * @param cardName the name of the card to find and remove
     * @return the card, or null if not found in supply
     */
    private Card findAndRemoveCardFromSupply(String cardName) {
        for (int i = 0; i < supply.size(); i++) {
            if (supply.get(i).getName().equals(cardName)) {
                return supply.remove(i);
            }
        }
        return null;
    }

    /**
     * Returns the current player.
     *
     * @return the player whose turn it is
     */
    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Returns player 1.
     *
     * @return player 1
     */
    public Player getPlayer1() {
        return player1;
    }

    /**
     * Returns player 2.
     *
     * @return player 2
     */
    public Player getPlayer2() {
        return player2;
    }

    /**
     * Plays the buy phase of the current player's turn.
     * The player plays all cryptocurrency cards from their hand to accumulate coins,
     * then buys up to 1 card from the supply.
     * The automated strategy: play all cryptocurrency cards first, then buy the
     * most expensive card affordable.
     */
    public void playBuyPhase() {
        Player player = currentPlayer;
        int coins = 0;

        // Play all cryptocurrency cards from hand to accumulate coins
        int handSize = player.getHand().size();
        for (int i = 0; i < handSize; i++) {
            Card card = player.playCard(0); // Always play from index 0
            if (card instanceof CryptocurrencyCard) {
                coins += card.getValue();
            }
            // Discard the played card
            player.discardCard(card);
        }

        // Buy the most expensive card we can afford
        Card bestCard = findMostExpensiveAffordableCard(coins);
        if (bestCard != null) {
            player.purchaseCard(bestCard);
            frameworksPurchased += (bestCard.getName().equals(FRAMEWORK)) ? 1 : 0;
        }
    }

    /**
     * Finds the most expensive card in the supply that costs <= coins.
     * Used for automated purchase decision. Returns null if no card is affordable.
     *
     * @param coins the number of coins available to spend
     * @return the most expensive affordable card, or null if none are affordable
     */
    private Card findMostExpensiveAffordableCard(int coins) {
        Card bestCard = null;
        int bestCost = -1;

        for (int i = 0; i < supply.size(); i++) {
            Card card = supply.get(i);
            if (card.getCost() <= coins && card.getCost() > bestCost) {
                bestCard = card;
                bestCost = card.getCost();
            }
        }

        if (bestCard != null) {
            // Remove the selected card from supply
            supply.remove(supply.size() - 1); // More efficient to remove from end or find exact index
            // Better: find exact index
            for (int i = 0; i < supply.size(); i++) {
                if (supply.get(i) == bestCard) {
                    supply.remove(i);
                    break;
                }
            }
        }

        return bestCard;
    }

    /**
     * Plays the cleanup phase of the current player's turn.
     * All cards in the hand are moved to the discard pile,
     * and a new hand of 5 cards is dealt.
     */
    public void playCleanupPhase() {
        currentPlayer.dealNewHand();
    }

    /**
     * Advances to the next player's turn.
     */
    public void nextTurn() {
        currentPlayerIndex = 1 - currentPlayerIndex; // Toggle between 0 and 1
        currentPlayer = (currentPlayerIndex == 0) ? player1 : player2;
    }

    /**
     * Checks if the game has ended.
     * Game ends when all Framework cards have been purchased.
     *
     * @return true if the game has ended, false otherwise
     */
    public boolean isGameOver() {
        return frameworksPurchased >= FRAMEWORK_SUPPLY;
    }

    /**
     * Gets the number of Frameworks purchased so far.
     *
     * @return the number of Frameworks purchased
     */
    public int getFrameworksPurchased() {
        return frameworksPurchased;
    }

    /**
     * Determines the winner of the game.
     * The winner is the player with the most Automation Points (APs).
     *
     * @return 0 if player 1 wins, 1 if player 2 wins, -1 if it's a tie
     */
    public int getWinner() {
        int ap1 = player1.getTotalAPs();
        int ap2 = player2.getTotalAPs();

        if (ap1 > ap2) {
            return 0;
        } else if (ap2 > ap1) {
            return 1;
        } else {
            return -1;
        }
    }

    /**
     * Sets the Random instance for this game (useful for testing with deterministic results).
     *
     * @param random the Random instance to use
     */
    public void setRandom(Random random) {
        this.random = random;
        supply.setRandom(random);
    }
}
