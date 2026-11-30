import java.util.ArrayList;
import java.util.Scanner;

public class RoomManager {

    private final ArrayList<Room> rooms = new ArrayList<>();

    public RoomManager() {
        createRooms();
    }

    private void createRooms() {

        rooms.add(new Room("The Ancient Library",
                "A message is carved into a book.",
                new PuzzleChallenge(
                        "What has many keys but cannot open a lock?",
                        "Piano"),
                KeyType.BRONZE
        ));

        rooms.add(new Room(
                "The Experiment Chamber",
                "A machine displays a sequence.",
                new PuzzleChallenge(
                        "Find the next number: 3, 6, 12, 24, ?",
                        "48"),
                KeyType.SILVER
        ));

        rooms.add(new Room(
                "The Dungeon",
                "A Goblin guards the key.",
                new GoblinChallenge(),
                KeyType.EMERALD
        ));

        rooms.add(new Room(
                "The Treasure Vault",
                "A chest needs a three-digit code.",
                new PuzzleChallenge(
                        "First digit: 2+5. Second digit: 3*1. Third digit: 18-9",
                        "739"),
                KeyType.GOLDEN
        ));
    }

    public void showRooms() {

        System.out.println("\n====== CHOOSE A ROOM ======");

        for (int i = 0; i < rooms.size(); i++) {

            Room room = rooms.get(i);

            System.out.println((i + 1) + ". "
                    + room.getName()
                    + (room.isCompleted()
                    ? " [Completed]" : " [Available]"));
        }

        System.out.println("0. Return to hall");
    }

    public int getRoomCount() {
        return rooms.size();
    }

    public void enterRoom(int choice, Player player, Scanner scanner) {

        if (choice < 1 || choice > rooms.size()) {

            System.out.println("Invalid room number.");
            return;
        }

        rooms.get(choice - 1).enter(player, scanner);
    }
}
