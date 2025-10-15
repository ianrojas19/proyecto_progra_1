package ucr.ac.cr.c5j263_c5I146;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static boolean programRunning = true;

    public static void main(String[] args) {
        System.out.println("=== HEROES ARENA ===");

        while (programRunning) {
            showMainMenu();
            handleMenuChoice();
        }

        scanner.close();
        System.out.println("Thank you for playing Heroes Arena!");
    }


    private static void showMainMenu() {
        System.out.println("\n----- Main Menu -----");
        System.out.println("1. Start New Game");
        System.out.println("2. Instructions");
        System.out.println("3. Story");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }

    /**
     * Handles the user's menu selection
     */
    private static void handleMenuChoice() {
        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                startNewGame();
                break;
            case "2":
                showInstructions();
                break;
            case "3":
                showStory();
                break;
            case "4":
                programRunning = false;
                break;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }

    /**
     * Starts a new game and handles game completion
     */
    private static void startNewGame() {
        GameController gameController = new GameController(scanner);
        boolean gameCompleted = gameController.startGame();

        // If game was completed (not interrupted), ask if player wants to play again
        if (gameCompleted) {
            System.out.println("\nWould you like to play another game? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();

            if (!response.equals("yes") && !response.equals("y")) {
                System.out.println("Exiting to main menu...");
            } else {
                startNewGame();
            }
        }
    }

    // Shows game instructions
    private static void showInstructions() {
        System.out.println("\n=== Instructions ===");

//        try {
//            URI url = new URI("https://www.google.com");
//            Desktop.getDesktop().browse(url);
//        } catch (Exception e) {
////            e.printStackTrace();
//            System.out.println("Unable to open the web browser. Printing instructions in console:\n\n");
//
//        }

        System.out.println("Press Enter to continue...");
        scanner.nextLine();
    }

    // Shows game story
    private static void showStory() {
        System.out.println("\n=== Story ===");
        System.out.println("Available soon");
        System.out.println("Press Enter to continue...");
        scanner.nextLine();
    }
}