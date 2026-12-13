package ui;

import java.util.List;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;
import algorithms.SequentialSearch;
import algorithms.BinarySearch;

import classes.Shelter;
import classes.ShelterAssignment;
import services.ShelterService;
import services.ShelterAssignmentService;

public class ShelterMenu {

    private static final String GREEN = "\u001B[32m";
    private static final String WHITE = "\u001B[37m";
    private static final String CYAN = "\u001B[36m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED = "\u001B[31m";
    private static final String RESET = "\u001B[0m";

    private final Scanner scanner;
    private final ShelterService shelterService;
    private final ShelterAssignmentService assignmentService;

    public ShelterMenu(
            Scanner scanner,
            ShelterService shelterService,
            ShelterAssignmentService assignmentService) {

        this.scanner = scanner;
        this.shelterService = shelterService;
        this.assignmentService = assignmentService;
    }

    public void display() {

        int choice;

        do {
            printHeader();

            System.out.println(CYAN + "\n                 SHELTER MANAGEMENT" + RESET);

            System.out.println(WHITE + "  [01] Add Shelter");
            System.out.println("  [02] View All Shelters");
            System.out.println("  [03] Search Shelter");
            System.out.println("  [04] Update Shelter Availability");
            System.out.println("  [05] Remove Shelter");
            System.out.println("  [06] Add Shelter Assignment");
            System.out.println("  [07] View Active Assignments");
            System.out.println("  [08] Reverse Latest Assignment");
            System.out.println("  [09] View Assignment Stack");
            System.out.println("  [10] Sort Shelters by Current Occupancy (Selection Sort)");
            System.out.println("  [11] Sort Shelters by Available Capacity (Merge Sort)");
            System.out.println("  [12] Search Shelter by ID (Sequential Search)");
            System.out.println("  [13] Search Shelter by ID (Iterative Binary Search)");
            System.out.println("  [14] Search Shelter by ID (Recursive Binary Search)" + RESET);

            System.out.println(GREEN);
            System.out.println("------------------------------------------------");
            System.out.println(WHITE + "  [00] Return to Shelter Management");
            System.out.println(GREEN + "------------------------------------------------" + RESET);

            System.out.print(YELLOW + "\n  Enter your choice: " + RESET);

            choice = readInt();

            switch (choice) {

                case 1:
                    addShelter();
                    break;

                case 2:
                    shelterService.displayAllShelters();
                    pause();
                    break;

                case 3:
                    searchShelter();
                    break;

                case 4:
                    updateAvailability();
                    break;

                case 5:
                    removeShelter();
                    break;

                case 6:
                    addShelterAssignment();
                    break;

                case 7:
                    assignmentService.displayActiveAssignments();
                    pause();
                    break;

                case 8:
                    reverseLatestAssignment();
                    break;

                case 9:
                    assignmentService.displayAssignmentStack();
                    pause();
                    break;

                case 10:
                    displaySheltersSortedByOccupancy();
                    break;

                case 11:
                    displaySheltersSortedByCapacity();
                    break;
                case 12:
                    searchShelterSequential();
                    break;
                case 13:
                    searchShelterBinaryIterative();
                    break;
                case 14:
                    searchShelterBinaryRecursive();
                    break;
                case 0:
                    System.out.println(GREEN + "\nReturning to Main Menu..." + RESET);
                    break;

                default:
                    System.out.println(RED + "\nInvalid choice." + RESET);
                    pause();
            }

        } while (choice != 0);
    }

    private void searchShelterSequential() {
        System.out.println(CYAN + "\nSEARCH SHELTER - SEQUENTIAL SEARCH" + RESET);
        System.out.print("Enter Shelter ID: ");

        String shelterId = scanner.nextLine().trim();

        List<Shelter> shelters = shelterService.getAllShelters();
        Shelter[] shelterArray = shelters.toArray(new Shelter[0]);

        int index = SequentialSearch.searchShelter(shelterArray, shelterId);

        displayShelterSearchResult(shelterArray, index);
    }

    private void searchShelterBinaryIterative() {
        System.out.println(CYAN + "\nSEARCH SHELTER - ITERATIVE BINARY SEARCH" + RESET);
        System.out.print("Enter Shelter ID: ");

        String shelterId = scanner.nextLine().trim();

        List<Shelter> shelters = shelterService.getAllShelters();
        Shelter[] shelterArray = shelters.toArray(new Shelter[0]);

        Arrays.sort(shelterArray, Comparator.comparing(
                Shelter::getShelterId,
                String.CASE_INSENSITIVE_ORDER));

        int index = BinarySearch.searchShelter(shelterArray, shelterId);

        displayShelterSearchResult(shelterArray, index);
    }

    private void searchShelterBinaryRecursive() {
        System.out.println(CYAN + "\nSEARCH SHELTER - RECURSIVE BINARY SEARCH" + RESET);
        System.out.print("Enter Shelter ID: ");

        String shelterId = scanner.nextLine().trim();

        List<Shelter> shelters = shelterService.getAllShelters();
        Shelter[] shelterArray = shelters.toArray(new Shelter[0]);

        Arrays.sort(shelterArray, Comparator.comparing(
                Shelter::getShelterId,
                String.CASE_INSENSITIVE_ORDER));

        int index = BinarySearch.searchShelterRecursive(shelterArray, shelterId);

        displayShelterSearchResult(shelterArray, index);
    }

    private void displayShelterSearchResult(Shelter[] shelters, int index) {
        if (index >= 0) {
            System.out.println(GREEN + "\nShelter found!" + RESET);
            System.out.println(shelters[index]);
        } else {
            System.out.println(RED + "\nShelter not found." + RESET);
        }

        pause();
    }

    // Display shelters sorted by current occupancy
    private void displaySheltersSortedByOccupancy() {

        System.out.println(CYAN
                + "\nSHELTERS SORTED BY CURRENT OCCUPANCY"
                + RESET);

        System.out.println("Sorting Algorithm: Selection Sort");
        System.out.println("Order: Lowest to Highest");

        List<Shelter> sorted = shelterService.getSheltersSortedByOccupancy();

        if (sorted.isEmpty()) {
            System.out.println(RED
                    + "\nNo shelter records found."
                    + RESET);
        } else {

            for (Shelter shelter : sorted) {
                System.out.println();
                System.out.println(shelter);
                System.out.println("----------------------------------------");
            }
        }

        pause();
    }

    // Display shelters sorted by available capacity
    private void displaySheltersSortedByCapacity() {

        System.out.println(CYAN
                + "\nSHELTERS SORTED BY AVAILABLE CAPACITY"
                + RESET);

        System.out.println("Sorting Algorithm: Merge Sort");
        System.out.println("Order: Highest to Lowest");

        List<Shelter> sorted = shelterService.getSheltersSortedByCapacity();

        if (sorted.isEmpty()) {
            System.out.println(RED
                    + "\nNo shelter records found."
                    + RESET);
        } else {

            for (Shelter shelter : sorted) {
                System.out.println();
                System.out.println(shelter);
                System.out.println("----------------------------------------");
            }
        }

        pause();
    }

    private void addShelter() {

        System.out.println(CYAN + "\nADD NEW SHELTER" + RESET);

        System.out.print("Shelter ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Shelter Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Barangay: ");
        String barangay = scanner.nextLine().trim();

        Integer capacity = readOptionalInteger("Capacity (0 or greater, blank if unknown): ");
        Integer occupancy = readOptionalInteger("Current Occupancy (0 or greater, blank if unknown): ");

        System.out.print("Data Status: ");
        String status = scanner.nextLine().trim();

        System.out.print("Data Note (optional): ");
        String note = scanner.nextLine().trim();

        try {
            Shelter shelter = new Shelter(
                    id, name, barangay, capacity,
                    occupancy, status, note);

            if (shelterService.addShelter(shelter)) {
                System.out.println(GREEN + "\nShelter added successfully." + RESET);
            } else {
                System.out.println(RED + "\nShelter ID already exists." + RESET);
            }

        } catch (IllegalArgumentException e) {
            System.out.println(RED + "\nError: " + e.getMessage() + RESET);
        }

        pause();
    }

    private void searchShelter() {

        System.out.print("\nEnter Shelter ID: ");
        String id = scanner.nextLine().trim();

        Shelter shelter = shelterService.findShelter(id);

        if (shelter == null) {
            System.out.println(RED + "Shelter not found." + RESET);
        } else {
            System.out.println();
            System.out.println(shelter);
        }

        pause();
    }

    private void updateAvailability() {

        System.out.print("\nEnter Shelter ID: ");
        String id = scanner.nextLine().trim();

        Shelter shelter = shelterService.findShelter(id);

        if (shelter == null) {
            System.out.println(RED + "Shelter not found." + RESET);
            pause();
            return;
        }

        System.out.println("[01] Available");
        System.out.println("[02] Unavailable");
        System.out.print("Select availability: ");

        int choice = readInt();

        if (choice == 1 || choice == 2) {

            boolean available = (choice == 1);

            shelterService.updateAvailability(id, available);

            System.out.println(GREEN + "Shelter availability updated." + RESET);

        } else {
            System.out.println(RED + "Invalid selection." + RESET);
        }

        pause();
    }

    private void removeShelter() {

        System.out.print("\nEnter Shelter ID: ");
        String id = scanner.nextLine().trim();

        Shelter shelter = shelterService.findShelter(id);

        if (shelter == null) {
            System.out.println(RED + "Shelter not found." + RESET);
            pause();
            return;
        }

        if (assignmentService.hasActiveAssignments(id)) {
            System.out.println(RED
                    + "Cannot remove shelter with active assignments."
                    + RESET);
            pause();
            return;
        }

        if (shelter.getCurrentOccupancy() != null
                && shelter.getCurrentOccupancy() > 0) {

            System.out.println(RED
                    + "Cannot remove a shelter with current occupants."
                    + RESET);
            pause();
            return;
        }

        if (shelterService.removeShelter(id)) {
            System.out.println(GREEN
                    + "Shelter removed successfully."
                    + RESET);
        } else {
            System.out.println(RED
                    + "Unable to remove shelter."
                    + RESET);
        }

        pause();
    }

    private void reverseLatestAssignment() {

        ShelterAssignment reversed = assignmentService.reverseLatestAssignment();

        if (reversed == null) {
            System.out.println(RED
                    + "\nNo assignment could be reversed."
                    + RESET);
        } else {
            System.out.println(GREEN
                    + "\nLatest assignment reversed successfully."
                    + RESET);
            System.out.println(reversed);
        }

        pause();
    }

    private void addShelterAssignment() {

        System.out.println(CYAN + "\nADD SHELTER ASSIGNMENT" + RESET);

        System.out.print("Assignment ID: ");
        String assignmentId = scanner.nextLine().trim();

        System.out.print("Household ID: ");
        String householdId = scanner.nextLine().trim();

        System.out.print("Shelter ID: ");
        String shelterId = scanner.nextLine().trim();

        Shelter shelter = shelterService.findShelter(shelterId);

        if (shelter == null) {
            System.out.println(RED + "\nShelter not found." + RESET);
            pause();
            return;
        }

        System.out.print("Number of household members to assign: ");
        int members = readPositiveInt(
                "Enter a valid number of members: ");

        try {

            ShelterAssignment assignment = new ShelterAssignment(
                    assignmentId,
                    householdId,
                    shelterId,
                    members);

            if (assignmentService.assignHousehold(assignment)) {

                System.out.println(GREEN
                        + "\nShelter assignment created successfully."
                        + RESET);

                System.out.println(assignment);

                System.out.println(CYAN
                        + "\nUpdated Available Slots: "
                        + shelter.getAvailableSlots()
                        + RESET);

            } else {

                System.out.println(RED
                        + "\nUnable to create assignment."
                        + "\nCheck the assignment ID, shelter availability, "
                        + "and available capacity."
                        + RESET);
            }

        } catch (IllegalArgumentException e) {

            System.out.println(RED
                    + "\nError: " + e.getMessage()
                    + RESET);
        }

        pause();
    }

    private int readPositiveInt(String message) {

        int value;

        do {
            System.out.print(YELLOW + message + RESET);
            value = readInt();

            if (value <= 0) {
                System.out.println(RED
                        + "Enter a number greater than zero."
                        + RESET);
            }

        } while (value <= 0);

        return value;
    }

    private Integer readOptionalInteger(String message) {

        while (true) {

            System.out.print(message);
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                return null;
            }

            try {
                int value = Integer.parseInt(input);

                if (value >= 0) {
                    return value;
                }

                System.out.println(RED + "Value cannot be negative." + RESET);

            } catch (NumberFormatException e) {
                System.out.println(RED + "Enter a valid integer." + RESET);
            }
        }
    }

    private int readInt() {

        while (!scanner.hasNextInt()) {
            System.out.print(RED + "Invalid input. Enter an integer: " + RESET);
            scanner.next();
        }

        int value = scanner.nextInt();
        scanner.nextLine();

        return value;
    }

    private void printHeader() {

        System.out.println(GREEN);
        System.out.println("------------------------------------------------");
        System.out.println("|             DISASTER EVACUATION SYSTEM       |");
        System.out.println("|              EVACUATION MANAGEMENT           |");
        System.out.println("------------------------------------------------");
        System.out.println(RESET);
    }

    private void pause() {

        System.out.print(WHITE + "\nPress Enter to continue..." + RESET);
        scanner.nextLine();
    }
}
