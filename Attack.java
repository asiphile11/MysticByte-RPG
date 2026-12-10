package za.eduvos.mysticbyte.rpg;

/**
 * Represents an attack option.
 */
public class Attack {
    private final String name;
    private final int type;
    private final int power;

    public Attack(String name, int type, int power) {
        this.name = name;
        this.type = type;
        this.power = power;
    }

    public String getName() { return name; }
    public int getType() { return type; }
    public int getPower() { return power; }
}
