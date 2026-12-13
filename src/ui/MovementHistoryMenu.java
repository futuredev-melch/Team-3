
package ui;

import java.util.List;
import java.util.Scanner;

import classes.MovementRecord;
import services.MovementHistoryService;

public class MovementHistoryMenu {

    private final Scanner scanner;
    private final MovementHistoryService service;

    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";

    public MovementHistoryMenu(
            Scanner scanner,
            MovementHistoryService service) {

        this.scanner = scanner;
        this.service = service;
    }

    public void display() {

        boolean back = false;

        while (!back) {

            System.out.println();
            System.out.println(GREEN
                    + "--------------------------------------------------");
            System.out.println("|                 MOVEMENT HISTORY                  |");
            System.out.println("--------------------------------------------------"
                    + RESET);

            System.out.println("  [01] Add Movement Record");
            System.out.println("  [02] View All Movement Records");
            System.out.println("  [03] Search by Household ID");
            System.out.println("  [04] Search by Movement ID");
            System.out.println("  [05] Remove Movement Record");
            System.out.println("  [06] View Total Records");
            System.out.println("  [07] Sort Movement History by Date");

            System.out.println();
            System.out.println(GREEN
                    + "--------------------------------------------------");
            System.out.println("  [00] Return to Main Menu");
            System.out.println("--------------------------------------------------"
                    + RESET);

            int choice = readInt("Select an option: ");

            switch (choice) {

                case 1:
                    addMovementRecord();
                    break;

                case 2:
                    service.displayAll();
                    pause();
                    break;

                case 3:
                    String householdId =
                            readText("Enter Household ID: ");

                    service.displayByHouseholdId(householdId);
                    pause();
                    break;

                case 4:
                    String movementId =
                            readText("Enter Movement ID: ");

                    MovementRecord found =
                            service.findByMovementId(movementId);

                    if (found != null) {
                        System.out.println("\nRecord found:");
                        System.out.println(found);
                    } else {
                        System.out.println(
                                RED + "Movement record not found." + RESET);
                    }

                    pause();
                    break;

                case 5:
                    String removeId =
                            readText("Enter Movement ID to remove: ");

                    if (service.removeMovement(removeId)) {
                        System.out.println(
                                GREEN + "Record removed successfully." + RESET);
                    } else {
                        System.out.println(
                                RED + "Movement record not found." + RESET);
                    }

                    pause();
                    break;

                case 6:
                    System.out.println(
                            "Total movement records: "
                                    + service.getTotalRecords());
                    pause();
                    break;

                    case 7:
    displaySortedMovementHistory();
    break;
                case 0:
                    back = true;
                    break;

                default:
                    System.out.println(
                            RED + "Invalid option. Please try again." + RESET);
                    pause();
            }
        }
    }

    private void displaySortedMovementHistory() {

    System.out.println("\n--- CHRONOLOGICAL MOVEMENT HISTORY ---");
    System.out.println("Sorting Algorithm: Insertion Sort");
    System.out.println("Order: Oldest to Newest");

    List<MovementRecord> sorted =
            service.getMovementsSortedByDate();

    if (sorted.isEmpty()) {
        System.out.println("\nNo movement records found.");
    } else {

        for (MovementRecord record : sorted) {
            System.out.println();
            System.out.println(record);
            System.out.println("------------------------------------------");
        }
    }

    pause();
}
    private void addMovementRecord() {

        System.out.println("\n--- ADD MOVEMENT RECORD ---");

        String movementId = readText("Enter Movement ID: ");
        String householdId = readText("Enter Household ID: ");
        String fromLocation = readText("Enter Origin Location: ");
        String toLocation = readText("Enter Destination Location: ");
        String status = readText("Enter Movement Status: ");

        try {

            MovementRecord record = new MovementRecord(
                    movementId,
                    householdId,
                    fromLocation,
                    toLocation,
                    status
            );

            if (service.addMovement(record)) {
                System.out.println(
                        GREEN + "Movement record added successfully!" + RESET);
            } else {
                System.out.println(
                        RED + "Duplicate movement ID. Record not added." + RESET);
            }

        } catch (IllegalArgumentException e) {
            System.out.println(
                    RED + "Unable to add record: " + e.getMessage() + RESET);
        }

        pause();
    }

    private int readInt(String prompt) {

        while (true) {

            System.out.print(GREEN + prompt + RESET);

            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(
                        RED + "Please enter a valid number." + RESET);
            }
        }
    }

    private String readText(String prompt) {

        while (true) {

            System.out.print(GREEN + prompt + RESET);

            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println(
                    RED + "Input cannot be empty." + RESET);
        }
    }

    private void pause() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
}
