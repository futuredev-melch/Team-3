package algorithms;

import classes.Location;
import classes.Road;
import enums.LocationType;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;

// Recommends the best evacuation route.
//
// Heuristic: every road gets a score = distance (km) x risk weight.
// A longer but safer road can beat a shorter but riskier one.
// The route with the LOWEST total score is recommended.
// Blocked roads (accessible = false) are never used.
public class RouteRecommender {

    // How much each risk level multiplies the distance.
    // Change these numbers to change how much risk matters.
    public static final double LOW_RISK_WEIGHT = 1.0;
    public static final double MEDIUM_RISK_WEIGHT = 2.0;
    public static final double HIGH_RISK_WEIGHT = 3.0;

    // Result of a recommendation.
    public static class Route {

        private final ArrayList<String> path;
        private final double distanceKm;
        private final double score;

        Route(ArrayList<String> path, double distanceKm, double score) {
            this.path = path;
            this.distanceKm = distanceKm;
            this.score = score;
        }

        // Location IDs from start to destination.
        public ArrayList<String> getPath() {
            return new ArrayList<>(path);
        }

        public double getDistanceKm() {
            return distanceKm;
        }

        // Total heuristic score (lower is better).
        public double getScore() {
            return score;
        }
    }

    // One entry in the priority queue.
    private static class Step {

        final int index;
        final double score;

        Step(int index, double score) {
            this.index = index;
            this.score = score;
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

    // The heuristic: distance multiplied by the risk weight.
    public static double roadScore(Road road) {

        if (road == null) {
            throw new IllegalArgumentException("Road cannot be null.");
        }

        return road.getDistanceKm() * riskWeight(road.getRiskLevel());
    }

    // Best route from a location to the best reachable shelter.
    // Returns null if no shelter can be reached.
    public Route recommendToNearestShelter(String startId) {
        return search(startId, null);
    }

    // Best route between two specific locations.
    // Returns null if the destination cannot be reached.
    public Route recommendTo(String startId, String destinationId) {

        if (!graph.hasLocation(destinationId)) {
            throw new IllegalArgumentException(
                    "Destination location not found.");
        }

        return search(startId, destinationId);
    }

    // Dijkstra's algorithm using Java's PriorityQueue.
    // destinationId == null means "stop at the first shelter".
    private Route search(String startId, String destinationId) {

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

        int count = places.size();

        double[] bestScore = new double[count];
        double[] distance = new double[count];
        int[] previous = new int[count];
        boolean[] done = new boolean[count];

        for (int i = 0; i < count; i++) {
            bestScore[i] = Double.MAX_VALUE;
            previous[i] = -1;
        }

        bestScore[start] = 0;

        // The Comparator keeps the lowest score at the front.
        PriorityQueue<Step> queue = new PriorityQueue<>(
                (a, b) -> Double.compare(a.score, b.score));

        queue.add(new Step(start, 0));

        while (!queue.isEmpty()) {

            Step step = queue.poll();
            int current = step.index;

            if (done[current]) {
                continue;
            }

            done[current] = true;

            if (isTarget(places, current, goal)) {
                return buildRoute(
                        places, previous, distance, bestScore, current);
            }

            String currentId = places.get(current).getLocationId();

            for (Road road : graph.getConnectedRoads(currentId)) {

                if (!road.isAccessible()) {
                    continue;
                }

                int next = otherEnd(places, road, current);

                if (next == -1 || done[next]) {
                    continue;
                }

                double newScore = bestScore[current] + roadScore(road);

                if (newScore < bestScore[next]) {
                    bestScore[next] = newScore;
                    distance[next] = distance[current]
                            + road.getDistanceKm();
                    previous[next] = current;
                    queue.add(new Step(next, newScore));
                }
            }
        }

        return null;
    }

    // Is this location where we want to stop?
    private boolean isTarget(
            ArrayList<Location> places, int index, int goal) {

        if (goal != -1) {
            return index == goal;
        }

        return places.get(index).getLocationType()
                == LocationType.SHELTER;
    }

    // Follow the "previous" links backwards to build the path.
    private Route buildRoute(
            ArrayList<Location> places,
            int[] previous,
            double[] distance,
            double[] bestScore,
            int end) {

        ArrayList<String> path = new ArrayList<>();

        for (int at = end; at != -1; at = previous[at]) {
            path.add(places.get(at).getLocationId());
        }

        Collections.reverse(path);

        return new Route(path, distance[end], bestScore[end]);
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

    // Display a recommended route.
    public static void printRoute(Route route) {

        if (route == null) {
            System.out.println("No safe route found.");
            return;
        }

        System.out.println("Recommended route: "
                + String.join(" -> ", route.getPath()));
        System.out.println("Total distance   : "
                + String.format("%.1f", route.getDistanceKm()) + " km");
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
    }
}
