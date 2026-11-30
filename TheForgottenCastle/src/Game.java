import java.util.ArrayList;
import java.util.Scanner;

public class Game {

    private final Scanner scanner = new Scanner(System.in);

    private final RoomManager roomManager = new RoomManager();

    private final Menu menu = new Menu();

    private final ExitDoor exitDoor = new ExitDoor();

    private final GameInstructions instructions = new GameInstructions();

    private Player player;

    public void start() {

        System.out.println("====== THE FORGOTTEN CASTLE ======");

        instructions.showInstructions();

        createCharacter();

        boolean won = false;
        boolean quit = false;

        while (player.isAlive() && !won && !quit) {

            menu.showMainMenu(player);

            int choice = menu.readChoice(scanner, 0, 5);

            switch (choice) {

                case 1:
                    exploreRoom();
                    break;

                case 2:
                    player.showCharacterSheet();
                    break;

                case 3:
                    instructions.showInstructions();
                    break;

                case 4:
                    won = exitDoor.approach(player);
                    break;

                case 5:
                    instructions.openInstructionsPDF();
                    break;

                case 0:
                    quit = true;
                    break;
            }
        }

        showResult(won);

        scanner.close();
    }

    private void createCharacter() {

        String name;

        do {
            System.out.println("\nEnter your character's name:");

            name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Name cannot be blank!!");
            }
        }while (name.isEmpty());
        player = new Player(name);

        System.out.println("Welcome, " + name + "! to the Adventure Quest");
    }

    private void exploreRoom() {

        roomManager.showRooms();

        int choice = menu.readChoice(scanner, 0, roomManager.getRoomCount());

        if (choice != 0) {

            roomManager.enterRoom(choice, player, scanner);
        }
    }

    private void showResult(boolean won) {

        if (won) {
            System.out.println("YOU WIN!! You escaped the castle!");
        } else if (!player.isAlive()) {

            System.out.println("GAME OVER!! Your health has reached 0.");

        } else {
            System.out.println("You quit the game.");
        }
        player.showStatistics();
    }

}
