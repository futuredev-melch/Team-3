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

    // ---------- Tiny test helpers ----------
    static void check(String testName, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + testName);
        } else {
            failed++;
            System.out.println("FAIL: " + testName);
        }
    }

    static boolean near(double a, double b) {
        return Math.abs(a - b) < 0.0001;
    }

    static void expectError(String testName, Runnable code) {
        try {
            code.run();
            check(testName, false);
        } catch (IllegalArgumentException e) {
            check(testName, true);
        }
    }

    // ---------- Helpers to build graphs ----------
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

    // ---------- Normal cases ----------
    static void testSimpleRoute() {

        EvacuationGraph graph = new EvacuationGraph();
        addPlace(graph, "A");
        addPlace(graph, "B");
        addShelter(graph, "S");
        addRoad(graph, "R1", "A", "B", 1.0, "LOW", true);
        addRoad(graph, "R2", "B", "S", 1.0, "LOW", true);

        RouteRecommender.Route route =
                new RouteRecommender(graph).recommendToNearestShelter("A");

        check("Simple route path",
                route.getPath().equals(Arrays.asList("A", "B", "S")));
        check("Simple route distance", near(route.getDistanceKm(), 2.0));
        check("Simple route score", near(route.getScore(), 2.0));
    }

    static void testPicksCloserShelter() {

        EvacuationGraph graph = new EvacuationGraph();
        addPlace(graph, "A");
        addShelter(graph, "FAR");
        addShelter(graph, "NEAR");
        addRoad(graph, "R1", "A", "FAR", 5.0, "LOW", true);
        addRoad(graph, "R2", "A", "NEAR", 1.0, "LOW", true);

        RouteRecommender.Route route =
                new RouteRecommender(graph).recommendToNearestShelter("A");

        check("Picks the closer shelter",
                route.getPath().equals(Arrays.asList("A", "NEAR")));
    }

    static void testSaferRouteBeatsShorterRiskyRoute() {

        EvacuationGraph graph = new EvacuationGraph();
        addPlace(graph, "A");
        addPlace(graph, "B");
        addShelter(graph, "S");
        // Direct but HIGH risk: 2 x 3 = 6
        addRoad(graph, "R1", "A", "S", 2.0, "HIGH", true);
        // Longer but LOW risk: (2 + 2) x 1 = 4
        addRoad(graph, "R2", "A", "B", 2.0, "LOW", true);
        addRoad(graph, "R3", "B", "S", 2.0, "LOW", true);

        RouteRecommender.Route route =
                new RouteRecommender(graph).recommendToNearestShelter("A");

        check("Safer longer route is recommended",
                route.getPath().equals(Arrays.asList("A", "B", "S")));
        check("Safer route score", near(route.getScore(), 4.0));
        check("Safer route distance", near(route.getDistanceKm(), 4.0));
    }

    static void testShorterRouteWinsWhenRiskIsEqual() {

        EvacuationGraph graph = new EvacuationGraph();
        addPlace(graph, "A");
        addPlace(graph, "B");
        addShelter(graph, "S");
        addRoad(graph, "R1", "A", "S", 2.0, "LOW", true);
        addRoad(graph, "R2", "A", "B", 2.0, "LOW", true);
        addRoad(graph, "R3", "B", "S", 2.0, "LOW", true);

        RouteRecommender.Route route =
                new RouteRecommender(graph).recommendToNearestShelter("A");

        check("Shorter route wins when risk is equal",
                route.getPath().equals(Arrays.asList("A", "S")));
    }

    static void testMixedRiskTotals() {

        EvacuationGraph graph = new EvacuationGraph();
        addPlace(graph, "A");
        addPlace(graph, "B");
        addShelter(graph, "S");
        addRoad(graph, "R1", "A", "B", 2.0, "MEDIUM", true); // 4.0
        addRoad(graph, "R2", "B", "S", 1.0, "HIGH", true);   // 3.0

        RouteRecommender.Route route =
                new RouteRecommender(graph).recommendToNearestShelter("A");

        check("Mixed risk total score", near(route.getScore(), 7.0));
        check("Mixed risk total distance",
                near(route.getDistanceKm(), 3.0));
    }

    static void testBlockedRoadForcesDetour() {

        EvacuationGraph graph = new EvacuationGraph();
        addPlace(graph, "A");
        addPlace(graph, "B");
        addShelter(graph, "S");
        addRoad(graph, "R1", "A", "S", 1.0, "LOW", false); // blocked
        addRoad(graph, "R2", "A", "B", 2.0, "LOW", true);
        addRoad(graph, "R3", "B", "S", 2.0, "LOW", true);

        RouteRecommender.Route route =
                new RouteRecommender(graph).recommendToNearestShelter("A");

        check("Blocked road is avoided",
                route.getPath().equals(Arrays.asList("A", "B", "S")));
    }

    static void testCycleTerminates() {

        EvacuationGraph graph = new EvacuationGraph();
        addPlace(graph, "A");
        addPlace(graph, "B");
        addPlace(graph, "C");
        addShelter(graph, "S");
        addRoad(graph, "R1", "A", "B", 1.0, "LOW", true);
        addRoad(graph, "R2", "B", "C", 1.0, "LOW", true);
        addRoad(graph, "R3", "C", "A", 1.0, "LOW", true);
        addRoad(graph, "R4", "C", "S", 1.0, "LOW", true);

        RouteRecommender.Route route =
                new RouteRecommender(graph).recommendToNearestShelter("A");

        check("Cycle does not loop forever",
                route.getPath().equals(Arrays.asList("A", "C", "S")));
    }

    static void testRecommendToSpecificLocation() {

        EvacuationGraph graph = new EvacuationGraph();
        addPlace(graph, "A");
        addPlace(graph, "B");
        addPlace(graph, "C");
        addRoad(graph, "R1", "A", "B", 1.0, "LOW", true);
        addRoad(graph, "R2", "B", "C", 1.0, "LOW", true);

        RouteRecommender.Route route =
                new RouteRecommender(graph).recommendTo("A", "C");

        check("Route to a specific location",
                route.getPath().equals(Arrays.asList("A", "B", "C")));
    }

    // ---------- Boundary cases ----------
    static void testStartIsShelter() {

        EvacuationGraph graph = new EvacuationGraph();
        addShelter(graph, "S");

        RouteRecommender.Route route =
                new RouteRecommender(graph).recommendToNearestShelter("S");

        check("Start at a shelter gives one-stop route",
                route.getPath().equals(Arrays.asList("S")));
        check("One-stop route has zero score", near(route.getScore(), 0));
        check("One-stop route has zero distance",
                near(route.getDistanceKm(), 0));
    }

    static void testNoRouteCases() {

        // All roads to the shelter are blocked.
        EvacuationGraph blocked = new EvacuationGraph();
        addPlace(blocked, "A");
        addShelter(blocked, "S");
        addRoad(blocked, "R1", "A", "S", 1.0, "LOW", false);

        check("All roads blocked gives no route",
                new RouteRecommender(blocked)
                        .recommendToNearestShelter("A") == null);

        // Shelter exists but has no roads.
        EvacuationGraph disconnected = new EvacuationGraph();
        addPlace(disconnected, "A");
        addShelter(disconnected, "S");

        check("Disconnected shelter gives no route",
                new RouteRecommender(disconnected)
                        .recommendToNearestShelter("A") == null);

        // No shelter anywhere.
        EvacuationGraph noShelter = new EvacuationGraph();
        addPlace(noShelter, "A");
        addPlace(noShelter, "B");
        addRoad(noShelter, "R1", "A", "B", 1.0, "LOW", true);

        check("Graph with no shelter gives no route",
                new RouteRecommender(noShelter)
                        .recommendToNearestShelter("A") == null);

        // Unreachable specific destination.
        check("Unreachable destination gives no route",
                new RouteRecommender(disconnected)
                        .recommendTo("A", "S") == null);
    }

    static void testPrintRouteHandlesNull() {

        RouteRecommender.printRoute(null);
        check("printRoute accepts null", true);
    }

    // ---------- Heuristic tests ----------
    static void testRiskWeights() {

        check("LOW weight is 1", near(RouteRecommender.riskWeight("LOW"), 1));
        check("MEDIUM weight is 2",
                near(RouteRecommender.riskWeight("MEDIUM"), 2));
        check("HIGH weight is 3",
                near(RouteRecommender.riskWeight("HIGH"), 3));

        Road road = new Road(
                "R1", "A", "B", 2.0, "MEDIUM", true, "SIMULATED");

        check("Road score = distance x weight",
                near(RouteRecommender.roadScore(road), 4.0));
    }

    // ---------- Dead end test ----------
    static void testDeadEndIsSkipped() {

        EvacuationGraph graph = new EvacuationGraph();
        addPlace(graph, "A");
        addPlace(graph, "DEAD");
        addPlace(graph, "B");
        addShelter(graph, "S");
        addRoad(graph, "R1", "A", "DEAD", 0.1, "LOW", true);
        addRoad(graph, "R2", "DEAD", "B", 0.1, "LOW", false); // blocked
        addRoad(graph, "R3", "A", "S", 5.0, "LOW", true);

        RouteRecommender.Route route =
                new RouteRecommender(graph).recommendToNearestShelter("A");

        check("Dead end is skipped, shelter still found",
                route.getPath().equals(Arrays.asList("A", "S")));
    }

    // ---------- Route evaluation tests ----------
    static void testRoutesAreRankedBestFirst() {

        EvacuationGraph graph = new EvacuationGraph();
        addPlace(graph, "A");
        addPlace(graph, "B");
        addShelter(graph, "S");
        addRoad(graph, "R1", "A", "S", 2.0, "HIGH", true); // score 6
        addRoad(graph, "R2", "A", "B", 2.0, "LOW", true);  // 2
        addRoad(graph, "R3", "B", "S", 2.0, "LOW", true);  // 2

        java.util.ArrayList<RouteRecommender.Route> ranked =
                new RouteRecommender(graph).rankRoutesToShelters("A");

        check("Both possible routes are found", ranked.size() == 2);
        check("Best route is first",
                ranked.get(0).getPath().equals(Arrays.asList("A", "B", "S")));
        check("Best route score", near(ranked.get(0).getScore(), 4.0));
        check("Second route is the riskier one",
                ranked.get(1).getPath().equals(Arrays.asList("A", "S")));
        check("Second route score", near(ranked.get(1).getScore(), 6.0));
    }

    static void testRoutesNeverRevisitPlaces() {

        EvacuationGraph graph = new EvacuationGraph();
        addPlace(graph, "A");
        addPlace(graph, "B");
        addPlace(graph, "C");
        addShelter(graph, "S");
        addRoad(graph, "R1", "A", "B", 1.0, "LOW", true);
        addRoad(graph, "R2", "B", "C", 1.0, "LOW", true);
        addRoad(graph, "R3", "C", "A", 1.0, "LOW", true);
        addRoad(graph, "R4", "C", "S", 1.0, "LOW", true);
        addRoad(graph, "R5", "B", "S", 1.0, "LOW", true);

        boolean repeated = false;

        for (RouteRecommender.Route route :
                new RouteRecommender(graph).rankRoutesToShelters("A")) {

            java.util.HashSet<String> seen =
                    new java.util.HashSet<>(route.getPath());

            if (seen.size() != route.getPath().size()) {
                repeated = true;
            }
        }

        check("No route visits a place twice", !repeated);
    }

    static void testHighestRisk() {

        EvacuationGraph graph = new EvacuationGraph();
        addPlace(graph, "A");
        addPlace(graph, "B");
        addShelter(graph, "S");
        addRoad(graph, "R1", "A", "B", 1.0, "LOW", true);
        addRoad(graph, "R2", "B", "S", 1.0, "HIGH", true);

        RouteRecommender recommender = new RouteRecommender(graph);

        check("Highest risk on route is reported",
                recommender.recommendToNearestShelter("A")
                        .getHighestRisk().equals("HIGH"));

        check("Road count of route",
                recommender.recommendToNearestShelter("A")
                        .getRoadCount() == 2);

        check("Route with no roads has no risk",
                recommender.recommendToNearestShelter("S")
                        .getHighestRisk().equals("NONE"));
    }

    static void testRouteLongerThanLimitIsIgnored() {

        EvacuationGraph graph = new EvacuationGraph();

        // A chain with MAX_ROADS + 1 roads before the shelter.
        int roads = RouteRecommender.MAX_ROADS + 1;

        for (int i = 0; i < roads; i++) {
            addPlace(graph, "P" + i);
        }

        addShelter(graph, "S");

        for (int i = 0; i < roads - 1; i++) {
            addRoad(graph, "R" + i, "P" + i, "P" + (i + 1),
                    1.0, "LOW", true);
        }

        addRoad(graph, "RLAST", "P" + (roads - 1), "S", 1.0, "LOW", true);

        check("Route longer than the road limit is not recommended",
                new RouteRecommender(graph)
                        .recommendToNearestShelter("P0") == null);

        check("Same chain works from a closer start",
                new RouteRecommender(graph)
                        .recommendToNearestShelter("P1") != null);
    }

    static void testRankedRoutesWhenNoneExist() {

        EvacuationGraph graph = new EvacuationGraph();
        addPlace(graph, "A");

        check("No routes gives an empty ranking",
                new RouteRecommender(graph)
                        .rankRoutesToShelters("A").isEmpty());
    }

    // ---------- Invalid cases ----------
    static void testInvalidInput() {

        EvacuationGraph graph = new EvacuationGraph();
        addPlace(graph, "A");
        RouteRecommender recommender = new RouteRecommender(graph);

        expectError("Null graph",
                () -> new RouteRecommender(null));

        expectError("Unknown start location",
                () -> recommender.recommendToNearestShelter("Nowhere"));

        expectError("Null start location",
                () -> recommender.recommendToNearestShelter(null));

        expectError("Empty graph",
                () -> new RouteRecommender(new EvacuationGraph())
                        .recommendToNearestShelter("A"));

        expectError("Unknown destination",
                () -> recommender.recommendTo("A", "Nowhere"));

        expectError("Null destination",
                () -> recommender.recommendTo("A", null));

        expectError("Ranking with unknown start",
                () -> recommender.rankRoutesToShelters("Nowhere"));

        expectError("Unknown start with destination",
                () -> recommender.recommendTo("Nowhere", "A"));

        expectError("Unknown risk level",
                () -> RouteRecommender.riskWeight("EXTREME"));

        expectError("Null risk level",
                () -> RouteRecommender.riskWeight(null));

        expectError("Null road score",
                () -> RouteRecommender.roadScore(null));
    }

    // ---------- Run all tests ----------
    public static void main(String[] args) {

        testSimpleRoute();
        testPicksCloserShelter();
        testSaferRouteBeatsShorterRiskyRoute();
        testShorterRouteWinsWhenRiskIsEqual();
        testMixedRiskTotals();
        testBlockedRoadForcesDetour();
        testCycleTerminates();
        testRecommendToSpecificLocation();

        testStartIsShelter();
        testNoRouteCases();
        testPrintRouteHandlesNull();

        testRiskWeights();
        testDeadEndIsSkipped();

        testRoutesAreRankedBestFirst();
        testRoutesNeverRevisitPlaces();
        testHighestRisk();
        testRouteLongerThanLimitIsIgnored();
        testRankedRoutesWhenNoneExist();

        testInvalidInput();

        System.out.println();
        System.out.println("================================");
        System.out.println(passed + " passed, " + failed + " failed");
        System.out.println("================================");
    }
}
