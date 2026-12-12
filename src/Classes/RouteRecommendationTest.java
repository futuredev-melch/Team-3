/** Lightweight tests; no external testing library is required. Run with java -ea RouteRecommendationTest. */
public class RouteRecommendationTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static void expectIllegalArgument(Runnable action, String message) {
        try {
            action.run();
            throw new AssertionError("Expected IllegalArgumentException: " + message);
        } catch (IllegalArgumentException expected) {
            // Expected.
        }
    }

    public static void main(String[] args) {
        RouteRecommendation graph = new RouteRecommendation();
        graph.addRoad("A", "B", 2.0, 1, false);
        graph.addRoad("B", "D", 2.0, 1, false);
        graph.addRoad("A", "C", 1.0, 5, false);
        graph.addRoad("C", "D", 1.0, 5, false);

        RouteRecommendation.RouteResult result = graph.recommendRoute("A", "D");
        check(result != null, "A route should exist");
        check(result.getPath().toString().equals("[A, B, D]"), "Lower-risk route should win");
        check(Math.abs(result.getTotalDistanceKm() - 4.0) < 0.0001, "Distance should be 4 km");
        check(Math.abs(result.getTotalRiskCost() - 4.0) < 0.0001, "Risk cost should be 4");

        RouteRecommendation blocked = new RouteRecommendation();
        blocked.addRoad("A", "B", 1.0, 1, true);
        check(blocked.recommendRoute("A", "B") == null, "Blocked road must not be used");

        RouteRecommendation same = new RouteRecommendation();
        same.addLocation("A");
        RouteRecommendation.RouteResult sameResult = same.recommendRoute("A", "A");
        check(sameResult.getPath().toString().equals("[A]"), "Same start and end should return one location");
        check(sameResult.getTotalScore() == 0.0, "Same start and end should have zero cost");

        expectIllegalArgument(() -> graph.recommendRoute("Missing", "D"), "unknown location");
        expectIllegalArgument(() -> graph.addRoad("A", "X", 0.0, 1, false), "zero distance");
        expectIllegalArgument(() -> graph.addRoad("A", "X", 1.0, 6, false), "invalid risk");
        expectIllegalArgument(() -> graph.addRoad("A", "X", Double.NaN, 1, false), "NaN distance");

        System.out.println("All RouteRecommendation tests passed.");
    }
}
