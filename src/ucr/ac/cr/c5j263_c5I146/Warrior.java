package ucr.ac.cr.c5j263_c5I146;
/**
 * Warrior class - melee fighter with balanced stats
 */
class Warrior extends Hero {
    private static final int WARRIOR_HP = 15;
    private static final int BASE_DAMAGE = 6;

    /**
     * Constructor for Warrior
     *
     * @param owner The player who owns this warrior
     */
    public Warrior(Player owner) {
        super(owner, 'W', "Warrior", WARRIOR_HP);
    }

    /**
     * Warrior can move 1 tile orthogonally (up, down, left, right)
     */
    @Override
    public boolean move(Board board, int targetRow, int targetCol) {
        // Check if target position is valid
        if (!board.isValidPosition(targetRow, targetCol)) {
            return false;
        }

        // Calculate distance
        int rowDiff = Math.abs(targetRow - row);
        int colDiff = Math.abs(targetCol - col);

        // Warrior moves exactly 1 tile orthogonally
        if ((rowDiff == 1 && colDiff == 0) || (rowDiff == 0 && colDiff == 1)) {
            boolean success = board.moveHero(this, targetRow, targetCol);
            if (success) {
                moveCount++;
            }
            return success;
        }

        return false;
    }

    /**
     * Warrior attacks adjacent enemies
     */
    @Override
    public int attack(Board board, Hero target) {
        if (target == null || !target.isAlive()) {
            return 0;
        }

        // Check if target is adjacent (Manhattan distance = 1)
        int distance = Math.abs(target.getRow() - row) + Math.abs(target.getCol() - col);
        if (distance != 1) {
            return 0; // Out of range
        }

        // Calculate damage with random variation
        int damage = BASE_DAMAGE + (int) (Math.random() * 3); // 6-8 damage

        // Apply damage
        target.takeDamage(damage);
        damageDealt += damage;

        return damage;
    }
}
