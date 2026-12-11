// Class responsible for running the program: it builds the path and wave, reads the player's menu choices and calls helper methods accordingly, and displays the game map after each tick.

import java.util.*;

public class Client {

    // The main method that permits the launch of new game instances until the user exits the program or enters invalid input.
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Random r = new Random();
        boolean keepPlaying = true;
        int cost = 20;
        while (keepPlaying) {
            ArrayList<int[]> path = buildPath();
            Queue<Enemy> waveQueue = buildWave(50, r);
            ArrayList<Enemy> enemies = new ArrayList<>();
            ArrayList<Tower> towers = new ArrayList<>();
            // Initialize game instance.
            Game game = new Game(path, waveQueue, enemies, towers, 20, 100, cost);
            System.out.println("A new game has been created.");
            boolean endCurrentGame = false;
            int lastRound = 0;
            // Continue the game loop until the user wants to exit, the game is over, or the game is won.
            while (!game.isWon() && !game.isLost() && !endCurrentGame) {
                clearScreen();
                game.printMap();
                int round = game.getTicks() / 5 + 1;
                if (round != lastRound) {
                    System.out.println("Round: " + round);
                    lastRound = round;
                }
                printMenu();
                int choice;
                boolean acted = false;
                if (s.hasNextInt()) {
                    choice = s.nextInt();
                    switch (choice) {
                    case 0:
                        printTowers(towers);
                        break;
                    case 1:
                        for (int i = 0; i < enemies.size(); i++) {
                            Enemy e = enemies.get(i);
                            int[] pos = path.get(e.getStep());
                            // Display enemy and respective attributes for user viewing.
                            System.out.println(i + ": " + e.getType() + " (HP " + e.getHp() + ") at (" + pos[0] + ", " + pos[1] + ")");
                        }
                        break;
                    case 2:
                        System.out.print("Enter the row number for the tower to be placed: ");
                        int row = s.nextInt();
                        System.out.print("Enter the column number for the tower to be placed: ");
                        int col = s.nextInt();
                        System.out.print("Enter the type of tower you would like to place (Types available: normal, armored, camo): ");
                        String type = s.next();
                        acted = game.placeTower(row, col, cost, type);
                        break;
                    case 3:
                        printTowers(towers);
                        System.out.print("Enter the index for the tower to sell: ");
                        int index = s.nextInt();
                        acted = game.sellTower(index);
                        break;
                    case 4:
                        printTowers(towers);
                        System.out.print("Enter the index for the tower to upgrade: ");
                        int idx = s.nextInt();
                        acted = game.upgradeTower(idx);
                        break;
                    case 5:
                        acted = game.purchaseBoost();
                        break;
                    case 6:
                        acted = true;
                        break;
                    case 7:
                        printInstructions();
                        break;
                    case 8:
                        endCurrentGame = true;
                        break;
                    default:
                        System.out.println("You did not enter a valid option, please try again.");
                        break;
                    }
                    if (acted) {
                        // Only make the game tick when an action has been successfully completed.
                        game.tick();
                    }
                    System.out.print("Press Enter to continue...");
                    s.nextLine();
                    s.nextLine();
                }
                else {
                    System.out.println("You did not enter a valid option, please try again.");
                    s.next();
                }
            }
            if (game.isWon()) {
                System.out.println("Congratulations, you successfully cleared all waves!");
            }
            else if (game.isLost()) {
                System.out.println("Unfortunately, too many enemies passed through to the end. Game over.");
            }
            if (keepPlaying) {
                System.out.print("Would you like to play again? (y/n) ");
                keepPlaying = s.next().equalsIgnoreCase("y");
            }
        }
    }

    // Constructs an ArrayList of integer arrays representing the waypoint path for enemies to follow as they spawn in.

    public static ArrayList<int[]> buildPath() {
        ArrayList<int[]> path = new ArrayList<>();
        path.add(new int[]{0, 0});
        path.add(new int[]{0, 1});
        path.add(new int[]{0, 2});
        path.add(new int[]{0, 3});
        path.add(new int[]{0, 4});
        path.add(new int[]{1, 4});
        path.add(new int[]{2, 4});
        path.add(new int[]{2, 3});
        path.add(new int[]{2, 2});
        path.add(new int[]{2, 1});
        path.add(new int[]{2, 0});
        path.add(new int[]{3, 0});
        path.add(new int[]{4, 0});
        path.add(new int[]{4, 1});
        path.add(new int[]{4, 2});
        path.add(new int[]{4, 3});
        path.add(new int[]{4, 4});
        path.add(new int[]{4, 5});
        path.add(new int[]{4, 6});
        path.add(new int[]{5, 6});
        path.add(new int[]{6, 6});
        path.add(new int[]{6, 7});
        path.add(new int[]{6, 8});
        path.add(new int[]{5, 8});
        path.add(new int[]{4, 8});
        path.add(new int[]{4, 9});
        path.add(new int[]{4, 10});
        path.add(new int[]{5, 10});
        path.add(new int[]{6, 10});
        path.add(new int[]{7, 10});
        path.add(new int[]{8, 10});
        path.add(new int[]{8, 9});
        path.add(new int[]{8, 8});
        path.add(new int[]{8, 7});
        path.add(new int[]{8, 6});
        path.add(new int[]{8, 5});
        path.add(new int[]{8, 4});
        path.add(new int[]{8, 3});
        path.add(new int[]{8, 2});
        path.add(new int[]{8, 1});
        path.add(new int[]{8, 0});
        path.add(new int[]{9, 0});
        path.add(new int[]{10, 0});
        path.add(new int[]{10, 1});
        path.add(new int[]{10, 2});
        path.add(new int[]{10, 3});
        path.add(new int[]{10, 4});
        path.add(new int[]{10, 5});
        path.add(new int[]{10, 6});
        path.add(new int[]{10, 7});
        path.add(new int[]{10, 8});
        path.add(new int[]{10, 9});
        path.add(new int[]{10, 10});
        path.add(new int[]{10, 11});
        path.add(new int[]{10, 12});
        path.add(new int[]{11, 12});
        path.add(new int[]{12, 12});
        path.add(new int[]{12, 13});
        path.add(new int[]{12, 14});
        path.add(new int[]{13, 14});
        path.add(new int[]{14, 14});
        return path;
    }

    // Helper method for constructing a new wave of enemies with a random amount of health between 3 and 10. Enemies are stored in a queue, leaving the queue when they spawn into the map.

    public static Queue<Enemy> buildWave(int count, Random rng) {
        Queue<Enemy> waveQueue = new LinkedList<>();
        String[] enemyTypes = {"normal", "armored", "camo"};
        for (int i = 0; i < count; i++) {
            String type = enemyTypes[rng.nextInt(enemyTypes.length)];
            int hp = 3 + rng.nextInt(8);
            waveQueue.offer(new Enemy(hp, type));
        }
        return waveQueue;
    }

    // Helper method for printing the menu of actions that is displayed at the start of the game and after every action.

    public static void printMenu() {
        System.out.println("What would you like to do? Please type a number corresponding to a valid option.");
        System.out.println("0. Tower Lookup");
        System.out.println("1. Enemy Lookup");
        System.out.println("2. Place a new tower");
        System.out.println("3. Sell a current tower");
        System.out.println("4. Upgrade a current tower");
        System.out.println("5. Buy a boost");
        System.out.println("6. Wait until next tick");
        System.out.println("7. Read Instructions");
        System.out.println("8. End Current Game");
    }

    // Helper method for printing information about the current towers that have been placed by the user.

    public static void printTowers(ArrayList<Tower> towers) {
        for (int i = 0; i < towers.size(); i++) {
            Tower t = towers.get(i);
            System.out.println(i + ": " + t.getType() + " at (" + t.getRow() + ", " + t.getCol() + ") (Level " + t.getLevel() + ")");
        }
    }

    // Helper method for printing the instructions on how to play the game.

    public static void printInstructions() {
        System.out.println("=== HOW TO PLAY ===");
        System.out.println();
        System.out.println("GOAL: Survive all 50 enemies in the wave. Enemies walk along the path.");
        System.out.println("If too many get through, you lose.");
        System.out.println();
        System.out.println("MAP SYMBOLS:");
        System.out.println("  *  path enemies walk along");
        System.out.println("  .  empty ground");
        System.out.println("  E  exit (enemies that reach it damage your health)");
        System.out.println("  t  your tower");
        System.out.println("  e  enemy");
        System.out.println();
        System.out.println("TOWERS:");
        System.out.println("  Place towers on empty ground, not on the path. Each costs 20 gold.");
        System.out.println("  A tower only attacks enemies of its own type (normal, armored, camo).");
        System.out.println("  Upgrading costs 20 x current level and makes the tower stronger.");
        System.out.println("  Selling refunds 20 x level.");
        System.out.println();
        System.out.println("ENEMIES:");
        System.out.println("  Each enemy has HP. Towers reduce it.");
        System.out.println("  Killing an enemy earns 5 gold.");
        System.out.println("  An enemy that reaches the exit costs you health equal to its remaining HP.");
        System.out.println();
        System.out.println("BOOST:");
        System.out.println("  Costs 30 gold. Doubles tower damage for 5 turns.");
        System.out.println();
        System.out.println("EACH TURN:");
        System.out.println("  Every action that succeeds advances the game by one turn.");
        System.out.println("  Waiting also advances the game and costs nothing.");
        System.out.println();
        System.out.println("WIN: Clear all enemies in the wave with health above 0.");
        System.out.println("LOSE: Health reaches 0 or below.");
    }

    // Clears the terminal screen using an ANSI escape code sequence.

    public static void clearScreen() {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
    }

}


