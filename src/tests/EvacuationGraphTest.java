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

    // Runs some code and checks that it throws IllegalArgumentException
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
        graph.addLocation(new Location(id, id, id, LocationType.BARANGAY));
    }

static void addRoad(EvacuationGraph graph, String id, String from, String to, boolean accessible) {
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

    // A - B - C - D in a line, plus A - E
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

    // ---------- Normal cases ----------
    static void testBfsOrder() {
        check("BFS visits nearest first",
                lineGraph().bfs("A").equals(Arrays.asList("A", "B", "E", "C", "D")));
    }

    static void testDfsOrder() {
        check("DFS goes deep first",
                lineGraph().dfs("A").equals(Arrays.asList("A", "B", "C", "D", "E")));
    }

    static void testBlockedRoadIsSkipped() {
        EvacuationGraph graph = new EvacuationGraph();
        for (String id : new String[]{"A", "B", "C"}) {
            addPlace(graph, id);
        }
        addRoad(graph, "R1", "A", "B", true);
        addRoad(graph, "R2", "B", "C", false);   // blocked
        check("BFS skips blocked road", graph.bfs("A").equals(Arrays.asList("A", "B")));
        check("DFS skips blocked road", graph.dfs("A").equals(Arrays.asList("A", "B")));
    }

    static void testCycleDoesNotLoopForever() {
        EvacuationGraph graph = new EvacuationGraph();
        for (String id : new String[]{"A", "B", "C"}) {
            addPlace(graph, id);
        }
        addRoad(graph, "R1", "A", "B", true);
        addRoad(graph, "R2", "B", "C", true);
        addRoad(graph, "R3", "C", "A", true);    // makes a triangle
        check("BFS handles a cycle", graph.bfs("A").size() == 3);
        check("DFS handles a cycle", graph.dfs("A").size() == 3);
    }

    // ---------- Boundary cases ----------
    static void testSingleLocation() {
        EvacuationGraph graph = new EvacuationGraph();
        addPlace(graph, "A");
        check("BFS with one location", graph.bfs("A").equals(Arrays.asList("A")));
        check("DFS with one location", graph.dfs("A").equals(Arrays.asList("A")));
    }

    static void testDisconnectedLocation() {
        EvacuationGraph graph = new EvacuationGraph();
        addPlace(graph, "A");
        addPlace(graph, "B");
        addPlace(graph, "Island");
        addRoad(graph, "R1", "A", "B", true);
        check("BFS does not reach a disconnected location",
                !graph.bfs("A").contains("Island"));
    }

    // ---------- Invalid cases ----------
    static void testInvalidInput() {
        EvacuationGraph empty = new EvacuationGraph();
        expectError("BFS on an empty graph", () -> empty.bfs("A"));
        expectError("DFS on an empty graph", () -> empty.dfs("A"));

        EvacuationGraph graph = lineGraph();
        expectError("BFS with unknown start", () -> graph.bfs("Nowhere"));
        expectError("DFS with unknown start", () -> graph.dfs("Nowhere"));
        expectError("Duplicate location", () -> addPlace(graph, "A"));
        expectError("Road to unknown location", () -> addRoad(graph, "R9", "A", "Nowhere", true));
    }

    // ---------- CSV loading ----------
    static void testLoaderSkipsBadRows() throws IOException {
        Path file = Files.createTempFile("roads", ".csv");
        Files.writeString(file,
                "edge_id,start_node,end_node,distance_km,risk_level,accessible,data_status\n"
              + "E1,A,B,2.0,LOW,YES,S\n"
              + "E2,B,C,abc,LOW,YES,S\n"          // bad distance
              + "E3,C,D,1.0,EXTREME,YES,S\n"      // bad risk level
              + "E4,A,A,1.0,LOW,YES,S\n"          // road to itself
              + "E5,A\n"                          // too few columns
              + "E6,B,C,1.5,HIGH,NO,S\n");       // good, but blocked

        EvacuationGraph graph = new EvacuationGraph();
        GraphLoader.loadRoads(graph, file.toString());

        check("Loader keeps the good rows", graph.hasLocation("A") && graph.hasLocation("B"));
        check("Blocked road from CSV is skipped", graph.bfs("A").equals(Arrays.asList("A", "B")));
        Files.delete(file);
    }

    static void testLoaderMissingFile() {
        try {
            GraphLoader.loadRoads(new EvacuationGraph(), "no-such-file.csv");
            check("Loader reports a missing file", false);
        } catch (IOException e) {
            check("Loader reports a missing file", true);
        }
    }

    public static void main(String[] args) throws IOException {
        testBfsOrder();
        testDfsOrder();
        testBlockedRoadIsSkipped();
        testCycleDoesNotLoopForever();
        testSingleLocation();
        testDisconnectedLocation();
        testInvalidInput();
        testLoaderSkipsBadRows();
        testLoaderMissingFile();

        System.out.println();
        System.out.println(passed + " passed, " + failed + " failed");
    }
}
