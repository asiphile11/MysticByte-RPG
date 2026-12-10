package za.eduvos.mysticbyte.rpg;

/**
 * Slime is weak when its HP is divisible by 3.
 */
public class SlimeEnemy extends Enemy {
    public SlimeEnemy(int hp) {
        super("Slime", hp);
    }

    @Override
    public boolean isWeakAtCurrentHp() {
        return getHp() % 3 == 0;
    }
}
