import java.io.File;
import java.awt.Desktop;
import java.io.IOException;

public class GameInstructions {

    public void showInstructions() {

        System.out.println("\n====== GAME INSTRUCTIONS ======");

        System.out.println("\nYou are trapped inside a mysterious castle.");

        System.out.println("\nExplore four rooms and collect four keys.");

        System.out.println("\nYou can visit the rooms in any order.");

        System.out.println("\nEach completed room gives you 100 XP");

        System.out.println("\nEvery level-up increases max HP by 20");

        System.out.println("\nYou also recover 10 current HP");

        System.out.println("\nWrong puzzle answers cost 20 HP.");

        System.out.println("\nCompleted rooms cannot give rewards twice.");

        System.out.println("\nCollect all four keys and unlock the exit.");

        System.out.println("\nIf your health reaches zero, you lose.");
    }

    public void openInstructionsPDF() {

        File file = new File("TheForgottenCastle/Docs/GameInstructions.pdf");

        if (file.exists()) {
            System.out.println("PDF Found!");
        } else {
            System.out.println("PDF not found!!");
            return;
        }
        try {
            if (Desktop.isDesktopSupported()) {

                Desktop.getDesktop().open(file);

                System.out.println("Opening game instructions...");

            } else {
                System.out.println("Desktop is not supported!");
            }
        } catch (IOException e) {

            System.out.println("Could not open the PDF!");
        }
    }

}