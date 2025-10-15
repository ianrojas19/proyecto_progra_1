package ucr.ac.cr.c5j263_c5I146;
//  Board class manages the game grid and hero positions

public class Board {
    private Hero[][] grid;
    private int size;

    // Constructor for Board
    public Board(int size) {
        this.size = size;
        this.grid = new Hero[size][size];
    }

    // Gets the board size
    public int getSize() {
        return size;
    }

    // Gets the hero at a specific position, is going to return the Hero at position or null if empty/invalid

    public Hero getHeroAt(int row, int col) {
        if (!isValidPosition(row, col)) {
            return null;
        }
        return grid[row][col];
    }

//  Method to place a hero on the board, return true if placement successful, if not return false

    public boolean placeHero(Hero hero, int row, int col) {
        // Check if position is valid
        if (!isValidPosition(row, col)) {
            return false;
        }

        // Check if position is empty
        if (grid[row][col] != null) {
            return false;
        }

        // Place the hero
        grid[row][col] = hero;
        hero.setPosition(row, col);
        return true;
    }

    // Moves a hero to a new position, return true if move successful

    public boolean moveHero(Hero hero, int newRow, int newCol) {
        // Validate inputs
        if (hero == null || !isValidPosition(newRow, newCol)) {
            return false;
        }

        // Check if target position is empty
        if (grid[newRow][newCol] != null) {
            return false;
        }

        // Get current position
        int currentRow = hero.getRow();
        int currentCol = hero.getCol();

        // Clear old position
        if (isValidPosition(currentRow, currentCol)) {
            grid[currentRow][currentCol] = null;
        }

        // Place at new position
        grid[newRow][newCol] = hero;
        hero.setPosition(newRow, newCol);

        return true;
    }


    //Removes a hero from the board when killed, but the method is general to use in more cases
    public void removeHero(Hero hero) {

    //  Check if hero is null or not on the board
        if (hero == null) {
            return;
        }

//        If not null, get its position and, if valid and matches, remove it
        int row = hero.getRow();
        int col = hero.getCol();

        if (isValidPosition(row, col) && grid[row][col] == hero) {
            grid[row][col] = null;
        }
    }

    /**
     * Checks if a position is within board bounds defined in
     * the start of the game, return true if position is valid.
     */
    public boolean isValidPosition(int row, int col) {
        return row >= 0 && row < size && col >= 0 && col < size;
    }

    // Displays the current board visual state (Positions, Heroes in the arena, board style etc...) in the console
    public void displayBoard() {
        System.out.println("\n===== GAME BOARD =====");

        // Print column headers
        System.out.print("    ");
        for (int col = 0; col < size; col++) {
            System.out.printf("%3d", col);
        }
        System.out.println();

        // Print separator line
        System.out.print("   +");
        for (int col = 0; col < size; col++) {
            System.out.print("---");
        }
        System.out.println();

        // Print board rows
        for (int row = 0; row < size; row++) {
            System.out.printf("%2d |", row);
            for (int col = 0; col < size; col++) {
                Hero hero = grid[row][col];
                if (hero == null) {
                    System.out.print("  .");
                } else {
                    System.out.print("  " + hero.getSymbol());
                }
            }
            System.out.println();
        }
        System.out.println("======================");
    }
}