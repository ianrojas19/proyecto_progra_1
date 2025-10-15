package ucr.ac.cr.c5j263_c5I146;

/**
 * Archer class - ranged attacker with lower HP
 */
class Archer extends Hero {
    private static final int ARCHER_HP = 10;
    private static final int BASE_DAMAGE = 5;

    /**
     * Constructor for Archer
     *
     * @param owner The player who owns this archer
     */
    public Archer(Player owner) {
        super(owner, 'A', "Archer", ARCHER_HP);
    }

    /**
     * Archer can move 1 tile in any direction (including diagonal)
     */
    @Override
    public boolean move(Board board, int targetRow, int targetCol) {
        if (!board.isValidPosition(targetRow, targetCol)) {
            return false;
        }

        int rowDiff = Math.abs(targetRow - row);
        int colDiff = Math.abs(targetCol - col);

        // Can move 1 tile in any direction
        if (rowDiff <= 1 && colDiff <= 1 && (rowDiff + colDiff > 0)) {
            boolean success = board.moveHero(this, targetRow, targetCol);
            if (success) {
                moveCount++;
            }
            return success;
        }

        return false;
    }

    /**
     * Archer attacks in straight lines up to 3 tiles away
     */
    @Override
    public int attack(Board board, Hero target) {
        if (target == null || !target.isAlive()) {
            return 0;
        }

        // Must be in straight line (same row or column)
        if (target.getRow() != row && target.getCol() != col) {
            return 0; // Not in straight line
        }

        // Check distance (up to 3 tiles)
        int distance = Math.max(Math.abs(target.getRow() - row),
                Math.abs(target.getCol() - col));
        if (distance < 1 || distance > 3) {
            return 0; // Out of range
        }

        // Calculate damage with bonus against tanks
        int damage = BASE_DAMAGE + (int) (Math.random() * 3); // 5-7 damage
        if (target instanceof Tank) {
            damage += 2; // Bonus against tanks
        }

        target.takeDamage(damage);
        damageDealt += damage;

        return damage;
    }
}
