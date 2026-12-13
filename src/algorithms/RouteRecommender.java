
package algorithms;

import classes.Location;
import classes.Road;
import enums.LocationType;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

// Recommends an evacuation route using A* Search.
//
// g(n) = actual score from the starting location
// h(n) = estimated remaining distance to the destination
// f(n) = g(n) + h(n)
//
// Road score = distance x risk weight.
// A* explores the location with the lowest estimated total score.
// Blocked roads are ignored.

public class RouteRecommender {

    public static final double LOW_RISK_WEIGHT = 1.0;
    public static final double MEDIUM_RISK_WEIGHT = 2.0;
    public static final double HIGH_RISK_WEIGHT = 3.0;

    // Stores a route and its evaluation values.
    public static class Route {

        private final ArrayList<String> path;
        private final double distanceKm;
        private final double score;
        private final String highestRisk;

        Route(ArrayList<String> path, double distanceKm,
              double score, String highestRisk) {

            this.path = path;
            this.distanceKm = distanceKm;
            this.score = score;
            this.highestRisk = highestRisk;
        }

        public ArrayList<String> getPath() {
            return new ArrayList<>(path);
        }

        public int getRoadCount() {
            return path.size() - 1;
        }

        public double getDistanceKm() {
            return distanceKm;
        }

        public String getHighestRisk() {
            return highestRisk;
        }

        public double getScore() {
            return score;
        }
    }

    // A location waiting to be explored by A*.
    private static class SearchNode {

        int location;
        double gScore;
        double fScore;

        SearchNode(int location, double gScore, double fScore) {
            this.location = location;
            this.gScore = gScore;
            this.fScore = fScore;
        }
    }

    private final EvacuationGraph graph;

    public RouteRecommender(EvacuationGraph graph) {

        if (graph == null) {
            throw new IllegalArgumentException("Graph cannot be null.");
        }

        this.graph = graph;
    }

    // Converts a risk level into its weight.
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

    // Calculates the score of one road.
    public static double roadScore(Road road) {

        if (road == null) {
            throw new IllegalArgumentException("Road cannot be null.");
        }

        return road.getDistanceKm() * riskWeight(road.getRiskLevel());
    }

    // Best-scoring route to any reachable shelter.
    public Route recommendToNearestShelter(String startId) {
        return aStar(startId, null);
    }

    // Best-scoring route to a specific location.
    public Route recommendTo(String startId, String destinationId) {

        if (!graph.hasLocation(destinationId)) {
            throw new IllegalArgumentException(
                    "Destination location not found.");
        }

        return aStar(startId, destinationId);
    }

    // A* Search.
    // If destinationId is null, any shelter is the goal.
    private Route aStar(String startId, String destinationId) {

        ArrayList<Location> places = graph.getLocations();

        int start = indexOf(places, startId);

        if (start == -1) {
            throw new IllegalArgumentException(
                    "Start location not found.");
        }

        int size = places.size();

        boolean[] goals = new boolean[size];

        // Mark the destination or all shelters as goals.
        for (int i = 0; i < size; i++) {

            if (destinationId != null) {
                goals[i] = places.get(i).getLocationId()
                        .equals(destinationId);
            } else {
                goals[i] = places.get(i).getLocationType()
                        == LocationType.SHELTER;
            }
        }

        // Calculate estimated remaining road connections.
        int[] remainingHops = getRemainingHops(places, goals);

        // Find the minimum accessible road distance.
        double minimumRoadDistance =
                getMinimumRoadDistance(places);

        double[] gScore = new double[size];
        int[] previous = new int[size];
        Road[] previousRoad = new Road[size];

        Arrays.fill(gScore, Double.POSITIVE_INFINITY);
        Arrays.fill(previous, -1);

        // The PriorityQueue explores the lowest fScore first.
        PriorityQueue<SearchNode> open = new PriorityQueue<>(
                (a, b) -> Double.compare(a.fScore, b.fScore));

        gScore[start] = 0;

        open.add(new SearchNode(
                start,
                0,
                heuristic(start, remainingHops, minimumRoadDistance)));

        while (!open.isEmpty()) {

            SearchNode current = open.poll();

            int currentIndex = current.location;

            // Ignore outdated entries in the PriorityQueue.
            if (current.gScore > gScore[currentIndex]) {
                continue;
            }

            // A* has reached a goal.
            if (goals[currentIndex]) {

                return buildRoute(
                        places,
                        currentIndex,
                        previous,
                        previousRoad,
                        gScore[currentIndex]);
            }

            String currentId =
                    places.get(currentIndex).getLocationId();

            // Explore the roads connected to this location.
            for (Road road : graph.getConnectedRoads(currentId)) {

                // Do not use blocked roads.
                if (!road.isAccessible()) {
                    continue;
                }

                int next = otherEnd(places, road, currentIndex);

                if (next == -1) {
                    continue;
                }

                // Actual score from start to the next location.
                double newG =
                        gScore[currentIndex] + roadScore(road);

                // Update only if this path is better.
                if (newG < gScore[next]) {

                    gScore[next] = newG;

                    previous[next] = currentIndex;
                    previousRoad[next] = road;

                    double h = heuristic(
                            next,
                            remainingHops,
                            minimumRoadDistance);

                    // Estimated total score = actual + estimated remaining.
                    open.add(new SearchNode(
                            next,
                            newG,
                            newG + h));
                }
            }
        }

        // No reachable destination.
        return null;
    }

    // Estimates the remaining route score.
    //
    // Minimum number of remaining roads x
    // minimum accessible road distance.
    //
    // This is a lower-bound heuristic because risk weights
    // are always 1 or greater.
    private double heuristic(
            int location,
            int[] remainingHops,
            double minimumRoadDistance) {

        if (remainingHops[location] == Integer.MAX_VALUE) {
            return 0;
        }

        return remainingHops[location] * minimumRoadDistance;
    }

    // Calculates the minimum number of accessible road connections
    // from every location to the nearest goal using BFS.
    private int[] getRemainingHops(
            ArrayList<Location> places,
            boolean[] goals) {

        int size = places.size();

        int[] hops = new int[size];

        Arrays.fill(hops, Integer.MAX_VALUE);

        ArrayList<Integer> queue = new ArrayList<>();

        // Begin BFS from all goal locations.
        for (int i = 0; i < size; i++) {

            if (goals[i]) {
                hops[i] = 0;
                queue.add(i);
            }
        }

        int front = 0;

        while (front < queue.size()) {

            int current = queue.get(front++);

            String currentId =
                    places.get(current).getLocationId();

            for (Road road : graph.getConnectedRoads(currentId)) {

                if (!road.isAccessible()) {
                    continue;
                }

                int next = otherEnd(places, road, current);

                if (next == -1 || hops[next] != Integer.MAX_VALUE) {
                    continue;
                }

                hops[next] = hops[current] + 1;

                queue.add(next);
            }
        }

        return hops;
    }

    // Finds the smallest distance among accessible roads.
    private double getMinimumRoadDistance(
            ArrayList<Location> places) {

        double minimum = Double.POSITIVE_INFINITY;

        for (Location place : places) {

            for (Road road :
                    graph.getConnectedRoads(place.getLocationId())) {

                if (road.isAccessible()) {
                    minimum = Math.min(
                            minimum,
                            road.getDistanceKm());
                }
            }
        }

        if (minimum == Double.POSITIVE_INFINITY) {
            return 0;
        }

        return minimum;
    }

    // Reconstructs the route after A* reaches the destination.
    private Route buildRoute(
            ArrayList<Location> places,
            int goal,
            int[] previous,
            Road[] previousRoad,
            double totalScore) {

        ArrayList<String> path = new ArrayList<>();
        ArrayList<Road> routeRoads = new ArrayList<>();

        int current = goal;

        while (current != -1) {

            path.add(0, places.get(current).getLocationId());

            if (previousRoad[current] != null) {
                routeRoads.add(0, previousRoad[current]);
            }

            current = previous[current];
        }

        double distance = 0;
        String highestRisk = "NONE";

        for (Road road : routeRoads) {

            distance += road.getDistanceKm();

            if (highestRisk.equals("NONE")
                    || riskWeight(road.getRiskLevel())
                    > riskWeight(highestRisk)) {

                highestRisk = road.getRiskLevel();
            }
        }

        return new Route(
                path,
                distance,
                totalScore,
                highestRisk);
    }

    // Finds the opposite endpoint of a road.
    private int otherEnd(
            ArrayList<Location> places,
            Road road,
            int current) {

        String currentId =
                places.get(current).getLocationId();

        if (road.getStartLocationId().equals(currentId)) {
            return indexOf(places, road.getEndLocationId());
        }

        return indexOf(places, road.getStartLocationId());
    }

    // Finds a location index.
    private int indexOf(
            ArrayList<Location> places,
            String id) {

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

    // Displays the recommended route.
    public static void printRoute(Route route) {

        if (route == null) {
            System.out.println("No route found.");
            return;
        }

        System.out.println("Recommended route: "
                + String.join(" -> ", route.getPath()));

        System.out.println("Roads used       : "
                + route.getRoadCount());

        System.out.println("Total distance   : "
                + String.format("%.1f", route.getDistanceKm())
                + " km");

        System.out.println("Highest risk     : "
                + route.getHighestRisk());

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

        RouteRecommender recommender =
                new RouteRecommender(graph);

        String[] starts = {"Tipolo", "Paknaan", "Canduman"};

        for (String start : starts) {

            System.out.println("\n--- From " + start + " ---");

            printRoute(
                    recommender.recommendToNearestShelter(start));
        }
    }
}
