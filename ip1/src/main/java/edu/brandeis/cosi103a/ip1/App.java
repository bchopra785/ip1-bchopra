package edu.brandeis.cosi103a.ip1;

import java.util.Scanner;

/**
 * Dice Rolling Game - 2 player game with alternating turns
 * Each player gets 10 turns to roll a die and accumulate points
 */
public class App 
{
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main( String[] args )
    {
        System.out.println("=== Dice Rolling Game ===");
        System.out.println("Welcome! This is a 2-player dice rolling game.");
        System.out.println("Each player gets 10 turns to roll a die and accumulate points.");
        System.out.println("On each turn, you can re-roll up to 2 times.\n");
        
        // Get player names
        System.out.print("Enter name for Player 1: ");
        String player1Name = scanner.nextLine().trim();
        if (player1Name.isEmpty()) {
            player1Name = "Player 1";
        }
        
        System.out.print("Enter name for Player 2: ");
        String player2Name = scanner.nextLine().trim();
        if (player2Name.isEmpty()) {
            player2Name = "Player 2";
        }
        
        // Create game instance
        DiceGame game = new DiceGame(player1Name, player2Name);
        
        // Play the game
        System.out.println("\n--- Game Starting ---\n");
        
        for (int turn = 0; turn < DiceGame.getTurnsPerPlayer(); turn++) {
            for (int player = 0; player < DiceGame.getNumPlayers(); player++) {
                playTurn(game, player);
                System.out.println();
            }
        }
        
        // Determine winner
        System.out.println("=== Game Over ===");
        System.out.println(game.getPlayerName(0) + "'s Score: " + game.getScore(0));
        System.out.println(game.getPlayerName(1) + "'s Score: " + game.getScore(1));
        
        int winner = game.determineWinner();
        if (winner == 0) {
            System.out.println("\n🎉 " + game.getPlayerName(0) + " wins!");
        } else if (winner == 1) {
            System.out.println("\n🎉 " + game.getPlayerName(1) + " wins!");
        } else {
            System.out.println("\n🤝 It's a tie!");
        }
        
        scanner.close();
    }
    
    private static void playTurn(DiceGame game, int playerIndex) {
        System.out.println(game.getPlayerName(playerIndex) + "'s Turn:");
        
        int currentDieValue = game.rollDie();
        System.out.println("  Initial roll: " + currentDieValue);
        
        int rerollsUsed = 0;
        boolean endTurn = false;
        
        while (!endTurn && rerollsUsed < DiceGame.getMaxRerolls()) {
            System.out.print("  Do you want to re-roll? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();
            
            if (response.equals("yes") || response.equals("y")) {
                if (rerollsUsed < DiceGame.getMaxRerolls()) {
                    currentDieValue = game.rollDie();
                    rerollsUsed++;
                    System.out.println("  Re-roll #" + rerollsUsed + ": " + currentDieValue);
                } else {
                    System.out.println("  You've used all your re-rolls!");
                    endTurn = true;
                }
            } else {
                endTurn = true;
            }
        }
        
        game.addScore(playerIndex, currentDieValue);
        System.out.println("  Added " + currentDieValue + " points to your score.");
        System.out.println("  " + game.getPlayerName(playerIndex) + "'s Total Score: " + game.getScore(playerIndex));
    }
}


