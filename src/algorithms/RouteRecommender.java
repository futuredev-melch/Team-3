package algorithms;

import classes.Location;
import classes.Road;
import enums.LocationType;

import java.io.IOException;
import java.util.ArrayList;
import java.util.PriorityQueue;

// Recommends an evacuation route by EVALUATING possible routes.
//
// Steps:
//   1. Retrieve route information from the graph (locations and roads).
//   2. Find every possible route from the start to a shelter.
//      A route never visits the same place twice, and blocked
//      roads (accessible = false) are never used.
//   3. Evaluate each route with a HEURISTIC score:
//          road score  = distance (km) x risk weight
//          route score = sum of the road scores
//      Lower is better. A longer but safer route can beat a shorter
//      but riskier one.
//   4. Rank the routes in a PriorityQueue (ordered by a Comparator on
//      the score) and recommend the best one.
//   5. Display the recommended route and its evaluation values.
public class RouteRecommender {

    // How much each risk level multiplies the distance.
    // Change these numbers to change how much risk matters.
    public static final double LOW_RISK_WEIGHT = 1.0;
    public static final double MEDIUM_RISK_WEIGHT = 2.0;
    public static final double HIGH_RISK_WEIGHT = 3.0;

    // Routes longer than this many roads are not considered.
    // This keeps the search small on bigger graphs.
    public static final int MAX_ROADS = 12;

    // A route and its evaluation values.
    public static class Route {

        private final ArrayList<String> path;
        private final double distanceKm;
        private final double score;
        private final String highestRisk;

        Route(
                ArrayList<String> path,
                double distanceKm,
                double score,
                String highestRisk) {

            this.path = path;
            this.distanceKm = distanceKm;
            this.score = score;
            this.highestRisk = highestRisk;
        }

        // Location IDs from start to destination.
        public ArrayList<String> getPath() {
            return new ArrayList<>(path);
        }

        // Number of roads on the route.
        public int getRoadCount() {
            return path.size() - 1;
        }

        public double getDistanceKm() {
            return distanceKm;
        }

        // The riskiest road on the route: NONE, LOW, MEDIUM or HIGH.
        public String getHighestRisk() {
            return highestRisk;
        }

        // Total heuristic score (lower is better).
        public double getScore() {
            return score;
        }
    }

    private final EvacuationGraph graph;

    public RouteRecommender(EvacuationGraph graph) {

        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }

        this.graph = graph;
    }

    // Convert a risk level into its weight.
    public static double riskWeight(String riskLevel) {

        if ("LOW".equals(riskLevel)) {
            return LOW_RISK_WEIGHT;
        }

        if ("MEDIUM".equals(riskLevel)) {
            return MEDIUM_RISK_WEIGHT;
        }

        if ("HIGH".equals(riskLevel)) {
            return HIGH_RISK_WEIGHT;
        }

        throw new IllegalArgumentException(
                "Risk level must be LOW, MEDIUM, or HIGH.");
    }

    // The heuristic for one road: distance multiplied by risk weight.
    public static double roadScore(Road road) {

        if (road == null) {
            throw new IllegalArgumentException("Road cannot be null.");
        }

        return road.getDistanceKm() * riskWeight(road.getRiskLevel());
    }

    // Best route from a location to a shelter.
    // Returns null if no shelter can be reached.
    public Route recommendToNearestShelter(String startId) {
        return findRoutes(startId, null).poll();
    }

    // Best route between two specific locations.
    // Returns null if the destination cannot be reached.
    public Route recommendTo(String startId, String destinationId) {

        if (!graph.hasLocation(destinationId)) {
            throw new IllegalArgumentException(
                    "Destination location not found.");
        }

        return findRoutes(startId, destinationId).poll();
    }

    // Every possible route to a shelter, best route first.
    public ArrayList<Route> rankRoutesToShelters(String startId) {

        PriorityQueue<Route> found = findRoutes(startId, null);
        ArrayList<Route> ranked = new ArrayList<>();

        while (!found.isEmpty()) {
            ranked.add(found.poll());
        }

        return ranked;
    }

    // Collect every possible route into a PriorityQueue.
    // destinationId == null means "end at any shelter".
    private PriorityQueue<Route> findRoutes(
            String startId, String destinationId) {

        ArrayList<Location> places = graph.getLocations();

        int start = indexOf(places, startId);

        if (start == -1) {
            throw new IllegalArgumentException(
                    "Start location not found.");
        }

        int goal = -1;

        if (destinationId != null) {
            goal = indexOf(places, destinationId);
        }

        // The Comparator puts the lowest score at the front.
        // If scores tie, the shorter distance wins.
        PriorityQueue<Route> found = new PriorityQueue<>(
                (a, b) -> {
                    int byScore = Double.compare(a.score, b.score);

                    if (byScore != 0) {
                        return byScore;
                    }

                    return Double.compare(a.distanceKm, b.distanceKm);
                });

        collectRoutes(
                places,
                start,
                goal,
                new boolean[places.size()],
                new ArrayList<>(),
                0,
                0,
                "NONE",
                found);

        return found;
    }

    // DFS with backtracking: try every road, record each route that
    // reaches the target, then step back and try the next road.
    private void collectRoutes(
            ArrayList<Location> places,
            int current,
            int goal,
            boolean[] visited,
            ArrayList<String> path,
            double distance,
            double score,
            String highestRisk,
            PriorityQueue<Route> found) {

        visited[current] = true;
        path.add(places.get(current).getLocationId());

        if (isTarget(places, current, goal)) {

            // Evaluate this route and store it.
            found.add(new Route(
                    new ArrayList<>(path), distance, score, highestRisk));

        } else if (path.size() - 1 < MAX_ROADS) {

            String currentId = places.get(current).getLocationId();

            for (Road road : graph.getConnectedRoads(currentId)) {

                if (!road.isAccessible()) {
                    continue;
                }

                int next = otherEnd(places, road, current);

                if (next == -1 || visited[next]) {
                    continue;
                }

                collectRoutes(
                        places,
                        next,
                        goal,
                        visited,
                        path,
                        distance + road.getDistanceKm(),
                        score + roadScore(road),
                        higherRisk(highestRisk, road.getRiskLevel()),
                        found);
            }
        }

        // Backtrack so other routes can use this place.
        path.remove(path.size() - 1);
        visited[current] = false;
    }

    // Is this location where a route should end?
    private boolean isTarget(
            ArrayList<Location> places, int index, int goal) {

        if (goal != -1) {
            return index == goal;
        }

        return places.get(index).getLocationType()
                == LocationType.SHELTER;
    }

    // Return the riskier of two risk levels ("NONE" is the lowest).
    private String higherRisk(String current, String other) {

        if (current.equals("NONE")
                || riskWeight(other) > riskWeight(current)) {
            return other;
        }

        return current;
    }

    // Find the opposite endpoint of a road.
    private int otherEnd(
            ArrayList<Location> places, Road road, int current) {

        String currentId = places.get(current).getLocationId();

        if (road.getStartLocationId().equals(currentId)) {
            return indexOf(places, road.getEndLocationId());
        }

        return indexOf(places, road.getStartLocationId());
    }

    // Find a location index. Returns -1 if not found.
    private int indexOf(ArrayList<Location> places, String id) {

        if (id == null) {
            return -1;
        }

        for (int i = 0; i < places.size(); i++) {

            if (places.get(i).getLocationId().equals(id)) {
                return i;
            }
        }

        return -1;
    }

    // Display a route and its evaluation values.
    public static void printRoute(Route route) {

        if (route == null) {
            System.out.println("No safe route found.");
            return;
        }

        System.out.println("Recommended route: "
                + String.join(" -> ", route.getPath()));
        System.out.println("Roads used       : " + route.getRoadCount());
        System.out.println("Total distance   : "
                + String.format("%.1f", route.getDistanceKm()) + " km");
        System.out.println("Highest risk     : " + route.getHighestRisk());
        System.out.println("Route score      : "
                + String.format("%.1f", route.getScore())
                + " (lower is better)");
    }

    // Temporary demo.
    public static void main(String[] args) {

        EvacuationGraph graph = new EvacuationGraph();

        try {
            GraphLoader.loadRoads(
                    graph,
                    "docs/sample-data/sample_road_graph_SIMULATED.csv");

            GraphLoader.loadShelters(
                    graph,
                    "docs/sample-data/sample_shelters_SIMULATED.csv");

        } catch (IOException e) {
            System.out.println("Cannot read file: " + e.getMessage());
            return;
        }

        RouteRecommender recommender = new RouteRecommender(graph);

        String[] starts = {"Tipolo", "Paknaan", "Canduman"};

        for (String start : starts) {
            System.out.println("\n--- From " + start + " ---");
            printRoute(recommender.recommendToNearestShelter(start));
        }

        // Show how every possible route from Tipolo was ranked.
        System.out.println("\n--- All routes from Tipolo, best first ---");

        for (Route route : recommender.rankRoutesToShelters("Tipolo")) {
            System.out.println(
                    String.format("%.1f", route.getScore()) + "  "
                    + String.join(" -> ", route.getPath()));
        }
    }
}
