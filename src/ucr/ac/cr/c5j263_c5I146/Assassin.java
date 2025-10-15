package ucr.ac.cr.c5j263_c5I146;
/**
 * Assassin class - high damage, diagonal movement specialist
 */
class Assassin extends Hero {
    private static final int ASSASSIN_HP = 9;
    private static final int BASE_DAMAGE = 7;

    /**
     * Constructor for Assassin
     *
     * @param owner The player who owns this assassin
     */
    public Assassin(Player owner) {
        super(owner, 'S', "Assassin", ASSASSIN_HP);
    }

    /**
     * Assassin moves exactly 2 tiles diagonally
     */
    @Override
    public boolean move(Board board, int targetRow, int targetCol) {
        if (!board.isValidPosition(targetRow, targetCol)) {
            return false;
        }

        int rowDiff = Math.abs(targetRow - row);
        int colDiff = Math.abs(targetCol - col);

        // Must move exactly 2 tiles diagonally
        if (rowDiff == 2 && colDiff == 2) {
            boolean success = board.moveHero(this, targetRow, targetCol);
            if (success) {
                moveCount++;
            }
            return success;
        }

        return false;
    }

    /**
     * Assassin performs double attack on adjacent enemies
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

        // Double attack with high damage
        int firstHit = BASE_DAMAGE + (int) (Math.random() * 3); // 7-9 damage
        int secondHit = BASE_DAMAGE + (int) (Math.random() * 3); // 7-9 damage

        // Bonus damage against mages and archers
        if (target instanceof Mage || target instanceof Archer) {
            firstHit += 3;
            secondHit += 3;
        }

        // Apply first hit
        target.takeDamage(firstHit);
        int totalDamage = firstHit;

        // Apply second hit only if target survived
        if (target.isAlive()) {
            target.takeDamage(secondHit);
            totalDamage += secondHit;
        }

        damageDealt += totalDamage;
        return totalDamage;
    }
}
