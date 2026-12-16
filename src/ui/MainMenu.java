
package ui;

import java.util.Scanner;
import java.io.IOException;
import data.SampleDataLoader;

import algorithms.EvacuationGraph;
import algorithms.GraphLoader;
import algorithms.RouteRecommender;

import services.MovementHistoryService;
import services.EvacuationRequestService;
import services.HouseholdService;
import services.ShelterService;
import services.ShelterAssignmentService;
import services.ShelterIntakeService;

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
    private final EvacuationGraph evacuationGraph;
    private final RouteRecommendationMenu routeRecommendationMenu;
    private final String routeLoadError;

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
        try {
    SampleDataLoader.load(
        "docs/sample-data/sample_households_SIMULATED.csv",
        "docs/sample-data/sample_shelters_SIMULATED.csv",
        "docs/sample-data/sample_evacuation_requests_SIMULATED.csv",
        householdService,
        shelterService,
        requestService
    );
} catch (IOException | IllegalArgumentException e) {
    System.out.println("ERROR: Unable to load sample data.");
    System.out.println("Details: " + e.getMessage());
}

        requestMenu = new EvacuationRequestMenu(
                scanner,
                requestService,
                householdService);

        evacuationGraph = new EvacuationGraph();

        RouteRecommender loadedRecommender = null;
        RouteRecommendationMenu loadedMenu = null;
        String loadingError = null;

        try {

            GraphLoader.loadRoads(
                    evacuationGraph,
                    "docs/sample-data/sample_road_graph_SIMULATED.csv");

            GraphLoader.loadShelters(
                    evacuationGraph,
                    "docs/sample-data/sample_shelters_SIMULATED.csv");

            loadedRecommender = new RouteRecommender(evacuationGraph);

            loadedMenu = new RouteRecommendationMenu(
                    scanner,
                    evacuationGraph,
                    loadedRecommender);

        } catch (IOException | IllegalArgumentException e) {

            loadingError = e.getMessage();

            System.out.println(
                    RED + "\nUnable to load evacuation road network: "
                            + loadingError + RESET);
        }

        routeRecommendationMenu = loadedMenu;
        routeLoadError = loadingError;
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

                    if (routeRecommendationMenu != null) {
                        routeRecommendationMenu.display();
                    } else {
                        System.out.println(RED
                                + "\nRoute recommendation is unavailable."
                                + "\nReason: " + routeLoadError
                                + RESET);
                        pause();
                    }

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

        System.out.println(GREEN + "  [01] Household Management");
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
