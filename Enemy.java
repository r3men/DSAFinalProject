// Represents one enemy moving along the path, with HP, a step along a designated path, and a type.

public class Enemy {

    private int hp;
    private int step = 0;
    private String type;

    // Constructor to create a new enemy.

    public Enemy(int hp, String type) {
        this.hp = hp;
        this.type = type;
    }

    // Returns the current hp of the enemy.

    public int getHp() {
        return hp;
    }

    // Returns the current step of the enemy (how far it is along the path).

    public int getStep() {
        return step;
    }

    // Returns the type of the enemy.

    public String getType() {
        return type;
    }

    // Mimics the enemy taking damage from a tower, decreasing its health.

    public void takeDamage(int damage) {
        hp -= damage;
    }

    // Adds HP to the current enemy based on the number of ticks.

    public void addHp(int hp) {
        this.hp += hp;
    }

    // Returns a boolean if the enemy has 0 or less health.

    public boolean isDead() {
        return hp <= 0;
    }

    // Simulates the enemy moving farther along its intended path.

    public void advance() {
        step++;
    }

}
