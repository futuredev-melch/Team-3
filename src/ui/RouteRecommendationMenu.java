
package ui;

import java.util.Scanner;
import java.util.ArrayList;

import algorithms.EvacuationGraph;
import algorithms.RouteRecommender;
import classes.Location;
import enums.LocationType;

public class RouteRecommendationMenu {

    private final Scanner scanner;
    private final EvacuationGraph graph;
    private final RouteRecommender recommender;

    private static final String RESET = "\u001B[0m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";
    private static final String CYAN = "\u001B[36m";

    public RouteRecommendationMenu(
            Scanner scanner,
            EvacuationGraph graph,
            RouteRecommender recommender) {

        this.scanner = scanner;
        this.graph = graph;
        this.recommender = recommender;
    }

    public void display() {

        boolean back = false;

        while (!back) {

            System.out.println();
            System.out.println(GREEN
                    + "--------------------------------------------------");
            System.out.println("|          EVACUATION ROUTE RECOMMENDATION        |");
            System.out.println("--------------------------------------------------"
                    + RESET);

            System.out.println("  [01] Recommend Route to Nearest Shelter");
            System.out.println("  [02] Recommend Route to Specific Location");
            System.out.println("  [03] View Available Locations");
            System.out.println();
            System.out.println(GREEN
                    + "--------------------------------------------------");
            System.out.println("  [00] Return to Main Menu");
            System.out.println("--------------------------------------------------"
                    + RESET);

            System.out.print(GREEN + "\nSelect an option: " + RESET);

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                case "01":
                    recommendNearestShelter();
                    break;

                case "2":
                case "02":
                    recommendSpecificDestination();
                    break;

                case "3":
                case "03":
                    displayLocations();
                    break;

                case "0":
                case "00":
                    back = true;
                    break;

                default:
                    System.out.println(RED
                            + "\nInvalid option. Please try again."
                            + RESET);
                    pause();
            }
        }
    }

private void recommendNearestShelter() {

    ArrayList<Location> barangays = new ArrayList<>();

    for (Location location : graph.getLocations()) {
        if (location.getLocationType() == LocationType.BARANGAY) {
            barangays.add(location);
        }
    }

    if (barangays.isEmpty()) {
        System.out.println("\nNo barangays available.");
        pause();
        return;
    }

    System.out.println("\n--- AVAILABLE BARANGAYS ---");

    for (int i = 0; i < barangays.size(); i++) {
        System.out.printf("[%02d] %s%n",
                i + 1,
                barangays.get(i).getLocationId());
    }

    System.out.println("\n[00] Return");

    System.out.print("\nSelect Starting Barangay: ");

    String input = scanner.nextLine().trim();

    int choice;

    try {
        choice = Integer.parseInt(input);
    } catch (NumberFormatException e) {
        System.out.println("\nInvalid selection. Please enter a number.");
        pause();
        return;
    }

    if (choice == 0) {
        return;
    }

    if (choice < 1 || choice > barangays.size()) {
        System.out.println("\nInvalid barangay selection.");
        pause();
        return;
    }

    Location selectedBarangay = barangays.get(choice - 1);

    String startingLocationId = selectedBarangay.getLocationId();

    System.out.println("\nSelected Barangay: " + startingLocationId);

    RouteRecommender.Route route =
            recommender.recommendToNearestShelter(startingLocationId);

    System.out.println("\n--- ROUTE RECOMMENDATION RESULT ---");

    recommender.printRoute(route);

    pause();
}

    private void recommendSpecificDestination() {

        System.out.println("\n--- ROUTE TO SPECIFIC DESTINATION ---");

        String startId = readText("Enter Starting Location ID: ");
        String destinationId =
                readText("Enter Destination Location ID: ");

        try {

            RouteRecommender.Route route =
                    recommender.recommendTo(startId, destinationId);

            System.out.println("\n--- ROUTE RECOMMENDATION RESULT ---");

            RouteRecommender.printRoute(route);

        } catch (IllegalArgumentException e) {

            System.out.println(RED
                    + "\nUnable to recommend route: "
                    + e.getMessage() + RESET);
        }

        pause();
    }

    private void displayLocations() {

        System.out.println("\n--- AVAILABLE LOCATIONS ---");

        ArrayList<Location> locations = graph.getLocations();

        if (locations.isEmpty()) {
            System.out.println("No locations available.");
        } else {

            for (Location location : locations) {

                String type = location.getLocationType()
                        == LocationType.SHELTER
                        ? "SHELTER" : "BARANGAY";

                System.out.println(
                        location.getLocationId() + " - " + type);
            }
        }

        pause();
    }

    private String readText(String prompt) {

        while (true) {

            System.out.print(CYAN + prompt + RESET);

            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println(RED
                    + "Input cannot be empty." + RESET);
        }
    }

    private void pause() {
        System.out.println("\nPress ENTER to continue...");
        scanner.nextLine();
    }
}
