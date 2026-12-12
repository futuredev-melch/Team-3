package algorithms;

import classes.Location;
import classes.Road;
import enums.LocationType;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class GraphLoader {

    // Columns: edge_id, start_node, end_node, distance_km, risk_level, accessible, data_status
    public static void loadRoads(EvacuationGraph graph, String file) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(file));

        for (int i = 1; i < lines.size(); i++) {          // i = 1 skips the header row
            if (lines.get(i).isBlank()) {
                continue;
            }
            String[] col = lines.get(i).split(",", -1);

            try {
                if (col.length < 6) {
                    throw new IllegalArgumentException("Not enough columns.");
                }
                String roadId = col[0].trim();
                String start = col[1].trim();
                String end = col[2].trim();
                double distance = Double.parseDouble(col[3].trim());
                double risk = riskScore(col[4].trim());
                boolean passable = col[5].trim().equalsIgnoreCase("YES");

                addBarangayIfMissing(graph, start);
                addBarangayIfMissing(graph, end);
                graph.addRoad(new Road(roadId, start, end, distance, risk, passable));

            } catch (IllegalArgumentException e) {         // also catches a bad number
                System.out.println("Skipped road row " + (i + 1) + ": " + e.getMessage());
            }
        }
    }

    // Columns: shelter_id, name, barangay, capacity, current_occupancy, ...
    // Each shelter becomes its own location, joined to its barangay by a short road.
    public static void loadShelters(EvacuationGraph graph, String file) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(file));

        for (int i = 1; i < lines.size(); i++) {
            if (lines.get(i).isBlank()) {
                continue;
            }
            String[] col = lines.get(i).split(",", -1);

            try {
                if (col.length < 3) {
                    throw new IllegalArgumentException("Not enough columns.");
                }
                String shelterId = col[0].trim();
                String name = col[1].trim();
                String barangay = col[2].trim();

                if (!graph.hasLocation(barangay)) {
                    throw new IllegalArgumentException("Barangay not in the road graph: " + barangay);
                }
                graph.addLocation(new Location(shelterId, name, barangay, LocationType.SHELTER));
                graph.addRoad(new Road("R-" + shelterId, barangay, shelterId, 0.1, 0, true));

            } catch (IllegalArgumentException e) {
                System.out.println("Skipped shelter row " + (i + 1) + ": " + e.getMessage());
            }
        }
    }

    private static void addBarangayIfMissing(EvacuationGraph graph, String name) {
        if (!graph.hasLocation(name)) {
            graph.addLocation(new Location(name, name, name, LocationType.BARANGAY));
        }
    }

    // Road risk is 0 to 100, so the words become numbers
    private static double riskScore(String level) {
        if (level.equalsIgnoreCase("LOW")) return 25;
        if (level.equalsIgnoreCase("MEDIUM")) return 50;
        if (level.equalsIgnoreCase("HIGH")) return 75;
        throw new IllegalArgumentException("Unknown risk level: " + level);
    }

    // Temporary test
    public static void main(String[] args) {
        EvacuationGraph graph = new EvacuationGraph();
        try {
            loadRoads(graph, "docs/sample-data/sample_road_graph_SIMULATED.csv");
            loadShelters(graph, "docs/sample-data/sample_shelters_SIMULATED.csv");
        } catch (IOException e) {
            System.out.println("Cannot read file: " + e.getMessage());
            return;
        }
        System.out.println("BFS: " + graph.bfs("Umapad"));
        System.out.println("DFS: " + graph.dfs("Umapad"));
    }
}