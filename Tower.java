public class Tower {

    private int row;
    private int col;
    private int damage;
    private int range;
    private int level = 1;
    private int cost;
    private String type;

    public Tower(int row, int col, int cost, String type) {
        this.row = row;
        this.col = col;
        this.cost = cost;
        this.type = type;
        this.damage = 2;
        this.range = 2;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public int getDamage() {
        return damage;
    }

    public int getRange() {
        return range;
    }

    public int getLevel() {
        return level;
    }

    public int getCost() {
        return cost;
    }

    public String getType() {
        return type;
    }

    public void upgrade() {
        level++;
        damage++;
        range++;
    }

    public boolean inRange(int row, int col) {
        return Math.abs(row - this.row) <= range && Math.abs(col - this.col) <= range;
    }

    public boolean canHit(Enemy e) {
        return type.equals(e.getType());
    }

}

