package ucr.ac.cr.c5j263_c5I146;
// Abstract base class for Heroes in the game
abstract class Hero {
    protected Player owner;
    protected char symbol;
    protected String typeName;
    protected int maxHp;
    protected int currentHp;
    protected int row;
    protected int col;
    protected int damageDealt;
    protected int damageTaken;
    protected int moveCount;

//    Constructor for Hero

    public Hero(Player owner, char symbol, String typeName, int maxHp) {
        this.owner = owner;
        this.symbol = symbol;
        this.typeName = typeName;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
        this.row = -1;
        this.col = -1;
        this.damageDealt = 0;
        this.damageTaken = 0;
        this.moveCount = 0;
    }

    // Getter methods
    public Player getOwner() { return owner; }
    public char getSymbol() { return symbol; }
    public String getTypeName() { return typeName; }
    public int getRow() { return row; }
    public int getCol() { return col; }
    public int getCurrentHp() { return currentHp; }
    public boolean isAlive() { return currentHp > 0; }


    // Sets the position of the hero on the board based on row and column

    public void setPosition(int row, int col) {
        this.row = row;
        this.col = col;
    }

    // Method to apply damage to the hero and update stats
    public void takeDamage(int damage) {
        if (damage > 0) {
//            If the damage is greater than 0, Hero still alive and can take damage
            currentHp -= damage;
            damageTaken += damage;
            if (currentHp < 0) {
//                If not, it means the hero is dead
                currentHp = 0;
            }
        }
    }

    /**
     * Gets basic info about the hero
     * @return String with hero information
     * Health is included for better experience
     */
    public String getInfo() {
        return typeName + " [" + symbol + "] HP: " + currentHp + "/" + maxHp +
                " Pos: (" + row + "," + col + ")";
    }

//     Displays detailed statistics of the hero

    public void displayDetailedStats() {
        System.out.println("\n=== Hero Statistics ===");
        System.out.println("Type: " + typeName);
        System.out.println("Symbol: " + symbol);
        System.out.println("Health: " + currentHp + "/" + maxHp);
        System.out.println("Position: (" + row + ", " + col + ")");
        System.out.println("Damage Dealt: " + damageDealt);
        System.out.println("Damage Taken: " + damageTaken);
        System.out.println("Moves Made: " + moveCount);
    }

    /**
     * Abstract method for hero movement
     * @param board The game board
     * @param targetRow Target row position
     * @param targetCol Target column position
     * @return true if move was successful
     */
    public abstract boolean move(Board board, int targetRow, int targetCol);

    /**
     * Abstract method for hero attack
     * @param board The game board
     * @param target Target hero to attack
     * @return Damage dealt
     */
    public abstract int attack(Board board, Hero target);
}

