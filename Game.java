import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;

// Holds the state of one game and runs each tick: spawning, attacking, moving enemies, and checking wins or losses.

public class Game {

    private ArrayList<int[]> path;
    private Queue<Enemy> waveQueue;
    private ArrayList<Enemy> enemies;
    private ArrayList<Tower> towers;
    private int health;
    private int gold;
    private int ticks;
    private int boostTicks;
    private int towerCost;

    // Constructor for creating a new game instance.

    public Game(ArrayList<int[]> path, Queue<Enemy> waveQueue, ArrayList<Enemy> enemies, ArrayList<Tower> towers, int health, int gold, int towerCost) {
        this.path = path;
        this.waveQueue = waveQueue;
        this.health = health;
        this.gold = gold;
        this.enemies = enemies;
        this.towers = towers;
        this.towerCost = towerCost;
    }

    // Returns the amount of gold that the user has.

    public int getGold() {
        return gold;
    }

    // Returns the number of ticks that have passed since the start.

    public int getTicks() {
        return ticks;
    }

    // Returns the number of boost ticks remaining.

    public int getBoostTicks() {
        return boostTicks;
    }

    // Simulates the action of placing a tower. A corresponding error message is printed depending on what criteria is not met for a specific tower to be placed. Returns true and subtracts gold if placing is successful, otherwise false.

    public boolean placeTower(int row, int col, int cost, String type) {
        int maxRow = 0, maxCol = 0;
        for (int[] waypoint : path) {
            maxRow = Math.max(maxRow, waypoint[0]);
            maxCol = Math.max(maxCol, waypoint[1]);
        }
        if (row < 0 || row > maxRow || col < 0 || col > maxCol) {
            System.out.println("You cannot place a tower there.");
            return false;
        }
        if (gold < cost) {
            System.out.println("You do not have enough gold at this time.");
            return false;
        }
        if (!type.equals("normal") && !type.equals("armored") && !type.equals("camo")) {
            System.out.println("You did not enter a valid tower type.");
            return false;
        }
        for (int[] waypoint : path) {
            if (waypoint[0] == row && waypoint[1] == col) {
                System.out.println("You cannot place a tower on the enemy path.");
                return false;
            }
        }
        for (int i = 0; i < towers.size(); i++) {
            Tower t = towers.get(i);
            if (t.getRow() == row && t.getCol() == col) {
                System.out.println("There is already a tower located at the specified location.");
                return false;
            }
        }
        towers.add(new Tower(row, col, cost, type));
        gold -= cost;
        return true;
    }

    // Simulates the action of selling a tower. If the index inputted is not found, an error message will be displayed. Otherwise, the user is reimbursed with gold from selling the tower.

    public boolean sellTower(int index) {
        if (index < 0 || index >= towers.size()) {
            System.out.println("No tower found at the specified index.");
            return false;
        }
        Tower t = towers.remove(index);
        gold += t.getCost() * t.getLevel();
        return true;
    }

    // Simulates the action of upgrading a tower. If the action is not successful, a corresponding error message will be displayed and the method will return false. Otherwise, it will subtract gold from the user and return true.

    public boolean upgradeTower(int index) {
        if (index >= towers.size() || index < 0) {
            System.out.println("No tower found at the specified index.");
            return false;
        }
        // Tower upgrade cost is equivalent to its level multiplied by the original cost (20).
        int upgradeCost = towers.get(index).getLevel() * towerCost;
        if (gold < upgradeCost) {
            System.out.println("You currently do not have enough gold to upgrade this tower.");
            return false;
        }
        Tower t = towers.get(index);
        if (gold >= upgradeCost) {
            gold -= upgradeCost;
            t.upgrade();
            return true;
        }
        return false;
    }

    // Advances the game by one turn: spawns an enemy, lets towers attack, moves enemies, and applies damage and rewards.

    public void tick() {
        ticks++;
        // Add new enemies from the waveQueue
        if (!waveQueue.isEmpty()) {
            Enemy next = waveQueue.poll();
            next.addHp(ticks / 5 * 2);
            enemies.add(next);
        }
        // Simulate towers looking for enemies to target and hit
        int multiplier = (boostTicks > 0) ? 2 : 1;
        for (Tower t : towers) {
            for (Enemy e : enemies) {
                // Get the waypoint representing the current position of the Enemy
                int[] pos = path.get(e.getStep());
                if (t.canHit(e) && t.inRange(pos[0], pos[1])) {
                    e.takeDamage(t.getDamage() * multiplier);
                    break;
                }
            }
        }
        // Simulate enemies advancing on the path towards the end
        for (int i = enemies.size() - 1; i > -1; i--) {
            Enemy e = enemies.get(i);
            if (e.isDead()) {
                enemies.remove(i);
                gold += 5;
            }
            else {
                e.advance();
                if (e.getStep() >= path.size()) {
                    health -= e.getHp();
                    enemies.remove(i);
                }
            }
        }
        if (boostTicks > 0) {
            boostTicks--;
        }
    }

    // A win happens once all enemies are eliminated and the user's health is above 0. Returns true if the criteria is met, otherwise false.

    public boolean isWon() {
        return health > 0 && waveQueue.isEmpty() && enemies.isEmpty();
    }

    // A loss occurs when the user's health falls to 0 or below. Returns true if this is the case, otherwise false.

    public boolean isLost() {
        return health <= 0;
    }

    // Prints the map of the grid, including the enemy path, alive enemies on the field, placed towers, and empty cells.

    public void printMap() {
        int maxRow = 0, maxCol = 0;
        // Use a for loop to figure out the highest index for the row and column based on the waypoint path, and use the maxRow and maxCol to allocate enough space in the grid.
        for (int[] waypoint : path) {
            maxRow = Math.max(maxRow, waypoint[0]);
            maxCol = Math.max(maxCol, waypoint[1]);
        }
        char[][] grid = new char[maxRow + 1][maxCol + 1];
        for (char[] row : grid) {
            // Initially fill the grid with rows of dots.
            Arrays.fill(row, '.');
        }
        for (int[] waypoint : path) {
            grid[waypoint[0]][waypoint[1]] = '*';
        }
        int[] start = path.get(0);
        int[] end = path.get(path.size() - 1);
        grid[start[0]][start[1]] = 'S';
        grid[end[0]][end[1]] = 'E';
        for (Tower t : towers) {
            grid[t.getRow()][t.getCol()] = 't';
        }
        for (Enemy e : enemies) {
            // Any cell that is the current position of an enemy should be filled with the lettter "e".
            int[] pos = path.get(e.getStep());
            grid[pos[0]][pos[1]] = 'e';
        }
        for (char[] row : grid) {
            for (char c : row) {
                System.out.print(c + " ");
            }
            System.out.println();
        }

        System.out.println("Turn: " + ticks + " | " + "Health: " + health + " | " + "Gold: " + gold);
        System.out.println("Enemies currently alive: " + enemies.size());
    }

    // Simulates the user purchasing a boost that increases global tower damage for 5 ticks. If the user does not have enough gold or a boost is still active, the action will fail and return false. Otherwise, it will return true and subtract gold.

    public boolean purchaseBoost() {
        if (gold < 30) {
            System.out.println("You currently do not have enough gold to purchase a boost.");
            return false;
        }
        if (boostTicks > 0) {
            System.out.println("You may not purchase a boost at this time, since a boost is still active.");
            return false;
        }
        gold -= 30;
        boostTicks = 5;
        System.out.println("A boost has been successfully activated for 5 ticks.");
        return true;
    }

}
