
package tests;

import algorithms.EvacuationGraph;
import algorithms.RouteRecommender;
import classes.Location;
import classes.Road;
import enums.LocationType;

import java.util.Arrays;

public class RouteRecommenderTest {

    static int passed = 0;
    static int failed = 0;

    // ---------- Test helper ----------
    static void check(String name, boolean condition) {

        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    static boolean near(double a, double b) {
        return Math.abs(a - b) < 0.0001;
    }

    static void expectError(String name, Runnable code) {

        try {
            code.run();
            check(name, false);
        } catch (IllegalArgumentException e) {
            check(name, true);
        }
    }

    // ---------- Graph helpers ----------
    static void addPlace(EvacuationGraph graph, String id) {

        graph.addLocation(
                new Location(id, id, id, LocationType.BARANGAY));
    }

    static void addShelter(EvacuationGraph graph, String id) {

        graph.addLocation(
                new Location(id, id, id, LocationType.SHELTER));
    }

    static void addRoad(
            EvacuationGraph graph,
            String id,
            String from,
            String to,
            double km,
            String risk,
            boolean accessible) {

        graph.addRoad(new Road(
                id, from, to, km, risk, accessible, "SIMULATED"));
    }

    // ---------- Basic route ----------
    static void testSimpleRoute() {

        EvacuationGraph graph = new EvacuationGraph();

        addPlace(graph, "A");
        addPlace(graph, "B");
        addShelter(graph, "S");

        addRoad(graph, "R1", "A", "B", 1, "LOW", true);
        addRoad(graph, "R2", "B", "S", 1, "LOW", true);

        RouteRecommender.Route route =
                new RouteRecommender(graph)
                        .recommendToNearestShelter("A");

        check("A* finds a route",
                route != null);

        check("Correct route path",
                route.getPath().equals(Arrays.asList("A", "B", "S")));

        check("Correct total distance",
                near(route.getDistanceKm(), 2));

        check("Correct total score",
                near(route.getScore(), 2));
    }

    // ---------- Score calculation ----------
    static void testRiskWeights() {

        check("LOW weight",
                near(RouteRecommender.riskWeight("LOW"), 1));

        check("MEDIUM weight",
                near(RouteRecommender.riskWeight("MEDIUM"), 2));

        check("HIGH weight",
                near(RouteRecommender.riskWeight("HIGH"), 3));

        Road road = new Road(
                "R1", "A", "B", 2, "MEDIUM", true, "SIMULATED");

        check("Road score calculation",
                near(RouteRecommender.roadScore(road), 4));
    }

    // ---------- Best route selection ----------
    static void testSaferRouteBeatsRiskyRoute() {

        EvacuationGraph graph = new EvacuationGraph();

        addPlace(graph, "A");
        addPlace(graph, "B");
        addShelter(graph, "S");

        // Direct route: 2 x HIGH weight 3 = score 6.
        addRoad(graph, "R1", "A", "S", 2, "HIGH", true);

        // Alternative route: 2 + 2 = score 4.
        addRoad(graph, "R2", "A", "B", 2, "LOW", true);
        addRoad(graph, "R3", "B", "S", 2, "LOW", true);

        RouteRecommender.Route route =
                new RouteRecommender(graph)
                        .recommendToNearestShelter("A");

        check("A* chooses the lower-score route",
                route.getPath().equals(Arrays.asList("A", "B", "S")));

        check("Lower-score route is returned",
                near(route.getScore(), 4));
    }

    static void testShorterRouteWithSameRisk() {

        EvacuationGraph graph = new EvacuationGraph();

        addPlace(graph, "A");
        addPlace(graph, "B");
        addShelter(graph, "S");

        addRoad(graph, "R1", "A", "S", 2, "LOW", true);

        addRoad(graph, "R2", "A", "B", 2, "LOW", true);
        addRoad(graph, "R3", "B", "S", 2, "LOW", true);

        RouteRecommender.Route route =
                new RouteRecommender(graph)
                        .recommendToNearestShelter("A");

        check("A* chooses the shorter equal-risk route",
                route.getPath().equals(Arrays.asList("A", "S")));
    }

    // ---------- Blocked roads ----------
    static void testBlockedRoadAvoided() {

        EvacuationGraph graph = new EvacuationGraph();

        addPlace(graph, "A");
        addPlace(graph, "B");
        addShelter(graph, "S");

        addRoad(graph, "R1", "A", "S", 1, "LOW", false);

        addRoad(graph, "R2", "A", "B", 2, "LOW", true);
        addRoad(graph, "R3", "B", "S", 2, "LOW", true);

        RouteRecommender.Route route =
                new RouteRecommender(graph)
                        .recommendToNearestShelter("A");

        check("A* avoids blocked roads",
                route.getPath().equals(Arrays.asList("A", "B", "S")));
    }

    // ---------- Multiple shelters ----------
    static void testBestShelterSelected() {

        EvacuationGraph graph = new EvacuationGraph();

        addPlace(graph, "A");
        addShelter(graph, "FAR");
        addShelter(graph, "NEAR");

        addRoad(graph, "R1", "A", "FAR", 5, "LOW", true);
        addRoad(graph, "R2", "A", "NEAR", 1, "LOW", true);

        RouteRecommender.Route route =
                new RouteRecommender(graph)
                        .recommendToNearestShelter("A");

        check("A* chooses the best shelter route",
                route.getPath().equals(Arrays.asList("A", "NEAR")));
    }

    // ---------- Specific destination ----------
    static void testSpecificDestination() {

        EvacuationGraph graph = new EvacuationGraph();

        addPlace(graph, "A");
        addPlace(graph, "B");
        addPlace(graph, "C");

        addRoad(graph, "R1", "A", "B", 1, "LOW", true);
        addRoad(graph, "R2", "B", "C", 1, "LOW", true);

        RouteRecommender.Route route =
                new RouteRecommender(graph)
                        .recommendTo("A", "C");

        check("A* finds a specific destination",
                route.getPath().equals(Arrays.asList("A", "B", "C")));
    }

    // ---------- Cycles ----------
    static void testCycleDoesNotLoopForever() {

        EvacuationGraph graph = new EvacuationGraph();

        addPlace(graph, "A");
        addPlace(graph, "B");
        addPlace(graph, "C");
        addShelter(graph, "S");

        addRoad(graph, "R1", "A", "B", 1, "LOW", true);
        addRoad(graph, "R2", "B", "C", 1, "LOW", true);
        addRoad(graph, "R3", "C", "A", 1, "LOW", true);
        addRoad(graph, "R4", "C", "S", 1, "LOW", true);

        RouteRecommender.Route route =
                new RouteRecommender(graph)
                        .recommendToNearestShelter("A");

        check("A* handles graph cycles",
                route != null && route.getPath().contains("S"));
    }

    // ---------- Unreachable routes ----------
    static void testNoRoute() {

        EvacuationGraph graph = new EvacuationGraph();

        addPlace(graph, "A");
        addShelter(graph, "S");

        addRoad(graph, "R1", "A", "S", 1, "LOW", false);

        check("Blocked route returns null",
                new RouteRecommender(graph)
                        .recommendToNearestShelter("A") == null);
    }

    static void testDisconnectedShelter() {

        EvacuationGraph graph = new EvacuationGraph();

        addPlace(graph, "A");
        addShelter(graph, "S");

        check("Disconnected shelter returns null",
                new RouteRecommender(graph)
                        .recommendToNearestShelter("A") == null);
    }

    static void testNoShelter() {

        EvacuationGraph graph = new EvacuationGraph();

        addPlace(graph, "A");
        addPlace(graph, "B");

        addRoad(graph, "R1", "A", "B", 1, "LOW", true);

        check("No shelter returns null",
                new RouteRecommender(graph)
                        .recommendToNearestShelter("A") == null);
    }

    // ---------- Starting at a shelter ----------
    static void testStartAtShelter() {

        EvacuationGraph graph = new EvacuationGraph();

        addShelter(graph, "S");

        RouteRecommender.Route route =
                new RouteRecommender(graph)
                        .recommendToNearestShelter("S");

        check("Starting at shelter returns route",
                route != null);

        check("Starting at shelter has zero score",
                near(route.getScore(), 0));

        check("Starting at shelter has zero distance",
                near(route.getDistanceKm(), 0));
    }

    // ---------- Invalid input ----------
    static void testInvalidInput() {

        EvacuationGraph graph = new EvacuationGraph();

        addPlace(graph, "A");

        RouteRecommender recommender =
                new RouteRecommender(graph);

        expectError("Null graph",
                () -> new RouteRecommender(null));

        expectError("Unknown starting location",
                () -> recommender.recommendToNearestShelter("X"));

        expectError("Null starting location",
                () -> recommender.recommendToNearestShelter(null));

        expectError("Unknown destination",
                () -> recommender.recommendTo("A", "X"));

        expectError("Null destination",
                () -> recommender.recommendTo("A", null));

        expectError("Invalid risk level",
                () -> RouteRecommender.riskWeight("EXTREME"));

        expectError("Null risk level",
                () -> RouteRecommender.riskWeight(null));

        expectError("Null road score",
                () -> RouteRecommender.roadScore(null));
    }

    // ---------- Output ----------
    static void testPrintRoute() {

        RouteRecommender.printRoute(null);

        check("Print route handles null", true);
    }

    // ---------- Run all tests ----------
    public static void main(String[] args) {

        testSimpleRoute();
        testRiskWeights();

        testSaferRouteBeatsRiskyRoute();
        testShorterRouteWithSameRisk();
        testBlockedRoadAvoided();
        testBestShelterSelected();
        testSpecificDestination();

        testCycleDoesNotLoopForever();

        testNoRoute();
        testDisconnectedShelter();
        testNoShelter();

        testStartAtShelter();

        testInvalidInput();

        testPrintRoute();

        System.out.println();
        System.out.println("==============================");
        System.out.println(passed + " passed, " + failed + " failed");
        System.out.println("==============================");
    }
}
