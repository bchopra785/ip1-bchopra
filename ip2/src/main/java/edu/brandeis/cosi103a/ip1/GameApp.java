package edu.brandeis.cosi103a.ip1;

/**
 * Main entry point for the Dominion card game.
 * Initializes a game between two automated players and runs the game to completion.
 * Displays the final results including each player's Automation Points and the winner.
 */
public class GameApp {

    /**
     * Main method to run the card game.
     * Creates two automated players, initializes the game, and plays until completion.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     DOMINION CARD GAME - PROTOTYPE      ");
        System.out.println("========================================\n");

        // Create a new game with two automated players
        CardGame game = new CardGame("Player 1", "Player 2");
        int turnCount = 0;

        System.out.println("Starting game...\n");

        // Play the game until all Frameworks are purchased
        while (!game.isGameOver()) {
            turnCount++;
            Player currentPlayer = game.getCurrentPlayer();

            // Play the buy phase
            game.playBuyPhase();

            // Play the cleanup phase
            game.playCleanupPhase();

            // Print turn summary
            System.out.println("Turn " + turnCount + ": " + currentPlayer.getName() + " played their turn");
            System.out.println("  Frameworks purchased so far: " + game.getFrameworksPurchased());

            // Move to next player
            game.nextTurn();
        }

        System.out.println("\n========================================");
        System.out.println("              GAME OVER!                ");
        System.out.println("========================================\n");

        // Calculate final scores
        int player1APs = game.getPlayer1().getTotalAPs();
        int player2APs = game.getPlayer2().getTotalAPs();

        System.out.println("FINAL RESULTS:");
        System.out.println("  " + game.getPlayer1().getName() + ": " + player1APs + " Automation Points");
        System.out.println("  " + game.getPlayer2().getName() + ": " + player2APs + " Automation Points");
        System.out.println();

        // Determine and announce winner
        int winner = game.getWinner();
        if (winner == 0) {
            System.out.println("WINNER: " + game.getPlayer1().getName() + "!");
        } else if (winner == 1) {
            System.out.println("WINNER: " + game.getPlayer2().getName() + "!");
        } else {
            System.out.println("TIE GAME!");
        }

        System.out.println("========================================\n");
    }
}
