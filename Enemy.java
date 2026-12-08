public class Enemy {

    private int hp;
    private int step = 0;
    private String type;

    public Enemy(int hp, String type) {
        this.hp = hp;
        this.type = type;
    }

    public int getHp() {
        return hp;
    }

    public int getStep() {
        return step;
    }

    public String getType() {
        return type;
    }

    public void takeDamage(int damage) {
        hp -= damage;
    }

    public void addHp(int hp) {
        this.hp += hp;
    }

    public boolean isDead() {
        return hp <= 0;
    }

    public void advance() {
        step++;
    }

}
