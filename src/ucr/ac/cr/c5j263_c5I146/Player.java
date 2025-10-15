package ucr.ac.cr.c5j263_c5I146;
import java.util.Scanner;

public class Player {
    private String name;
    private int playerNumber;
    private Hero[] heroes;
    private int heroCount;
    private static final int MAX_HEROES = 10;

    //Constructor for Player
    public Player(String name, int playerNumber) {
        this.name = name;
        this.playerNumber = playerNumber;
        this.heroes = new Hero[MAX_HEROES];
        this.heroCount = 0;
    }

    public String getName() {
        return name;
    }

    public int getPlayerNumber() {
        return playerNumber;
    }

    //Adds a hero to the player's roster
    public void addHero(Hero hero) {
        if (heroCount < MAX_HEROES) {
            heroes[heroCount] = hero;
            heroCount++;
        }
    }

    // Gets all heroes belonging to this player
    public Hero[] getHeroes() {
        Hero[] activeHeroes = new Hero[heroCount];
        for (int i = 0; i < heroCount; i++) {
            activeHeroes[i] = heroes[i];
        }
        return activeHeroes;
    }

    // Counts the number of alive heroes

    public int countAliveHeroes() {
        int count = 0;
        for (int i = 0; i < heroCount; i++) {
            if (heroes[i] != null && heroes[i].isAlive()) {
                count++;
            }
        }
        return count;
    }

    // Checks if player has any alive heroes,return true if player has alive heroes
    public boolean hasAliveHeroes() {
        return countAliveHeroes() > 0;
    }

    // Places default heroes on the board at game start randoml
    public void placeDefaultHeroes(Board board, int startRow) {
        // Create one of each hero type and saves it in the defaultHeroes array
        Hero[] defaultHeroes = {
                new Warrior(this),
                new Archer(this),
                new Mage(this),
                new Tank(this),
                new Assassin(this)
        };

//        Starts with the count of heroes placed in 0
        int placedCount = 0;
//        Gets the board size to use in the loops
        int boardSize = board.getSize();

        // Try to place heroes in the starting rows
        for (int i = 0; i < defaultHeroes.length; i++) {

            // TODO: Randomly place the heroes instead of sequentially
//            int randomPosition = (int)(Math.random() * 5);

//            Column to place the hero, random value from 0 to boardSize-1
            int col = (int) (Math.random() * boardSize) % boardSize;
//            Row to place the hero
            int row = startRow + (i / boardSize);

            // Make sure we don't go out of bounds
            if (row >= boardSize) {
                break;
            }

            if (board.placeHero(defaultHeroes[i], row, col)) {
                addHero(defaultHeroes[i]);
                placedCount++;
            } else{
                i--; // Retry placing this hero
            }
        }

        System.out.println(name + " placed " + placedCount + " heroes.");
    }


    // Method to select a hero

    public Hero selectHero(Scanner scanner) {
        System.out.println("\nSelect a hero:");

        // Display available heroes
        int aliveCount = 0;
//        Depending on the alive heroes (informed by .isAlive Hero method), show the list
        for (int i = 0; i < heroCount; i++) {
            if (heroes[i] != null && heroes[i].isAlive()) {
                System.out.println(i + ": " + heroes[i].getInfo());
                aliveCount++;
            }
        }

//        If no heroes are alive, inform the player and lost the game
        if (aliveCount == 0) {
            System.out.println("No heroes available!");
            return null;
        }


        System.out.print("Enter hero ID number (0 - 5): ");
        try {
            int index = Integer.parseInt(scanner.nextLine().trim());

            if (index >= 0 && index < heroCount) {
                Hero selected = heroes[index];
//                If the selected hero is alive, return it to action with it in the game
                if (selected != null && selected.isAlive()) {
//                    Return the selected hero
                    return selected;
                } else {
//                      ERROR message if the selected hero is not alive
                    System.out.println("Hero is not available!");
                }
            } else {
                // ERROR message if the selected hero is not in the roaster (range of heroes listed)
                System.out.println("Invalid hero number!");
            }
        } catch (NumberFormatException e) {
//            ERROR message if the input is not a number
            System.out.println("Invalid input!");
        }

        return null;
    }

    // Views detailed stats of a selected hero

    public void viewHeroStats(Scanner scanner) {
        Hero hero = selectHero(scanner);
        if (hero != null) {
            hero.displayDetailedStats();
        }
    }

}