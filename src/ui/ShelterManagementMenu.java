
package ui;

import java.util.Scanner;
import services.ShelterService;
import services.ShelterAssignmentService;
import services.ShelterIntakeService;

public class ShelterManagementMenu {

    private static final String GREEN = "\u001B[32m";
    private static final String WHITE = "\u001B[37m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED = "\u001B[31m";
    private static final String RESET = "\u001B[0m";

    private final Scanner scanner;
    private final ShelterMenu shelterMenu;
    private final ShelterIntakeMenu intakeMenu;

    public ShelterManagementMenu(
            Scanner scanner,
            ShelterService shelterService,
            ShelterAssignmentService assignmentService,
            ShelterIntakeService intakeService) {

        this.scanner = scanner;

        this.shelterMenu = new ShelterMenu(
                scanner,
                shelterService,
                assignmentService);

        this.intakeMenu = new ShelterIntakeMenu(
                scanner,
                intakeService);
    }

    public void display() {

        int choice;

        do {
            System.out.println(GREEN);
            System.out.println("----------------------------------------");
            System.out.println("|          SHELTER MANAGEMENT          |");
            System.out.println("----------------------------------------");
            System.out.println(RESET);

            System.out.println(WHITE
                    + "[01] Shelter and Assignment Management");
            System.out.println("[02] Shelter Intake Queue");

            System.out.println(GREEN
                    + "----------------------------------------");
            System.out.println(WHITE
                    + "[00] Return to Main Menu");
            System.out.println(GREEN
                    + "----------------------------------------"
                    + RESET);

            System.out.print(YELLOW + "\nEnter your choice: " + RESET);

            choice = readInt();

            switch (choice) {

                case 1:
                    shelterMenu.display();
                    break;

                case 2:
                    intakeMenu.display();
                    break;

                case 0:
                    System.out.println(GREEN
                            + "\nReturning to Main Menu..."
                            + RESET);
                    break;

                default:
                    System.out.println(RED
                            + "\nInvalid choice."
                            + RESET);
                    pause();
            }

        } while (choice != 0);
    }

    private int readInt() {

        while (!scanner.hasNextInt()) {
            System.out.print(RED
                    + "Invalid input. Enter an integer: "
                    + RESET);
            scanner.next();
        }

        int value = scanner.nextInt();
        scanner.nextLine();

        return value;
    }

    private void pause() {

        System.out.print(WHITE
                + "\nPress Enter to continue..."
                + RESET);
        scanner.nextLine();
    }
}
