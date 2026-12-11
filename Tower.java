// Represents a tower on the grid that attacks enemies of its own type within range.

public class Tower {

    private int row;
    private int col;
    private int damage;
    private int range;
    private int level = 1;
    private int cost;
    private String type;

    // Constructor to initialize a new tower.

    public Tower(int row, int col, int cost, String type) {
        this.row = row;
        this.col = col;
        this.cost = cost;
        this.type = type;
        this.damage = 2;
        this.range = 2;
    }

    // Retrieves the row number that the tower is placed on.

    public int getRow() {
        return row;
    }

    // Retrieves the column number that the tower is placed on.

    public int getCol() {
        return col;
    }

    // Retrieves the amount of damage that the towers does.

    public int getDamage() {
        return damage;
    }

    // Retrieves the current level of the tower.

    public int getLevel() {
        return level;
    }

    // Retrieves the cost of the tower.

    public int getCost() {
        return cost;
    }

    // Retrieves the type of tower (dictates what enemies it can hit).

    public String getType() {
        return type;
    }

    // Mimics a tower upgrade, increasing the level, damage, and range by 1.

    public void upgrade() {
        level++;
        damage++;
        range++;
    }

    // Returns a boolean representing if the tower has the range to hit a specific enemy based on its proximity to the tower.

    public boolean inRange(int row, int col) {
        return Math.abs(row - this.row) <= range && Math.abs(col - this.col) <= range;
    }

    // Returns a boolean representing if the tower can hit an enemy based on if it's the same type.

    public boolean canHit(Enemy e) {
        return type.equals(e.getType());
    }

}

