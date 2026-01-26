package edu.brandeis.cosi103a.ip1;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Comprehensive unit tests for the Dominion card game prototype.
 * Tests cover card creation, deck operations, player operations, and game logic.
 */
public class CardGameTest {
    private Card bitcoinCard;
    private Card ethereumCard;
    private Card dogecoinCard;
    private Card methodCard;
    private Card moduleCard;
    private Card frameworkCard;

    @Before
    public void setUp() {
        bitcoinCard = new CryptocurrencyCard("Bitcoin", 0, 1);
        ethereumCard = new CryptocurrencyCard("Ethereum", 3, 2);
        dogecoinCard = new CryptocurrencyCard("Dogecoin", 6, 3);
        methodCard = new AutomationCard("Method", 2, 1);
        moduleCard = new AutomationCard("Module", 5, 3);
        frameworkCard = new AutomationCard("Framework", 8, 6);
    }

    // ==================== Card Tests ====================

    @Test
    public void testCryptocurrencyCardCreation() {
        assertEquals("Bitcoin", bitcoinCard.getName());
        assertEquals(0, bitcoinCard.getCost());
        assertEquals(1, bitcoinCard.getValue());
    }

    @Test
    public void testAutomationCardCreation() {
        assertEquals("Method", methodCard.getName());
        assertEquals(2, methodCard.getCost());
        assertEquals(1, methodCard.getValue());
    }

    @Test
    public void testCardToString() {
        assertTrue(bitcoinCard.toString().contains("Bitcoin"));
        assertTrue(bitcoinCard.toString().contains("cost: 0"));
        assertTrue(bitcoinCard.toString().contains("value: 1"));
    }

    @Test
    public void testCardEquality() {
        Card bitcoinCard2 = new CryptocurrencyCard("Bitcoin", 0, 1);
        assertEquals(bitcoinCard, bitcoinCard2);
    }

    @Test
    public void testCardInequality() {
        assertNotEquals(bitcoinCard, ethereumCard);
        assertNotEquals(methodCard, frameworkCard);
    }

    // ==================== Deck Tests ====================

    @Test
    public void testDeckAddCard() {
        Deck deck = new Deck();
        deck.add(bitcoinCard);
        assertEquals(1, deck.size());
    }

    @Test
    public void testDeckAddMultipleCards() {
        Deck deck = new Deck();
        deck.add(bitcoinCard);
        deck.add(ethereumCard);
        deck.add(methodCard);
        assertEquals(3, deck.size());
    }

    @Test
    public void testDeckRemoveCard() {
        Deck deck = new Deck();
        deck.add(bitcoinCard);
        deck.add(ethereumCard);
        Card removed = deck.remove(0);
        assertEquals(bitcoinCard, removed);
        assertEquals(1, deck.size());
    }

    @Test
    public void testDeckDrawTop() {
        Deck deck = new Deck();
        deck.add(bitcoinCard);
        deck.add(ethereumCard);
        Card drawn = deck.drawTop();
        assertEquals(ethereumCard, drawn);
        assertEquals(1, deck.size());
    }

    @Test
    public void testDeckPeekTop() {
        Deck deck = new Deck();
        deck.add(bitcoinCard);
        deck.add(ethereumCard);
        Card peeked = deck.peekTop();
        assertEquals(ethereumCard, peeked);
        assertEquals(2, deck.size()); // Card should still be in deck
    }

    @Test
    public void testDeckIsEmpty() {
        Deck deck = new Deck();
        assertTrue(deck.isEmpty());
        deck.add(bitcoinCard);
        assertFalse(deck.isEmpty());
    }

    @Test
    public void testDeckClear() {
        Deck deck = new Deck();
        deck.add(bitcoinCard);
        deck.add(ethereumCard);
        deck.clear();
        assertEquals(0, deck.size());
        assertTrue(deck.isEmpty());
    }

    @Test
    public void testDeckShuffle() {
        Deck deck = new Deck();
        for (int i = 0; i < 10; i++) {
            deck.add(bitcoinCard);
        }
        // Just verify shuffle doesn't throw exception and size is preserved
        deck.shuffle();
        assertEquals(10, deck.size());
    }

    @Test
    public void testDeckGet() {
        Deck deck = new Deck();
        deck.add(bitcoinCard);
        deck.add(ethereumCard);
        assertEquals(bitcoinCard, deck.get(0));
        assertEquals(ethereumCard, deck.get(1));
    }

    @Test
    public void testDeckGetAllCards() {
        Deck deck = new Deck();
        deck.add(bitcoinCard);
        deck.add(ethereumCard);
        assertEquals(2, deck.getAllCards().size());
    }

    @Test
    public void testDeckAddNull() {
        Deck deck = new Deck();
        deck.add(null);
        assertEquals(0, deck.size()); // Null cards should not be added
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testDeckRemoveInvalidIndex() {
        Deck deck = new Deck();
        deck.add(bitcoinCard);
        deck.remove(5); // Should throw exception
    }

    // ==================== Player Tests ====================

    @Test
    public void testPlayerCreation() {
        Player player = new Player("Alice");
        assertEquals("Alice", player.getName());
        assertNotNull(player.getDrawPile());
        assertNotNull(player.getHand());
        assertNotNull(player.getDiscardPile());
    }

    @Test
    public void testPlayerAddCardToStarter() {
        Player player = new Player("Alice");
        player.addCardToStarter(bitcoinCard);
        player.addCardToStarter(methodCard);
        assertEquals(2, player.getDrawPile().size());
    }

    @Test
    public void testPlayerDealNewHand() {
        Player player = new Player("Alice");
        // Add 10 cards to draw pile
        for (int i = 0; i < 10; i++) {
            player.addCardToStarter(bitcoinCard);
        }
        player.shuffleStarterDeck();

        player.dealNewHand();
        assertEquals(5, player.getHand().size());
    }

    @Test
    public void testPlayerDealNewHandRefillsFromDiscard() {
        Player player = new Player("Alice");
        // Add only 8 cards to draw pile
        for (int i = 0; i < 8; i++) {
            player.addCardToStarter(bitcoinCard);
        }
        player.shuffleStarterDeck();

        // First deal: should draw 5 cards
        player.dealNewHand();
        assertEquals(5, player.getHand().size());

        // Second deal: should move hand to discard, then draw from remaining pile + shuffled discard
        player.dealNewHand();
        assertEquals(5, player.getHand().size());
    }

    @Test
    public void testPlayerPlayCard() {
        Player player = new Player("Alice");
        for (int i = 0; i < 5; i++) {
            player.getHand().add(bitcoinCard);
        }

        Card played = player.playCard(0);
        assertEquals(bitcoinCard, played);
        assertEquals(4, player.getHand().size());
    }

    @Test
    public void testPlayerPlayCardInvalidIndex() {
        Player player = new Player("Alice");
        player.getHand().add(bitcoinCard);
        Card played = player.playCard(5); // Invalid index
        assertNull(played);
    }

    @Test
    public void testPlayerPurchaseCard() {
        Player player = new Player("Alice");
        player.purchaseCard(methodCard);
        assertEquals(1, player.getDiscardPile().size());
    }

    @Test
    public void testPlayerDiscardCard() {
        Player player = new Player("Alice");
        player.discardCard(bitcoinCard);
        assertEquals(1, player.getDiscardPile().size());
    }

    @Test
    public void testPlayerGetTotalAPs() {
        Player player = new Player("Alice");
        // Add APs to different piles
        player.getDrawPile().add(methodCard);      // 1 AP
        player.getHand().add(moduleCard);          // 3 APs
        player.getDiscardPile().add(frameworkCard); // 6 APs
        assertEquals(10, player.getTotalAPs());
    }

    @Test
    public void testPlayerGetTotalAPsIgnoresCryptocurrency() {
        Player player = new Player("Alice");
        player.getDrawPile().add(methodCard);    // 1 AP
        player.getDrawPile().add(bitcoinCard);   // 0 APs (not an automation card)
        player.getHand().add(ethereumCard);      // 0 APs (not an automation card)
        assertEquals(1, player.getTotalAPs());
    }

    @Test
    public void testPlayerGetTotalAPsZero() {
        Player player = new Player("Alice");
        player.getDrawPile().add(bitcoinCard);
        player.getHand().add(ethereumCard);
        assertEquals(0, player.getTotalAPs());
    }

    // ==================== CardGame Tests ====================

    @Test
    public void testCardGameCreation() {
        CardGame game = new CardGame("Alice", "Bob");
        assertNotNull(game.getPlayer1());
        assertNotNull(game.getPlayer2());
        assertNotNull(game.getCurrentPlayer());
        assertEquals("Alice", game.getPlayer1().getName());
        assertEquals("Bob", game.getPlayer2().getName());
    }

    @Test
    public void testCardGameInitializePlayerDecks() {
        CardGame game = new CardGame("Alice", "Bob");
        // Each player should have 10 cards in starter deck (7 Bitcoins + 3 Methods)
        int player1DeckSize = game.getPlayer1().getDrawPile().size() +
                               game.getPlayer1().getHand().size() +
                               game.getPlayer1().getDiscardPile().size();
        int player2DeckSize = game.getPlayer2().getDrawPile().size() +
                               game.getPlayer2().getHand().size() +
                               game.getPlayer2().getDiscardPile().size();
        assertEquals(10, player1DeckSize);
        assertEquals(10, player2DeckSize);
        // Each should have 5 cards in hand initially
        assertEquals(5, game.getPlayer1().getHand().size());
        assertEquals(5, game.getPlayer2().getHand().size());
    }

    @Test
    public void testCardGameNextTurn() {
        CardGame game = new CardGame("Alice", "Bob");
        Player firstPlayer = game.getCurrentPlayer();
        game.nextTurn();
        Player secondPlayer = game.getCurrentPlayer();
        assertNotEquals(firstPlayer.getName(), secondPlayer.getName());
    }

    @Test
    public void testCardGameIsGameNotOver() {
        CardGame game = new CardGame("Alice", "Bob");
        assertFalse(game.isGameOver());
    }

    @Test
    public void testCardGameWinner() {
        CardGame game = new CardGame("Alice", "Bob");
        // Manually set up winner condition
        // Player 1 with more APs
        game.getPlayer1().getDrawPile().add(frameworkCard);
        game.getPlayer1().getDrawPile().add(frameworkCard);
        game.getPlayer2().getDrawPile().add(methodCard);

        assertEquals(0, game.getWinner()); // Player 1 wins
    }

    @Test
    public void testCardGameTie() {
        CardGame game = new CardGame("Alice", "Bob");
        game.getPlayer1().getDrawPile().add(frameworkCard);
        game.getPlayer2().getDrawPile().add(frameworkCard);

        assertEquals(-1, game.getWinner()); // Tie
    }

    @Test
    public void testCardGameFrameworksPurchased() {
        CardGame game = new CardGame("Alice", "Bob");
        assertEquals(0, game.getFrameworksPurchased());
    }

    @Test
    public void testCardGameBuyPhase() {
        CardGame game = new CardGame("Alice", "Bob");
        Player player = game.getCurrentPlayer();

        // Clear hand and set up known state
        while (!player.getHand().isEmpty()) {
            player.getHand().drawTop();
        }

        // Add cryptocurrency cards to hand
        player.getHand().add(bitcoinCard);      // 1 coin
        player.getHand().add(ethereumCard);     // 2 coins
        // Total: 3 coins available

        int initialDiscardSize = player.getDiscardPile().size();
        game.playBuyPhase();

        // Hand should be empty after buy phase (all cards played/discarded)
        assertEquals(0, player.getHand().size());
        // Discard pile should have grown (played cards + possibly purchased card)
        assertTrue(player.getDiscardPile().size() >= initialDiscardSize);
    }

    @Test
    public void testCardGameCleanupPhase() {
        CardGame game = new CardGame("Alice", "Bob");
        Player player = game.getCurrentPlayer();

        // Add some cards to hand
        int cardsInHand = player.getHand().size();
        player.getHand().add(bitcoinCard);

        int handSizeBeforeCleanup = player.getHand().size();
        game.playCleanupPhase();
        int handSizeAfterCleanup = player.getHand().size();

        // After cleanup, should have a fresh hand of 5 cards
        assertEquals(5, handSizeAfterCleanup);
    }

    @Test
    public void testCardGameFullTurn() {
        CardGame game = new CardGame("Alice", "Bob");
        Player player1 = game.getPlayer1();
        Player player2 = game.getPlayer2();

        // Remember which player started
        Player startingPlayer = game.getCurrentPlayer();
        Player otherPlayer = (startingPlayer == player1) ? player2 : player1;

        // Play one full turn for current player
        game.playBuyPhase();
        game.playCleanupPhase();

        // Current player should have exactly 5 cards in hand after cleanup
        assertEquals(5, game.getCurrentPlayer().getHand().size());

        // Move to next player
        game.nextTurn();
        assertEquals(otherPlayer.getName(), game.getCurrentPlayer().getName());
    }

    @Test
    public void testCardGameMultipleTurns() {
        CardGame game = new CardGame("Alice", "Bob");

        // Play 10 turns
        for (int i = 0; i < 10; i++) {
            game.playBuyPhase();
            game.playCleanupPhase();
            game.nextTurn();
        }

        // Game should still not be over (only max 8 frameworks available)
        assertFalse(game.isGameOver());

        // Both players should have at least 5 cards in hand
        assertEquals(5, game.getPlayer1().getHand().size());
        assertEquals(5, game.getPlayer2().getHand().size());
    }

    @Test
    public void testCardGameInitializationHasCorrectSupplyDistribution() {
        CardGame game = new CardGame("Alice", "Bob");

        // After initialization, 20 cards should be distributed to players (10 each)
        // Original supply: 60 Bitcoin + 40 Ethereum + 30 Dogecoin + 14 Method + 8 Module + 8 Framework = 160 total
        // After distribution to players: 160 - 14 (methods) - 14 (bitcoins) = 132 remaining
        // We can't directly test supply size as it's private, but we can verify players got correct starter decks
        assertEquals(10, game.getPlayer1().getDrawPile().size() + game.getPlayer1().getHand().size() + game.getPlayer1().getDiscardPile().size());
    }

    @Test
    public void testPlayerStarterDeckShuffle() {
        Player player = new Player("Alice");
        for (int i = 0; i < 10; i++) {
            player.addCardToStarter(bitcoinCard);
        }
        player.shuffleStarterDeck();
        assertEquals(10, player.getDrawPile().size());
    }
}
