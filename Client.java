import java.util.*;

public class Client {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Random r = new Random();
        boolean keepPlaying = true;
        while (keepPlaying) {
            ArrayList<int[]> path = buildPath();
            Queue<Enemy> waveQueue = buildWave(20, r);
            ArrayList<Enemy> enemies = new ArrayList<>();
            ArrayList<Tower> towers = new ArrayList<>();
            Game game = new Game(path, waveQueue, enemies, towers, 500, 100);
            System.out.println("A new game has been created.");
            int lastRound = 0;
            while (!game.isWon() && !game.isLost()) {
                int round = game.getTicks() / 10 + 1;
                if (round != lastRound) {
                    System.out.println("Round: " + round);
                    lastRound = round;
                }
                printMenu();
                int choice;
                if (s.hasNextInt()) {
                    choice = s.nextInt();
                    switch (choice) {
                    case 1:
                        break;
                    case 2:
                        break;
                    case 3:
                        break;
                    case 4:
                        break;
                    case 5:
                        break;
                    case 6:
                        keepPlaying = false;
                        break;
                    default:
                        System.out.println("You did not enter a valid option, please try again.");
                        break;
                    }
                }
                else {
                    System.out.println("You did not enter a valid option, please try again.");
                    s.next();
                }
            }

        }
        
    }

    public static ArrayList<int[]> buildPath() {
        ArrayList<int[]> path = new ArrayList<>();
        path.add(new int[]{0, 0});
        path.add(new int[]{0, 1});
        path.add(new int[]{0, 2});
        path.add(new int[]{1, 2});
        path.add(new int[]{2, 2});
        path.add(new int[]{2, 3});
        path.add(new int[]{2, 4});
        return path;
    }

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

    public static void printMenu() {
        System.out.println("What would you like to do? Please type a number corresponding to a valid option.");
        System.out.println("1. Place a new tower");
        System.out.println("2. Sell a current tower");
        System.out.println("3. Upgrade a current tower");
        System.out.println("4. Buy a boost");
        System.out.println("5. Wait until next tick");
        System.out.println("6. Exit Game");
    }
}
