
package tests;

import algorithms.EvacuationGraph;
import algorithms.GraphLoader;
import classes.Location;
import classes.Road;
import enums.LocationType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class EvacuationGraphTest {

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

    // Runs code and checks if it throws IllegalArgumentException.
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
                new Location(id, id, id, LocationType.BARANGAY)
        );
    }

    static void addRoad(
            EvacuationGraph graph,
            String id,
            String from,
            String to,
            boolean accessible) {

        graph.addRoad(new Road(
                id,
                from,
                to,
                1.0,
                "LOW",
                accessible,
                "SIMULATED"
        ));
    }

    // A - B - C - D, plus A - E.
    static EvacuationGraph lineGraph() {

        EvacuationGraph graph = new EvacuationGraph();

        for (String id : new String[]{"A", "B", "C", "D", "E"}) {
            addPlace(graph, id);
        }

        addRoad(graph, "R1", "A", "B", true);
        addRoad(graph, "R2", "B", "C", true);
        addRoad(graph, "R3", "C", "D", true);
        addRoad(graph, "R4", "A", "E", true);

        return graph;
    }

    // ---------- BFS and DFS tests ----------
    static void testBfsOrder() {
        check("BFS visits nearest first",
                lineGraph().bfs("A").equals(
                        Arrays.asList("A", "B", "E", "C", "D")));
    }

    static void testDfsOrder() {
        check("DFS goes deep first",
                lineGraph().dfs("A").equals(
                        Arrays.asList("A", "B", "C", "D", "E")));
    }

    static void testBlockedRoadIsSkipped() {

        EvacuationGraph graph = new EvacuationGraph();

        for (String id : new String[]{"A", "B", "C"}) {
            addPlace(graph, id);
        }

        addRoad(graph, "R1", "A", "B", true);
        addRoad(graph, "R2", "B", "C", false);

        check("BFS skips blocked road",
                graph.bfs("A").equals(Arrays.asList("A", "B")));

        check("DFS skips blocked road",
                graph.dfs("A").equals(Arrays.asList("A", "B")));
    }

    static void testCycleDoesNotLoopForever() {

        EvacuationGraph graph = new EvacuationGraph();

        for (String id : new String[]{"A", "B", "C"}) {
            addPlace(graph, id);
        }

        addRoad(graph, "R1", "A", "B", true);
        addRoad(graph, "R2", "B", "C", true);
        addRoad(graph, "R3", "C", "A", true);

        check("BFS handles a cycle", graph.bfs("A").size() == 3);
        check("DFS handles a cycle", graph.dfs("A").size() == 3);
    }

    // ---------- Retrieval method tests ----------
    static void testGetLocations() {

        EvacuationGraph graph = lineGraph();

        check("Get all locations",
                graph.getLocations().size() == 5);

        check("Get locations contains A",
                graph.getLocations().get(0).getLocationId().equals("A"));

        // Modifying returned list should not change graph.
        graph.getLocations().clear();

        check("Returned location list is a copy",
                graph.getLocations().size() == 5);
    }

    static void testGetLocation() {

        EvacuationGraph graph = lineGraph();

        Location location = graph.getLocation("A");

        check("Get location by ID",
                location != null
                        && location.getLocationId().equals("A"));

        check("Unknown location returns null",
                graph.getLocation("Unknown") == null);
    }

    static void testGetConnectedRoads() {

        EvacuationGraph graph = lineGraph();

        check("Get roads connected to A",
                graph.getConnectedRoads("A").size() == 2);

        check("Get roads connected to B",
                graph.getConnectedRoads("B").size() == 2);

        check("Get roads connected to D",
                graph.getConnectedRoads("D").size() == 1);

        expectError("Get roads from unknown location",
                () -> graph.getConnectedRoads("Unknown"));
    }

    static void testGetRoadCount() {

        EvacuationGraph graph = lineGraph();

        check("Count unique roads",
                graph.getRoadCount() == 4);
    }

    // ---------- Boundary cases ----------
    static void testSingleLocation() {

        EvacuationGraph graph = new EvacuationGraph();
        addPlace(graph, "A");

        check("BFS with one location",
                graph.bfs("A").equals(Arrays.asList("A")));

        check("DFS with one location",
                graph.dfs("A").equals(Arrays.asList("A")));

        check("Single location count",
                graph.getLocations().size() == 1);

        check("Single location has no roads",
                graph.getRoadCount() == 0);
    }

    static void testDisconnectedLocation() {

        EvacuationGraph graph = new EvacuationGraph();

        addPlace(graph, "A");
        addPlace(graph, "B");
        addPlace(graph, "Island");

        addRoad(graph, "R1", "A", "B", true);

        check("BFS does not reach disconnected location",
                !graph.bfs("A").contains("Island"));
    }

    // ---------- Invalid cases ----------
    static void testInvalidInput() {

        EvacuationGraph empty = new EvacuationGraph();

        expectError("BFS on an empty graph",
                () -> empty.bfs("A"));

        expectError("DFS on an empty graph",
                () -> empty.dfs("A"));

        EvacuationGraph graph = lineGraph();

        expectError("BFS with unknown start",
                () -> graph.bfs("Nowhere"));

        expectError("DFS with unknown start",
                () -> graph.dfs("Nowhere"));

        expectError("Duplicate location",
                () -> addPlace(graph, "A"));

        expectError("Road to unknown location",
                () -> addRoad(graph, "R9", "A", "Nowhere", true));

        expectError("Null location",
                () -> graph.addLocation(null));

        expectError("Null road",
                () -> graph.addRoad(null));
    }

    // ---------- Duplicate road test ----------
    static void testDuplicateRoad() {

        EvacuationGraph graph = lineGraph();

        expectError("Duplicate road is rejected",
                () -> addRoad(graph, "R1", "A", "B", true));

        check("Road count unchanged after duplicate",
                graph.getRoadCount() == 4);
    }

    // ---------- CSV loading ----------
    static void testLoaderSkipsBadRows() throws IOException {

        Path file = Files.createTempFile("roads", ".csv");

        Files.writeString(file,
                "edge_id,start_node,end_node,distance_km,risk_level,accessible,data_status\n"
              + "E1,A,B,2.0,LOW,YES,S\n"
              + "E2,B,C,abc,LOW,YES,S\n"
              + "E3,C,D,1.0,EXTREME,YES,S\n"
              + "E4,A,A,1.0,LOW,YES,S\n"
              + "E5,A\n"
              + "E6,B,C,1.5,HIGH,NO,S\n");

        EvacuationGraph graph = new EvacuationGraph();

        GraphLoader.loadRoads(graph, file.toString());

        check("Loader keeps good rows",
                graph.hasLocation("A") && graph.hasLocation("B"));

        check("Blocked road from CSV is skipped by BFS",
                graph.bfs("A").equals(Arrays.asList("A", "B")));

        check("Loader stores valid road count",
                graph.getRoadCount() == 2);

        Files.delete(file);
    }

    static void testLoaderMissingFile() {

        try {
            GraphLoader.loadRoads(
                    new EvacuationGraph(),
                    "no-such-file.csv"
            );

            check("Loader reports missing file", false);

        } catch (IOException e) {
            check("Loader reports missing file", true);
        }
    }

    // ---------- Run all tests ----------
    public static void main(String[] args) throws IOException {

        testBfsOrder();
        testDfsOrder();
        testBlockedRoadIsSkipped();
        testCycleDoesNotLoopForever();

        testGetLocations();
        testGetLocation();
        testGetConnectedRoads();
        testGetRoadCount();

        testSingleLocation();
        testDisconnectedLocation();

        testInvalidInput();
        testDuplicateRoad();

        testLoaderSkipsBadRows();
        testLoaderMissingFile();

        System.out.println();
        System.out.println("================================");
        System.out.println(passed + " passed, " + failed + " failed");
        System.out.println("================================");
    }
}
