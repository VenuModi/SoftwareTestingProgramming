import java.sql.SQLOutput;
import java.util.Random;
import java.util.Scanner;

public class GoblinChallenge implements Challenge{

    private final Random random = new Random();

    @Override
    public boolean play(Player player, Scanner scanner) {

        int goblinHealth = 80;

        boolean playerTurn = random.nextBoolean();

        System.out.println("\n===== THE DUNGEON =====");
        System.out.println("A Goblin blocks your path!");

        if (playerTurn) {
            System.out.println("You attack first!");
        } else {
            System.out.println("The Goblin attacks first!!");
        }

        while (player.isAlive() && goblinHealth > 0) {

            System.out.println("\nYour HP: " + goblinHealth);

            if (playerTurn) {

                System.out.println("\n----- YOUR TURN -----");

                System.out.println("1. Attack");
                System.out.println("0. Return to hall");

                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":

                        int playerDamage = calculateDamage();

                        goblinHealth = Math.max(0, goblinHealth - playerDamage);

                        System.out.println("You deal " + playerDamage + " damage!");

                        playerTurn = false;

                        break;

                    case "0":
                        return false;

                    default:
                        System.out.println("Invalid choice. Try again!!");
                }
            } else {

                System.out.println("\n----- GOBLIN'S TURN -----");

                int goblinDamage = calculateDamage();

                System.out.println("The Goblin attacked you for " + goblinDamage + " damage");

                player.takeDamage(goblinDamage);

                playerTurn = true;
            }

        }
        if (goblinHealth == 0) {

            System.out.println("\nYou defeated the Goblin!");

            return true;
        }
        System.out.println("\nThe Goblin defeated you!");

        return false;
    }

    private int calculateDamage() {

        return random.nextInt(21) + 10;
    }
}
