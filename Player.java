package za.eduvos.mysticbyte.rpg;

/**
 * Player data model.
 */
public class Player {
    private final String name;
    private int hp;
    private int score;

    public Player(String name, int startingHp) {
        this.name = name;
        this.hp = startingHp;
        this.score = 0;
    }

    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getScore() { return score; }

    public void addScore(int amount) { score += amount; }
    public void takeDamage(int amount) { hp = Math.max(0, hp - amount); }
    public boolean isAlive() { return hp > 0; }
}
