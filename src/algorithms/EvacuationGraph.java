package algorithms;

import classes.Location;
import classes.Road;
import enums.LocationType;
import java.util.ArrayList;

public class EvacuationGraph {

    private ArrayList<Location> locations = new ArrayList<>();
    // roads.get(i) holds the roads connected to locations.get(i)
    private ArrayList<ArrayList<Road>> roads = new ArrayList<>();

    public void addLocation(Location location) {
        if (findIndex(location.getLocationId()) != -1) {
            throw new IllegalArgumentException("Duplicate location.");
        }
        locations.add(location);
        roads.add(new ArrayList<>());
    }

    // Roads are two-way, so the same road is listed at both ends
    public void addRoad(Road road) {
        int start = findIndex(road.getStartLocationId());
        int end = findIndex(road.getEndLocationId());
        if (start == -1 || end == -1) {
            throw new IllegalArgumentException("Location not found.");
        }
        roads.get(start).add(road);
        roads.get(end).add(road);
    }

    public boolean hasLocation(String locationId) {
        return findIndex(locationId) != -1;
    }

    // BFS: visit the nearest locations first (fewest roads), using a queue
    public ArrayList<String> bfs(String startId) {
        int first = findIndex(startId);
        if (first == -1) {
            throw new IllegalArgumentException("Start location not found.");
        }

        ArrayList<String> order = new ArrayList<>();
        boolean[] visited = new boolean[locations.size()];

        // Simple array queue. Each location enters only once, so it never overflows.
        int[] queue = new int[locations.size()];
        int front = 0;
        int rear = 0;

        queue[rear++] = first;      // enqueue
        visited[first] = true;

        while (front < rear) {      // while the queue is not empty
            int current = queue[front++];    // dequeue
            order.add(locations.get(current).getLocationId());

            for (Road road : roads.get(current)) {
                int next = otherEnd(road, current);
                if (road.isPassable() && !visited[next]) {
                    visited[next] = true;
                    queue[rear++] = next;
                }
            }
        }
        return order;
    }

    // DFS: follow one path as far as possible, then go back (recursion)
    public ArrayList<String> dfs(String startId) {
        int first = findIndex(startId);
        if (first == -1) {
            throw new IllegalArgumentException("Start location not found.");
        }

        ArrayList<String> order = new ArrayList<>();
        dfsVisit(first, new boolean[locations.size()], order);
        return order;
    }

    private void dfsVisit(int current, boolean[] visited, ArrayList<String> order) {
        visited[current] = true;
        order.add(locations.get(current).getLocationId());

        for (Road road : roads.get(current)) {
            int next = otherEnd(road, current);
            if (road.isPassable() && !visited[next]) {
                dfsVisit(next, visited, order);
            }
        }
    }

    // Given a road and one end of it, return the location at the other end
    private int otherEnd(Road road, int current) {
        int start = findIndex(road.getStartLocationId());
        if (start == current) {
            return findIndex(road.getEndLocationId());
        }
        return start;
    }

    // Returns -1 if the location is not in the graph
    private int findIndex(String locationId) {
        for (int i = 0; i < locations.size(); i++) {
            if (locations.get(i).getLocationId().equals(locationId)) {
                return i;
            }
        }
        return -1;
    }

    // Temporary test
    public static void main(String[] args) {
        EvacuationGraph graph = new EvacuationGraph();
        String[] ids = {"Umapad", "Tipolo", "Maguikay", "Tabok", "Tingub", "Paknaan", "Canduman"};
        for (String id : ids) {
            graph.addLocation(new Location(id, id, id, LocationType.BARANGAY));
        }
        graph.addRoad(new Road("E001", "Umapad", "Tipolo", 2.4, 25, true));
        graph.addRoad(new Road("E002", "Tipolo", "Maguikay", 2.1, 50, true));
        graph.addRoad(new Road("E003", "Maguikay", "Tabok", 1.8, 25, true));
        graph.addRoad(new Road("E004", "Tabok", "Tingub", 2.7, 50, true));
        graph.addRoad(new Road("E005", "Umapad", "Paknaan", 1.9, 75, false));
        graph.addRoad(new Road("E006", "Paknaan", "Canduman", 3.2, 50, true));
        graph.addRoad(new Road("E007", "Canduman", "Tingub", 2.5, 25, true));
        graph.addRoad(new Road("E008", "Tipolo", "Tabok", 2.9, 75, false));
        graph.addRoad(new Road("E009", "Maguikay", "Canduman", 3.0, 50, true));

        System.out.println("BFS: " + graph.bfs("Umapad"));
        System.out.println("DFS: " + graph.dfs("Umapad"));
        try {
            graph.bfs("Nowhere");
        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }
    }
}
