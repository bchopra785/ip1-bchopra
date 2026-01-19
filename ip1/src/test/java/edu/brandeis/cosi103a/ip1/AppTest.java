package edu.brandeis.cosi103a.ip1;

import static org.junit.Assert.*;

import java.util.Random;

import org.junit.Before;
import org.junit.Test;

/**
 * Unit tests for the DiceGame class.
 */
public class AppTest 
{
    private DiceGame game;
    
    @Before
    public void setUp() {
        game = new DiceGame("Player 1", "Player 2");
    }
    
    /**
     * Test that rollDie returns a value between 1 and 6 inclusive.
     */
    @Test
    public void testRollDieReturnsValidValue() {
        for (int i = 0; i < 100; i++) {
            int roll = game.rollDie();
            assertTrue("Roll should be >= 1", roll >= 1);
            assertTrue("Roll should be <= 6", roll <= 6);
        }
    }
    
    /**
     * Test that all die values (1-6) can be rolled.
     */
    @Test
    public void testRollDieCoversAllValues() {
        // Create a deterministic Random with a fixed seed for variety
        boolean[] valuesSeen = new boolean[7]; // indices 0-6, we'll use 1-6
        
        for (int i = 0; i < 1000; i++) {
            game.setRandom(new Random(i));
            int roll = game.rollDie();
            valuesSeen[roll] = true;
        }
        
        // Check that we've seen all values 1-6
        for (int i = 1; i <= 6; i++) {
            assertTrue("Should see value " + i + " in 1000 rolls", valuesSeen[i]);
        }
    }
    
    /**
     * Test that score is initialized to 0 for both players.
     */
    @Test
    public void testInitialScoreIsZero() {
        assertEquals("Player 1 initial score should be 0", 0, game.getScore(0));
        assertEquals("Player 2 initial score should be 0", 0, game.getScore(1));
    }
    
    /**
     * Test adding points to a player's score.
     */
    @Test
    public void testAddScore() {
        game.addScore(0, 5);
        assertEquals("Player 1 score should be 5", 5, game.getScore(0));
        assertEquals("Player 2 score should still be 0", 0, game.getScore(1));
    }
    
    /**
     * Test adding multiple points to accumulate score.
     */
    @Test
    public void testAddMultipleScores() {
        game.addScore(0, 3);
        game.addScore(0, 4);
        game.addScore(1, 2);
        
        assertEquals("Player 1 score should be 7", 7, game.getScore(0));
        assertEquals("Player 2 score should be 2", 2, game.getScore(1));
    }
    
    /**
     * Test that player 1 wins when they have higher score.
     */
    @Test
    public void testPlayer1Wins() {
        game.addScore(0, 30);
        game.addScore(1, 20);
        
        assertEquals("Player 1 should win", 0, game.determineWinner());
    }
    
    /**
     * Test that player 2 wins when they have higher score.
     */
    @Test
    public void testPlayer2Wins() {
        game.addScore(0, 15);
        game.addScore(1, 25);
        
        assertEquals("Player 2 should win", 1, game.determineWinner());
    }
    
    /**
     * Test that a tie is detected when both players have the same score.
     */
    @Test
    public void testTieGame() {
        game.addScore(0, 20);
        game.addScore(1, 20);
        
        assertEquals("Game should be a tie", -1, game.determineWinner());
    }
    
    /**
     * Test getting player names.
     */
    @Test
    public void testGetPlayerNames() {
        assertEquals("Player 1 name should be 'Player 1'", "Player 1", game.getPlayerName(0));
        assertEquals("Player 2 name should be 'Player 2'", "Player 2", game.getPlayerName(1));
    }
    
    /**
     * Test custom player names.
     */
    @Test
    public void testCustomPlayerNames() {
        DiceGame customGame = new DiceGame("Alice", "Bob");
        assertEquals("Player 1 name should be 'Alice'", "Alice", customGame.getPlayerName(0));
        assertEquals("Player 2 name should be 'Bob'", "Bob", customGame.getPlayerName(1));
    }
    
    /**
     * Test getting turns per player.
     */
    @Test
    public void testGetTurnsPerPlayer() {
        assertEquals("Turns per player should be 10", 10, DiceGame.getTurnsPerPlayer());
    }
    
    /**
     * Test getting max rerolls.
     */
    @Test
    public void testGetMaxRerolls() {
        assertEquals("Max rerolls should be 2", 2, DiceGame.getMaxRerolls());
    }
    
    /**
     * Test getting number of players.
     */
    @Test
    public void testGetNumPlayers() {
        assertEquals("Number of players should be 2", 2, DiceGame.getNumPlayers());
    }
    
    /**
     * Test resetting game state.
     */
    @Test
    public void testReset() {
        game.addScore(0, 50);
        game.addScore(1, 30);
        
        game.reset();
        
        assertEquals("Player 1 score should be reset to 0", 0, game.getScore(0));
        assertEquals("Player 2 score should be reset to 0", 0, game.getScore(1));
    }
    
    /**
     * Test that a controlled Random produces consistent rolls.
     */
    @Test
    public void testSetRandomForDeterministicRolls() {
        // Using a fixed seed for reproducibility
        Random fixedRandom = new Random(42);
        game.setRandom(fixedRandom);
        
        int firstRoll = game.rollDie();
        
        // Reset with same seed to get same sequence
        game.setRandom(new Random(42));
        int secondRoll = game.rollDie();
        
        assertEquals("Rolls with same seed should be identical", firstRoll, secondRoll);
    }
    
    /**
     * Test realistic game scenario: multiple turns and winner determination.
     */
    @Test
    public void testRealisticGameScenario() {
        // Simulate 10 turns per player with average rolls
        for (int i = 0; i < 10; i++) {
            game.addScore(0, 4); // Average roll
            game.addScore(1, 3);
        }
        
        // Player 1 should have 40 points, Player 2 should have 30 points
        assertEquals("Player 1 should have 40 points", 40, game.getScore(0));
        assertEquals("Player 2 should have 30 points", 30, game.getScore(1));
        assertEquals("Player 1 should win", 0, game.determineWinner());
    }
}
