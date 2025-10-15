package ucr.ac.cr.c5j263_c5I146;
/**
 * Stats class - Tracks game statistics throughout the match
 */
public class Stats {
    // Static counters for game statistics
    private static int totalMoves = 0;
    private static int totalDamageDealt = 0;
    private static int totalKills = 0;
    private static int totalTurns = 0;

    /**
     * Records a move action
     */
    public static void recordMove() {
        totalMoves++;
    }

    /**
     * Records damage dealt
     * @param damage Amount of damage to record
     */
    public static void recordDamage(int damage) {
        if (damage > 0) {
            totalDamageDealt += damage;
        }
    }

    /**
     * Records a kill
     */
    public static void recordKill() {
        totalKills++;
    }

    /**
     * Records a turn taken
     */
    public static void recordTurn() {
        totalTurns++;
    }

    /**
     * Resets all statistics for a new game
     */
    public static void resetStats() {
        totalMoves = 0;
        totalDamageDealt = 0;
        totalKills = 0;
        totalTurns = 0;
    }

    /**
     * Prints the current game statistics
     */
    public static void printStats() {
        System.out.println("Total Moves: " + totalMoves);
        System.out.println("Total Damage Dealt: " + totalDamageDealt);
        System.out.println("Total Kills: " + totalKills);
        System.out.println("Total Turns: " + totalTurns);
    }

    /**
     * Gets a summary of statistics as a string
     * @return Statistics summary
     */
    public static String getStatsSummary() {
        return String.format("Moves: %d | Damage: %d | Kills: %d | Turns: %d",
                totalMoves, totalDamageDealt, totalKills, totalTurns);
    }
}