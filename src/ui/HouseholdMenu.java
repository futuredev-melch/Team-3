
package ui;

import java.util.Scanner;

import classes.Household;
import services.HouseholdService;

public class HouseholdMenu {

    private final Scanner scanner;
    private final HouseholdService service;

    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";

    public HouseholdMenu(Scanner scanner, HouseholdService service) {
        this.scanner = scanner;
        this.service = service;
    }

    public void display() {

        boolean back = false;

        while (!back) {

            System.out.println();
            System.out.println(GREEN
                    + "--------------------------------------------------");
            System.out.println("|                HOUSEHOLD MANAGEMENT             |");
            System.out.println("--------------------------------------------------"
                    + RESET);

            System.out.println("  [01] Add Household");
            System.out.println("  [02] View All Households");
            System.out.println("  [03] Search Household by ID");
            System.out.println("  [04] Update Vulnerable Members");
            System.out.println("  [05] Remove Household");
            System.out.println("  [06] View Total Households");
            System.out.println("  [07] Household ID Management");
            System.out.println("  [08] Sort Households by Family Size");
            System.out.println("  [09] Sort Households by Vulnerable Members");

            System.out.println();
            System.out.println(GREEN
                    + "--------------------------------------------------");
            System.out.println("  [00] Return to Main Menu");
            System.out.println("--------------------------------------------------"
                    + RESET);

            int choice = readInt("Select an option: ");

            switch (choice) {

                case 1:
                    addHousehold();
                    break;

                case 2:
                    service.displayAll();
                    pause();
                    break;

                case 3:
                    searchHousehold();
                    break;

                case 4:
                    updateVulnerableMembers();
                    break;

                case 5:
                    removeHousehold();
                    break;

                case 6:
                    System.out.println(
                            "\nTotal households: "
                                    + service.getTotalHouseholds());
                    pause();
                    break;

                case 7:
                    HouseholdIDMenu householdIDMenu = new HouseholdIDMenu(scanner);
                    householdIDMenu.display();
                    break;

                case 8:
                    displayHouseholdsSortedByFamilySize();
                    break;
                case 9:
                    displayHouseholdsSortedByVulnerableMembers();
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

    private void displayHouseholdsSortedByFamilySize() {

        System.out.println("\n--- HOUSEHOLDS SORTED BY FAMILY SIZE ---");
        System.out.println("Sorting Algorithm: Bubble Sort");
        System.out.println("Order: Largest to Smallest");

        java.util.List<Household> sorted = service.getHouseholdsSortedByFamilySize();

        if (sorted.isEmpty()) {
            System.out.println("\nNo household records found.");
        } else {

            for (Household household : sorted) {
                System.out.println();
                System.out.println(household);
                System.out.println("------------------------------------------");
            }
        }

        pause();
    }

    private void displayHouseholdsSortedByVulnerableMembers() {

        System.out.println("\n--- HOUSEHOLDS SORTED BY VULNERABLE MEMBERS ---");
        System.out.println("Sorting Algorithm: Quick Sort");
        System.out.println("Order: Highest to Lowest");

        java.util.List<Household> sorted = service.getHouseholdsSortedByVulnerableMembers();

        if (sorted.isEmpty()) {
            System.out.println("\nNo household records found.");
        } else {

            for (Household household : sorted) {
                System.out.println();
                System.out.println(household);
                System.out.println("------------------------------------------");
            }
        }

        pause();
    }

    private void addHousehold() {

        System.out.println("\n--- ADD HOUSEHOLD ---");

        String householdId = readText("Enter Household ID: ");
        String barangay = readText("Enter Barangay: ");
        int familyMembers = readInt("Enter Number of Family Members: ");
        int vulnerableMembers = readInt("Enter Number of Vulnerable Members: ");
        String zoneCode = readText("Enter Fictional Zone Code: ");
        String dataStatus = readText("Enter Data Status: ");

        try {

            Household household = new Household(
                    householdId,
                    barangay,
                    familyMembers,
                    vulnerableMembers,
                    zoneCode,
                    dataStatus);

            if (service.addHousehold(household)) {
                System.out.println(
                        GREEN + "Household added successfully!" + RESET);
            } else {
                System.out.println(
                        RED + "Duplicate Household ID. Record not added." + RESET);
            }

        } catch (IllegalArgumentException e) {
            System.out.println(
                    RED + "Unable to add household: "
                            + e.getMessage() + RESET);
        }

        pause();
    }

    private void searchHousehold() {

        System.out.println("\n--- SEARCH HOUSEHOLD ---");

        String householdId = readText("Enter Household ID: ");

        Household household = service.findById(householdId);

        if (household != null) {
            System.out.println("\nHousehold found:");
            System.out.println(household);
        } else {
            System.out.println(
                    RED + "Household not found." + RESET);
        }

        pause();
    }

    private void updateVulnerableMembers() {

        System.out.println("\n--- UPDATE VULNERABLE MEMBERS ---");

        String householdId = readText("Enter Household ID: ");

        Household household = service.findById(householdId);

        if (household == null) {
            System.out.println(
                    RED + "Household not found." + RESET);
            pause();
            return;
        }

        System.out.println(
                "Current vulnerable members: "
                        + household.getVulnerableMembers());

        int newCount = readInt("Enter New Vulnerable Members Count: ");

        try {

            service.updateVulnerableMembers(householdId, newCount);

            System.out.println(
                    GREEN + "Household record updated successfully!" + RESET);

        } catch (IllegalArgumentException e) {
            System.out.println(
                    RED + "Unable to update record: "
                            + e.getMessage() + RESET);
        }

        pause();
    }

    private void removeHousehold() {

        System.out.println("\n--- REMOVE HOUSEHOLD ---");

        String householdId = readText("Enter Household ID to remove: ");

        if (service.removeHousehold(householdId)) {
            System.out.println(
                    GREEN + "Household removed successfully!" + RESET);
        } else {
            System.out.println(
                    RED + "Household not found." + RESET);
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
