package edu.brandeis.cosi103a.ip1;

import java.util.Random;

/**
 * DiceGame class encapsulates the game logic for a 2-player dice rolling game.
 * This class handles the game state and logic without user input dependencies.
 */
public class DiceGame {
    private static final int NUM_PLAYERS = 2;
    private static final int TURNS_PER_PLAYER = 10;
    private static final int DIE_SIDES = 6;
    private static final int MAX_REROLLS = 2;
    
    private int[] scores;
    private String[] playerNames;
    private Random random;
    
    public DiceGame(String player1Name, String player2Name) {
        this.playerNames = new String[]{player1Name, player2Name};
        this.scores = new int[NUM_PLAYERS];
        this.random = new Random();
    }
    
    /**
     * Rolls a 6-sided die.
     * @return a random number between 1 and 6
     */
    public int rollDie() {
        return random.nextInt(DIE_SIDES) + 1;
    }
    
    /**
     * Gets the current score for a player.
     * @param playerIndex 0 for player 1, 1 for player 2
     * @return the player's current score
     */
    public int getScore(int playerIndex) {
        return scores[playerIndex];
    }
    
    /**
     * Adds points to a player's score.
     * @param playerIndex 0 for player 1, 1 for player 2
     * @param points the points to add
     */
    public void addScore(int playerIndex, int points) {
        scores[playerIndex] += points;
    }
    
    /**
     * Gets the total number of turns per player.
     * @return 10
     */
    public static int getTurnsPerPlayer() {
        return TURNS_PER_PLAYER;
    }
    
    /**
     * Gets the maximum number of re-rolls allowed per turn.
     * @return 2
     */
    public static int getMaxRerolls() {
        return MAX_REROLLS;
    }
    
    /**
     * Gets the number of players in the game.
     * @return 2
     */
    public static int getNumPlayers() {
        return NUM_PLAYERS;
    }
    
    /**
     * Determines the winner based on current scores.
     * @return 0 if player 1 wins, 1 if player 2 wins, -1 if tie
     */
    public int determineWinner() {
        if (scores[0] > scores[1]) {
            return 0;
        } else if (scores[1] > scores[0]) {
            return 1;
        } else {
            return -1;
        }
    }
    
    /**
     * Gets the name of a player.
     * @param playerIndex 0 for player 1, 1 for player 2
     * @return the player's name
     */
    public String getPlayerName(int playerIndex) {
        return playerNames[playerIndex];
    }
    
    /**
     * Resets the game state for a new game.
     */
    public void reset() {
        scores = new int[NUM_PLAYERS];
    }
    
    /**
     * Sets a custom Random instance (useful for testing).
     * @param random the Random instance to use
     */
    public void setRandom(Random random) {
        this.random = random;
    }
}


