
package algorithms;

import classes.Location;
import classes.Road;
import enums.LocationType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class GraphLoader {

    // Columns:
    // edge_id, start_node, end_node, distance_km,
    // risk_level, accessible, data_status

    public static void loadRoads(
            EvacuationGraph graph,
            String file) throws IOException {

        List<String> lines = Files.readAllLines(Path.of(file));

        for (int i = 1; i < lines.size(); i++) {

            if (lines.get(i).isBlank()) {
                continue;
            }

            String[] col = lines.get(i).split(",", -1);

            try {
                if (col.length < 7) {
                    throw new IllegalArgumentException(
                            "Not enough columns. Expected 7.");
                }

                String roadId = col[0].trim();
                String start = col[1].trim();
                String end = col[2].trim();

                double distance = Double.parseDouble(col[3].trim());

                String riskLevel = col[4].trim().toUpperCase();

                boolean accessible = parseAccessibility(col[5].trim());

                String dataStatus = col[6].trim();

                // Create graph locations if they do not exist.
                addBarangayIfMissing(graph, start);
                addBarangayIfMissing(graph, end);

                // Create road using the updated Road constructor.
                Road road = new Road(
                        roadId,
                        start,
                        end,
                        distance,
                        riskLevel,
                        accessible,
                        dataStatus
                );

                graph.addRoad(road);

            } catch (IllegalArgumentException e) {
                System.out.println(
                        "Skipped road row " + (i + 1) + ": "
                        + e.getMessage());
            }
        }
    }

    // Load shelter locations into the evacuation graph.
    // Each shelter is connected to its barangay by a
    // simulated connector road.

    public static void loadShelters(
            EvacuationGraph graph,
            String file) throws IOException {

        List<String> lines = Files.readAllLines(Path.of(file));

        for (int i = 1; i < lines.size(); i++) {

            if (lines.get(i).isBlank()) {
                continue;
            }

            String[] col = lines.get(i).split(",", -1);

            try {
                if (col.length < 7) {
                    throw new IllegalArgumentException(
                            "Not enough shelter columns. Expected 7.");
                }

                String shelterId = col[0].trim();
                String name = col[1].trim();
                String barangay = col[2].trim();

                if (shelterId.isEmpty() || name.isEmpty()
                        || barangay.isEmpty()) {
                    throw new IllegalArgumentException(
                            "Shelter ID, name, and barangay are required.");
                }

                if (!graph.hasLocation(barangay)) {
                    throw new IllegalArgumentException(
                            "Barangay not found in road graph: " + barangay);
                }

                // Add shelter as a graph location.
                graph.addLocation(new Location(
                        shelterId,
                        name,
                        barangay,
                        LocationType.SHELTER
                ));

                // Add a simulated connector road.
                graph.addRoad(new Road(
                        "R-" + shelterId,
                        barangay,
                        shelterId,
                        0.1,
                        "LOW",
                        true,
                        "SIMULATED"
                ));

            } catch (IllegalArgumentException e) {
                System.out.println(
                        "Skipped shelter row " + (i + 1) + ": "
                        + e.getMessage());
            }
        }
    }

    // Add a barangay as a graph location if it does not exist.
    private static void addBarangayIfMissing(
            EvacuationGraph graph,
            String name) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Road node cannot be empty.");
        }

        if (!graph.hasLocation(name)) {
            graph.addLocation(new Location(
                    name,
                    name,
                    name,
                    LocationType.BARANGAY
            ));
        }
    }

    // Convert YES/NO into a boolean.
    private static boolean parseAccessibility(String value) {

        if (value.equalsIgnoreCase("YES")) {
            return true;
        }

        if (value.equalsIgnoreCase("NO")) {
            return false;
        }

        throw new IllegalArgumentException(
                "Accessibility must be YES or NO: " + value);
    }

    // Temporary graph loading test.
    public static void main(String[] args) {

        EvacuationGraph graph = new EvacuationGraph();

        try {
            loadRoads(
                    graph,
                    "docs/sample-data/sample_road_graph_SIMULATED.csv"
            );

            loadShelters(
                    graph,
                    "docs/sample-data/sample_shelters_SIMULATED.csv"
            );

        } catch (IOException e) {
            System.out.println(
                    "Cannot read file: " + e.getMessage());
            return;
        }

        System.out.println("\n--- EVACUATION GRAPH TEST ---");

        // Display the graph connections.
        graph.printMap();

        System.out.println("\nBFS: " + graph.bfs("Umapad"));
        System.out.println("DFS: " + graph.dfs("Umapad"));
    }
}
