import java.util.Scanner;

public class Menu {

    public void showMainMenu(Player player) {

        System.out.println("\n====== THE CASTLE HALL ======");

        player.showStatistics();

        System.out.println("1. Explore a room");
        System.out.println("2. View character statistics");
        System.out.println("3. View game instructions");
        System.out.println("4. Approach exit door");
        System.out.println("5. Open Adventure guide in PDF");
        System.out.println("0. Quit");
    }

    public int readChoice(Scanner scanner, int min, int max) {

        while (true) {

            System.out.println("Enter your choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                if (choice >= min && choice <= max) {
                    return choice;
                }

                System.out.println("Invalid choice");
            } catch (NumberFormatException e) {

                System.out.println("Please enter a number.");
            }
        }
    }
}
