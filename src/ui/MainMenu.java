
package ui;

import java.util.Scanner;

import services.MovementHistoryService;
import services.EvacuationRequestService;
import services.HouseholdService;
import services.ShelterService;
import services.ShelterAssignmentService;
import services.ShelterIntakeService;
import services.EvacuationRequestService;

public class MainMenu {

    private final Scanner scanner;
    private final MovementHistoryService movementHistoryService;
    private final HouseholdService householdService;
    private final SortingComparisonMenu sortingComparisonMenu;
    private final ShelterService shelterService;
    private final ShelterAssignmentService assignmentService;
    private final ShelterIntakeService intakeService;
    private final ShelterManagementMenu shelterManagementMenu;
    private final EvacuationRequestService requestService;
    private final EvacuationRequestMenu requestMenu;

    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String WHITE = "\u001B[37m";
    private static final String RED = "\u001B[31m";

    public MainMenu() {
        scanner = new Scanner(System.in);
        movementHistoryService = new MovementHistoryService();
        householdService = new HouseholdService();
        this.sortingComparisonMenu = new SortingComparisonMenu(scanner);
        shelterService = new ShelterService();
        assignmentService = new ShelterAssignmentService(shelterService);

        intakeService = new ShelterIntakeService(householdService, 50);

        shelterManagementMenu = new ShelterManagementMenu(
                scanner,
                shelterService,
                assignmentService,
                intakeService);
        requestService = new EvacuationRequestService();

        requestMenu = new EvacuationRequestMenu(
                scanner,
                requestService,
                householdService);
    }

    public void start() {

        boolean running = true;

        while (running) {

            displayMainMenu();

            System.out.print(GREEN + "\nSelect an option: " + RESET);

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                case "01":
                    HouseholdMenu householdMenu = new HouseholdMenu(scanner, householdService);
                    householdMenu.display();
                    break;

                case "2":
                case "02":
                    requestMenu.display();
                    break;

                case "3":
                case "03":
                    shelterManagementMenu.display();
                    break;

                case "4":
                case "04":
                    MovementHistoryMenu movementMenu = new MovementHistoryMenu(scanner, movementHistoryService);
                    movementMenu.display();
                    break;

                case "5":
                case "05":
                    System.out.println("\nEvacuation Route Recommendation is not yet implemented.");
                    pause();
                    break;

                case "6":
                case "06":
                    sortingComparisonMenu.display();
                    break;

                case "0":
                case "00":
                    running = false;
                    System.out.println(GREEN + "\nThank you for using the Disaster Evacuation System!" + RESET);
                    break;

                default:
                    System.out.println(RED + "\nInvalid option. Please try again." + RESET);
                    pause();
            }
        }
    }

    private void displayMainMenu() {

        System.out.println(GREEN);
        System.out.println("--------------------------------------------------");
        System.out.println("|       DISASTER EVACUATION SYSTEM               |");
        System.out.println("|          EVACUATION MANAGEMENT                 |");
        System.out.println("--------------------------------------------------");
        System.out.println(RESET);

        System.out.println(WHITE + "  [01] Household Management");
        System.out.println("  [02] Evacuation Requests");
        System.out.println("  [03] Shelter Management");
        System.out.println("  [04] Movement History");
        System.out.println("  [05] Evacuation Route Recommendation");
        System.out.println("  [06] Sorting Algorithm Comparison" + RESET);

        System.out.println(GREEN);
        System.out.println("\n--------------------------------------------------");
        System.out.println("  [00] Exit");
        System.out.println("--------------------------------------------------");
        System.out.print(RESET);
    }

    private void pause() {
        System.out.println("\nPress ENTER to continue...");
        scanner.nextLine();
    }
}
