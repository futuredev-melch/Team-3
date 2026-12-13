
package algorithms;

import classes.Location;
import classes.Road;
import enums.LocationType;

import java.util.ArrayList;

public class EvacuationGraph {

    private ArrayList<Location> locations = new ArrayList<>();
    private ArrayList<ArrayList<Road>> roads = new ArrayList<>();

    // Add a location to the graph.
    public void addLocation(Location location) {

        if (location == null) {
            throw new IllegalArgumentException(
                    "Location cannot be null.");
        }

        if (findIndex(location.getLocationId()) != -1) {
            throw new IllegalArgumentException(
                    "Duplicate location.");
        }

        locations.add(location);
        roads.add(new ArrayList<>());
    }

    // Add a two-way road connection.
    public void addRoad(Road road) {

        if (road == null) {
            throw new IllegalArgumentException(
                    "Road cannot be null.");
        }

        int start = findIndex(road.getStartLocationId());
        int end = findIndex(road.getEndLocationId());

        if (start == -1 || end == -1) {
            throw new IllegalArgumentException(
                    "Location not found.");
        }

        // Prevent adding the same road twice.
        for (Road existing : roads.get(start)) {
            if (existing.getRoadId().equals(road.getRoadId())) {
                throw new IllegalArgumentException(
                        "Duplicate road.");
            }
        }

        roads.get(start).add(road);
        roads.get(end).add(road);
    }

    // Check whether a location exists.
    public boolean hasLocation(String locationId) {
        return findIndex(locationId) != -1;
    }

    // Retrieve all locations.
    public ArrayList<Location> getLocations() {
        return new ArrayList<>(locations);
    }

    // Retrieve one location using its ID.
    public Location getLocation(String locationId) {

        int index = findIndex(locationId);

        if (index == -1) {
            return null;
        }

        return locations.get(index);
    }

    // Retrieve roads connected to a location.
    public ArrayList<Road> getConnectedRoads(String locationId) {

        int index = findIndex(locationId);

        if (index == -1) {
            throw new IllegalArgumentException(
                    "Location not found.");
        }

        return new ArrayList<>(roads.get(index));
    }

    // Count unique roads.
    public int getRoadCount() {

        int count = 0;

        for (ArrayList<Road> connected : roads) {
            count += connected.size();
        }

        return count / 2;
    }

    // BFS: Visit locations level by level using a queue.
    public ArrayList<String> bfs(String startId) {

        int first = findIndex(startId);

        if (first == -1) {
            throw new IllegalArgumentException(
                    "Start location not found.");
        }

        ArrayList<String> order = new ArrayList<>();
        boolean[] visited = new boolean[locations.size()];

        int[] queue = new int[locations.size()];
        int front = 0;
        int rear = 0;

        queue[rear++] = first;
        visited[first] = true;

        while (front < rear) {

            int current = queue[front++];

            order.add(locations.get(current).getLocationId());

            for (Road road : roads.get(current)) {

                int next = otherEnd(road, current);

                if (road.isAccessible() && !visited[next]) {
                    visited[next] = true;
                    queue[rear++] = next;
                }
            }
        }

        return order;
    }

    // DFS: Explore one path deeply before backtracking.
    public ArrayList<String> dfs(String startId) {

        int first = findIndex(startId);

        if (first == -1) {
            throw new IllegalArgumentException(
                    "Start location not found.");
        }

        ArrayList<String> order = new ArrayList<>();

        dfsVisit(
                first,
                new boolean[locations.size()],
                order
        );

        return order;
    }

    private void dfsVisit(
            int current,
            boolean[] visited,
            ArrayList<String> order) {

        visited[current] = true;

        order.add(locations.get(current).getLocationId());

        for (Road road : roads.get(current)) {

            int next = otherEnd(road, current);

            if (road.isAccessible() && !visited[next]) {
                dfsVisit(next, visited, order);
            }
        }
    }

    // Find the opposite endpoint of a road.
    private int otherEnd(Road road, int current) {

        int start = findIndex(road.getStartLocationId());

        if (start == current) {
            return findIndex(road.getEndLocationId());
        }

        return start;
    }

    // Find a location index. Returns -1 if not found.
    private int findIndex(String locationId) {

        if (locationId == null) {
            return -1;
        }

        for (int i = 0; i < locations.size(); i++) {

            if (locations.get(i).getLocationId()
                    .equals(locationId)) {
                return i;
            }
        }

        return -1;
    }

    // Display all locations and their connected roads.
    public void printMap() {

        System.out.println("\n===== EVACUATION GRAPH MAP =====");

        for (int i = 0; i < locations.size(); i++) {

            System.out.print(
                    locations.get(i).getLocationId() + " -> ");

            for (Road road : roads.get(i)) {

                int next = otherEnd(road, i);

                System.out.print(
                        locations.get(next).getLocationId());

                if (!road.isAccessible()) {
                    System.out.print(" [BLOCKED]");
                }

                System.out.print(" | ");
            }

            System.out.println();
        }
    }

    // Temporary test.
    public static void main(String[] args) {

        EvacuationGraph graph = new EvacuationGraph();

        String[] ids = {
            "Umapad", "Tipolo", "Maguikay",
            "Tabok", "Tingub", "Paknaan", "Canduman"
        };

        for (String id : ids) {
            graph.addLocation(
                    new Location(
                            id, id, id, LocationType.BARANGAY
                    )
            );
        }

        graph.addRoad(new Road(
                "E001", "Umapad", "Tipolo",
                2.4, "LOW", true, "SIMULATED"));

        graph.addRoad(new Road(
                "E002", "Tipolo", "Maguikay",
                2.1, "MEDIUM", true, "SIMULATED"));

        graph.addRoad(new Road(
                "E003", "Maguikay", "Tabok",
                1.8, "LOW", true, "SIMULATED"));

        graph.addRoad(new Road(
                "E004", "Tabok", "Tingub",
                2.7, "MEDIUM", true, "SIMULATED"));

        graph.addRoad(new Road(
                "E005", "Umapad", "Paknaan",
                1.9, "HIGH", false, "SIMULATED"));

        graph.addRoad(new Road(
                "E006", "Paknaan", "Canduman",
                3.2, "MEDIUM", true, "SIMULATED"));

        graph.addRoad(new Road(
                "E007", "Canduman", "Tingub",
                2.5, "LOW", true, "SIMULATED"));

        graph.addRoad(new Road(
                "E008", "Tipolo", "Tabok",
                2.9, "HIGH", false, "SIMULATED"));

        graph.addRoad(new Road(
                "E009", "Maguikay", "Canduman",
                3.0, "MEDIUM", true, "SIMULATED"));

        System.out.println("========== GRAPH TEST ==========");

        graph.printMap();

        System.out.println("Locations: " + graph.getLocations().size());
        System.out.println("Roads: " + graph.getRoadCount());
        System.out.println("Umapad: " + graph.getLocation("Umapad").getLocationId());
        System.out.println("Umapad connections: " + graph.getConnectedRoads("Umapad").size());

        System.out.println("BFS: " + graph.bfs("Umapad"));
        System.out.println("DFS: " + graph.dfs("Umapad"));

        try {
            graph.bfs("Nowhere");
        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }
    }
}
