package za.eduvos.mysticbyte.rpg;

/**
 * Goblin is weak when its HP is a prime number.
 */
public class GoblinEnemy extends Enemy {
    public GoblinEnemy(int hp) {
        super("Goblin", hp);
    }

    @Override
    public boolean isWeakAtCurrentHp() {
        return Game.isPrime(getHp());
    }
}
