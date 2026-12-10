MysticByte RPG (Console Java Game)
This project is a console-based role-playing game (RPG) written in Java. It was developed for the ITEJA0–33 Basic Java Programming module. The game lets a player battle a random enemy (Slime or Goblin) using logic-based attacks.
Game Rules
• Player starts with 20 HP.
• Enemy is randomly selected as either a Slime or Goblin with random HP between 12–20.
• Attacks:
   - Basic Strike: always effective.
   - Prime Strike: effective if enemy HP is a prime number.
   - Modulus Strike: effective if enemy HP is divisible by 3.
• If attack is effective, it reduces enemy HP and increases player score.
• Enemy counterattacks with random damage between 3–6 HP.
• Game ends when enemy HP reaches 0 (you win) or player HP reaches 0 (game over).
Score Saving
• After the game ends, your score is saved in a file called 'scores.txt'.
• Next time you play with the same name, the game shows your last score.
Files Included
Attack.java - Attack class with name, type, power.
AttackType.java - Constants defining attack types.
Player.java - Player data with HP and score.
Enemy.java - Abstract class for enemies.
SlimeEnemy.java - Slime enemy, weak when HP divisible by 3.
GoblinEnemy.java - Goblin enemy, weak when HP is prime.
ScoreStore.java - Handles saving and loading scores.
Game.java - Main class with game loop and logic.
Notes
• The project follows the assessment rubric and implements full OOP design.
• The code is clean, commented, and designed to run without warnings.
• Scores persist in a text file for continuity between play sessions.
