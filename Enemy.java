package za.eduvos.mysticbyte.rpg;

import java.util.Random;

/**
 * Abstract enemy with shared behaviour.
 */
public abstract class Enemy {
    private final String name;
    private int hp;

    protected Enemy(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public String getName() { return name; }
    public int getHp() { return hp; }

    public void takeDamage(int amount) { hp = Math.max(0, hp - amount); }
    public boolean isAlive() { return hp > 0; }

    /**
     * Each enemy defines when it is weak based on its current HP.
     */
    public abstract boolean isWeakAtCurrentHp();

    /**
     * Random counterattack damage in the range 3..6 inclusive.
     */
    public int counterAttackDamage(Random rng) {
        return rng.nextInt(4) + 3; // 3 to 6
    }
}
