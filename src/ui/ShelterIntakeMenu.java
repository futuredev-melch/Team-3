
package ui;

import java.util.Scanner;
import classes.Household;
import services.ShelterIntakeService;

public class ShelterIntakeMenu {

    private static final String GREEN = "\u001B[32m";
    private static final String WHITE = "\u001B[37m";
    private static final String CYAN = "\u001B[36m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED = "\u001B[31m";
    private static final String RESET = "\u001B[0m";

    private final Scanner scanner;
    private final ShelterIntakeService intakeService;

    public ShelterIntakeMenu(
            Scanner scanner,
            ShelterIntakeService intakeService) {

        this.scanner = scanner;
        this.intakeService = intakeService;
    }

    public void display() {

        int choice;

        do {
            System.out.println(GREEN);
            System.out.println("----------------------------------------");
            System.out.println("|          SHELTER INTAKE QUEUE        |");
            System.out.println("----------------------------------------");
            System.out.println(RESET);

            System.out.println(WHITE + "[01] Add Household to Intake Queue");
            System.out.println("[02] Process Next Household (FIFO)");
            System.out.println("[03] View Shelter Intake Queue");
            System.out.println("[04] View Intake Queue Status");
            System.out.println("[05] View Households by Priority (Max Heap)");
            System.out.println(GREEN + "----------------------------------------");
            System.out.println(WHITE + "[00] Return to Shelter Management");
            System.out.println(GREEN + "----------------------------------------" + RESET);

            System.out.print(YELLOW + "\nEnter your choice: " + RESET);

            choice = readInt();

            switch (choice) {
                case 1:
                    addToIntakeQueue();
                    break;

                case 2:
                    processNextHousehold();
                    break;

                case 3:
                    System.out.println(CYAN + "\nSHELTER INTAKE QUEUE" + RESET);
                    intakeService.displayIntakeQueue();
                    pause();
                    break;

                case 4:
                    displayIntakeQueueStatus();
                    break;

                case 5:
                    System.out.println(
                            CYAN + "\nHOUSEHOLD PRIORITY RANKING" + RESET);

                    intakeService.displayHouseholdsByPriority();
                    pause();
                    break;

                case 0:
                    System.out.println(GREEN
                            + "\nReturning to Shelter Management..."
                            + RESET);
                    break;

                default:
                    System.out.println(RED + "\nInvalid choice." + RESET);
                    pause();
            }

        } while (choice != 0);
    }

    private void addToIntakeQueue() {

        System.out.println(CYAN + "\nADD HOUSEHOLD TO INTAKE QUEUE" + RESET);

        System.out.print("Household ID: ");
        String householdId = scanner.nextLine().trim();

        if (intakeService.enqueueHousehold(householdId)) {
            System.out.println(GREEN
                    + "\nHousehold successfully added to intake queue."
                    + RESET);
            System.out.println("Current Queue Size: "
                    + intakeService.getQueueSize());
        } else {
            System.out.println(RED
                    + "\nUnable to add household."
                    + "\nCheck whether the household exists, is already queued, "
                    + "or the queue is full."
                    + RESET);
        }

        pause();
    }

    private void processNextHousehold() {

        System.out.println(CYAN + "\nPROCESS NEXT HOUSEHOLD (FIFO)" + RESET);

        Household household = intakeService.processNextHousehold();

        if (household == null) {
            System.out.println(RED
                    + "\nNo households are waiting for intake."
                    + RESET);
        } else {
            System.out.println(GREEN
                    + "\nNext household processed successfully."
                    + RESET);
            System.out.println(household);
            System.out.println("\nRemaining Queue Size: "
                    + intakeService.getQueueSize());
        }

        pause();
    }

    private void displayIntakeQueueStatus() {

        System.out.println(CYAN + "\nSHELTER INTAKE QUEUE STATUS" + RESET);

        System.out.println("Current Queue Size: "
                + intakeService.getQueueSize());

        System.out.println("Maximum Capacity: "
                + intakeService.getQueueCapacity());

        System.out.println("Available Queue Slots: "
                + (intakeService.getQueueCapacity()
                - intakeService.getQueueSize()));

        String status = intakeService.isEmpty()
                ? "Empty"
                : intakeService.isFull()
                ? "Full"
                : "Waiting for Processing";

        System.out.println("Queue Status: " + status);

        pause();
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

        System.out.print(WHITE + "\nPress Enter to continue..." + RESET);
        scanner.nextLine();
    }
}
