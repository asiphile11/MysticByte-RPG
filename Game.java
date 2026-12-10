package za.eduvos.mysticbyte.rpg;

import java.util.*;

/**
 * Console game: MysticByte RPG.
 */
public class Game {

    private static final int PLAYER_STARTING_HP = 20;
    private static final int ENEMY_MIN_HP = 12;
    private static final int ENEMY_MAX_HP = 20;
    private static final String SCORE_FILE = "scores.txt";

    public static void main(String[] args) {
        new Game().run();
    }

    private void run() {
        Scanner sc = new Scanner(System.in);
        Random rng = new Random();
        ScoreStore store = new ScoreStore(SCORE_FILE);

        String playerName = promptValidName(sc);
        Player player = new Player(playerName, PLAYER_STARTING_HP);

        store.lastScoreFor(playerName).ifPresent(last ->
            System.out.println("Welcome back, " + playerName + "! Your last saved score was: " + last)
        );

        Enemy enemy = randomEnemy(rng);
        System.out.println("A wild " + enemy.getName() + " appears with " + enemy.getHp() + " HP!\n");

        List<Attack> attacks = buildAttacks();

        // Game loop
        while (player.isAlive() && enemy.isAlive()) {
            System.out.println("Player HP: " + player.getHp() + " | Score: " + player.getScore());
            System.out.println(enemy.getName() + " HP: " + enemy.getHp());
            System.out.println("Choose your attack:");
            for (int i = 0; i < attacks.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + attacks.get(i).getName());
            }

            int choice = promptChoice(sc, 1, attacks.size());
            Attack atk = attacks.get(choice - 1);

            boolean effective = isAttackEffective(atk.getType(), enemy.getHp());
            int damage = effective ? atk.getPower() : 0;

            if (effective) {
                enemy.takeDamage(damage);
                player.addScore(damage);
                System.out.println("You used " + atk.getName() + "! It was effective. Dealt " + damage + " damage.");
            } else {
                System.out.println("You used " + atk.getName() + ". It was not effective.");
            }

            if (!enemy.isAlive()) {
                System.out.println("\n>>> You defeated the " + enemy.getName() + "! YOU WIN! <<<");
                break;
            }

            // Enemy turn
            int enemyDmg = enemy.counterAttackDamage(rng);
            player.takeDamage(enemyDmg);
            System.out.println("The " + enemy.getName() + " counterattacks for " + enemyDmg + " damage!");
            if (!player.isAlive()) {
                System.out.println("\n>>> You were defeated. GAME OVER. <<<");
            }
            System.out.println();
        }

        // Save score at the end
        System.out.println("Final Score for " + player.getName() + ": " + player.getScore());
        new ScoreStore(SCORE_FILE).appendScore(player.getName(), player.getScore());
        System.out.println("Your score has been saved to '" + SCORE_FILE + "'.");
    }

    private static List<Attack> buildAttacks() {
        List<Attack> list = new ArrayList<>();
        list.add(new Attack("Basic Strike (always effective)", AttackType.BASIC, 4));
        list.add(new Attack("Prime Strike (effective if enemy HP is prime)", AttackType.PRIME, 6));
        list.add(new Attack("Modulus Strike (effective if enemy HP % 3 == 0)", AttackType.MODULUS, 5));
        return list;
    }

    private Enemy randomEnemy(Random rng) {
        boolean slime = rng.nextBoolean();
        int hp = rng.nextInt(ENEMY_MAX_HP - ENEMY_MIN_HP + 1) + ENEMY_MIN_HP; // inclusive range
        return slime ? new SlimeEnemy(hp) : new GoblinEnemy(hp);
    }

    private String promptValidName(Scanner sc) {
        while (true) {
            System.out.print("Enter your name (letters only): ");
            String input = sc.nextLine().trim();
            if (input.matches("[A-Za-z]+")) {
                return input;
            }
            System.out.println("Invalid name. Please use letters only.\n");
        }
    }

    private int promptChoice(Scanner sc, int min, int max) {
        while (true) {
            System.out.print("Your choice [" + min + "-" + max + "]: ");
            try {
                int val = Integer.parseInt(sc.nextLine().trim());
                if (val >= min && val <= max) return val;
                System.out.println("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException ex) {
                System.out.println("Invalid input. Please enter a numeric option.");
            }
        }
    }

    /** Utility: is n prime? */
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;
        int i = 5;
        while (i * i <= n) {
            if (n % i == 0 || n % (i + 2) == 0) return false;
            i += 6;
        }
        return true;
    }

    /**
     * Attack effectiveness per brief and sample:
     *  - Basic: always effective
     *  - Prime Strike: effective if enemy HP is prime
     *  - Modulus Strike: effective if enemy HP divisible by 3
     */
    private boolean isAttackEffective(int attackType, int enemyHp) {
        switch (attackType) {
            case AttackType.BASIC:
                return true;
            case AttackType.PRIME:
                return isPrime(enemyHp);
            case AttackType.MODULUS:
                return enemyHp % 3 == 0;
            default:
                return false;
        }
    }
}
