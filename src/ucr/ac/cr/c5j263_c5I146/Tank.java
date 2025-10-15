package ucr.ac.cr.c5j263_c5I146;
/**
 * Tank class - high HP defender with reduced mobility
 */
class Tank extends Hero {
    private static final int TANK_HP = 20;
    private static final int BASE_DAMAGE = 3;

    /**
     * Constructor for Tank
     *
     * @param owner The player who owns this tank
     */
    public Tank(Player owner) {
        super(owner, 'T', "Tank", TANK_HP);
    }

    /**
     * Tank can move 1 tile orthogonally (slow movement)
     */
    @Override
    public boolean move(Board board, int targetRow, int targetCol) {
        if (!board.isValidPosition(targetRow, targetCol)) {
            return false;
        }

        int rowDiff = Math.abs(targetRow - row);
        int colDiff = Math.abs(targetCol - col);

        // Tank moves exactly 1 tile orthogonally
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
     * Tank attacks adjacent enemies with low damage
     */
    @Override
    public int attack(Board board, Hero target) {
        if (target == null || !target.isAlive()) {
            return 0;
        }

        // Check if target is adjacent
        int distance = Math.abs(target.getRow() - row) + Math.abs(target.getCol() - col);
        if (distance != 1) {
            return 0;
        }

        // Low but consistent damage
        int damage = BASE_DAMAGE + (int) (Math.random() * 2); // 3-4 damage

        target.takeDamage(damage);
        damageDealt += damage;

        return damage;
    }
}
