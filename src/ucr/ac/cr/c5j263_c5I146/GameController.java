package ucr.ac.cr.c5j263_c5I146;
import java.util.Scanner;

public class GameController {
    private Scanner scanner;
    private Board board;
    private Player player1;
    private Player player2;
    private boolean gameOver;
    private boolean gameSurrendered;

    // Constructor for GameController
    public GameController(Scanner scanner) {
        this.scanner = scanner;
        this.gameOver = false;
        this.gameSurrendered = false;
    }

    // tarts a new game, return true if game completed normally, false if interrupted

    public boolean startGame() {
        System.out.println("\n=== Starting New Game ===");

        // Get board size from user
        int boardSize = getBoardSize();
        board = new Board(boardSize);

        // Get player names
        System.out.print("Enter Player 1 Army name: ");
        String name1 = scanner.nextLine().trim();
        if (name1.isEmpty()) name1 = "Army P1";

        System.out.print("Enter Player 2 Army name: ");
        String name2 = scanner.nextLine().trim();
        if (name2.isEmpty()) name2 = "Army P2";

        // Initialize players
        player1 = new Player(name1, 1);
        player2 = new Player(name2, 2);

        // Place heroes on the board
        System.out.println("\nPlacing heroes on the board... (Randomly assigned)");
        player1.placeDefaultHeroes(board, 0); // First two rows
        player2.placeDefaultHeroes(board, boardSize - 2); // Last two rows

        // Display initial board
        board.displayBoard();

        // Randomly decide who starts
        Player currentPlayer = Math.random() < 0.5 ? player1 : player2;
        Player opponentPlayer = (currentPlayer == player1) ? player2 : player1;
        System.out.println("\n" + currentPlayer.getName() + " will start first!");

        // Game loop
        while (!gameOver) {
            System.out.println("\n========================================");
            System.out.println("Turn: " + currentPlayer.getName());
            System.out.println("========================================");

            // Take turn
            takeTurn(currentPlayer, opponentPlayer);

            // Check victory conditions
            if (checkVictory(currentPlayer, opponentPlayer)) {
                break;
            }

            // Swap players for next turn
            Player temp = currentPlayer;
            currentPlayer = opponentPlayer;
            opponentPlayer = temp;
        }

        // Display final statistics
        displayFinalStats();

        return true; // Game completed
    }

    // Method to get and validate board size input from user
    private int getBoardSize() {
        while (true) {
            System.out.print("Enter board size (5-20): ");
            String input = scanner.nextLine().trim();

            try {
                int size = Integer.parseInt(input);
                if (size >= 5 && size <= 20) {
                    return size;
                } else {
                    System.out.println("Size must be between 5 and 20.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // Manages a single turn for the current player through the menu actions
    private void takeTurn(Player currentPlayer, Player opponent) {
        board.displayBoard();

        System.out.println("\nChoose action:");
        System.out.println("1. Move hero");
        System.out.println("2. Attack");
        System.out.println("3. View hero stats");
        System.out.println("4. Pass turn");
        System.out.println("5. Surrender");
        System.out.print("Your choice: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                handleMove(currentPlayer);
                break;
            case "2":
                handleAttack(currentPlayer, opponent);
                break;
            case "3":
                currentPlayer.viewHeroStats(scanner);
                break;
            case "4":
                System.out.println("Turn passed.");
                break;
            case "5":
                handleSurrender(currentPlayer, opponent);
                break;
            default:
                System.out.println("Invalid choice. Turn passed.");
        }
    }

    // Handles hero's movement through the board
    private void handleMove(Player player) {
        Hero hero = player.selectHero(scanner);
        if (hero == null) {
            System.out.println("No hero selected.");
            return;
        }

        System.out.print("Enter target position (row col): ");
        try {
            String[] parts = scanner.nextLine().trim().split("\\s+");
            int targetRow = Integer.parseInt(parts[0]);
            int targetCol = Integer.parseInt(parts[1]);

            if (hero.move(board, targetRow, targetCol)) {
                System.out.println("Hero moved successfully!");
                Stats.recordMove();
            } else {
                System.out.println("Invalid move!");
            }
        } catch (Exception e) {
            System.out.println("Invalid input format!");
        }
    }

    //Handles attack action from a player to another player's hero
    private void handleAttack(Player attacker, Player defender) {
        Hero attackingHero = attacker.selectHero(scanner);
        if (attackingHero == null) {
            System.out.println("No hero selected.");
            return;
        }

        System.out.print("Enter target position (row col): ");
        try {
            String[] parts = scanner.nextLine().trim().split("\\s+");
            int targetRow = Integer.parseInt(parts[0]);
            int targetCol = Integer.parseInt(parts[1]);

            Hero targetHero = board.getHeroAt(targetRow, targetCol);
            if (targetHero == null) {
                System.out.println("No target at that position!");
                return;
            }

            if (targetHero.getOwner() == attacker) {
                System.out.println("Cannot attack your own hero!");
                return;
            }

            int damage = attackingHero.attack(board, targetHero);
            if (damage > 0) {
                System.out.println("Attack dealt " + damage + " damage!");
                Stats.recordDamage(damage);

                if (!targetHero.isAlive()) {
                    System.out.println(targetHero.getTypeName() + " was defeated!");
                    board.removeHero(targetHero);
                    Stats.recordKill();
                }
            } else {
                System.out.println("Attack failed - out of range or no damage!");
            }
        } catch (Exception e) {
            System.out.println("Invalid input format!");
        }
    }

    // Method that handles player surrender

    private void handleSurrender(Player surrenderingPlayer, Player winner) {
        System.out.println("\n" + surrenderingPlayer.getName() + " has surrendered!");
        System.out.println(winner.getName() + " wins the game!");
        gameOver = true;
        gameSurrendered = true;
    }

    // Checks if victory conditions are reached
    private boolean checkVictory(Player currentPlayer, Player opponent) {
        if (gameSurrendered) {
            return true;
        }

        if (!opponent.hasAliveHeroes()) {
            System.out.println("\n=== GAME OVER ===");
            System.out.println(currentPlayer.getName() + " wins! All enemy heroes defeated!");
            gameOver = true;
            return true;
        }

        return false;
    }

    //     Displays final game statistics
    private void displayFinalStats() {
        System.out.println("\n=== FINAL STATISTICS ===");
        System.out.println(player1.getName() + " - Heroes remaining: " + player1.countAliveHeroes());
        System.out.println(player2.getName() + " - Heroes remaining: " + player2.countAliveHeroes());
        Stats.printStats();
    }
}