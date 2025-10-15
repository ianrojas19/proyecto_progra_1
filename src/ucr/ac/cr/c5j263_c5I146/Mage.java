package ucr.ac.cr.c5j263_c5I146;
/**
 * Mage class - area damage dealer with teleport movement
 */
class Mage extends Hero {
    private static final int MAGE_HP = 8;
    private static final int BASE_DAMAGE = 4;

    /**
     * Constructor for Mage
     *
     * @param owner The player who owns this mage
     */
    public Mage(Player owner) {
        super(owner, 'M', "Mage", MAGE_HP);
    }

    /**
     * Mage can teleport up to 2 tiles in any direction
     */
    @Override
    public boolean move(Board board, int targetRow, int targetCol) {
        if (!board.isValidPosition(targetRow, targetCol)) {
            return false;
        }

        int rowDiff = Math.abs(targetRow - row);
        int colDiff = Math.abs(targetCol - col);

        // Can teleport up to 2 tiles away
        if (Math.max(rowDiff, colDiff) <= 2) {
            boolean success = board.moveHero(this, targetRow, targetCol);
            if (success) {
                moveCount++;
            }
            return success;
        }

        return false;
    }

    /**
     * Mage performs area attack affecting target and adjacent cells
     */
    @Override
    public int attack(Board board, Hero target) {
        if (target == null || !target.isAlive()) {
            return 0;
        }

        // Mage can attack anywhere on the board (no range limit)
        int totalDamage = 0;

        // Attack target and all adjacent cells (3x3 area)
        for (int r = target.getRow() - 1; r <= target.getRow() + 1; r++) {
            for (int c = target.getCol() - 1; c <= target.getCol() + 1; c++) {
                Hero victim = board.getHeroAt(r, c);
                if (victim != null && victim.isAlive() && victim.getOwner() != owner) {
                    int damage = BASE_DAMAGE + (int) (Math.random() * 4); // 4-7 damage
                    if (victim instanceof Warrior) {
                        damage += 2; // Bonus against warriors
                    }
                    victim.takeDamage(damage);
                    totalDamage += damage;
                }
            }
        }

        damageDealt += totalDamage;
        return totalDamage;
    }
}
