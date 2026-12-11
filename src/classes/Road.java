
package classes;

public class Road {

    // Road information
    private String roadId;
    private String startLocationId;
    private String endLocationId;
    private double distanceKm;
    private double riskScore;
    private boolean passable;

    // Constructor
    public Road(String roadId,
                String startLocationId,
                String endLocationId,
                double distanceKm,
                double riskScore,
                boolean passable) {

        if (roadId == null || roadId.trim().isEmpty()) {
            throw new IllegalArgumentException("Road ID is required.");
        }

        if (startLocationId == null || startLocationId.trim().isEmpty()
                || endLocationId == null || endLocationId.trim().isEmpty()) {
            throw new IllegalArgumentException("Location IDs are required.");
        }

        if (startLocationId.equals(endLocationId)) {
            throw new IllegalArgumentException("Road must connect two different locations.");
        }

        if (distanceKm <= 0) {
            throw new IllegalArgumentException("Distance must be greater than zero.");
        }

        if (riskScore < 0 || riskScore > 100) {
            throw new IllegalArgumentException("Risk score must be between 0 and 100.");
        }

        this.roadId = roadId;
        this.startLocationId = startLocationId;
        this.endLocationId = endLocationId;
        this.distanceKm = distanceKm;
        this.riskScore = riskScore;
        this.passable = passable;
    }

    // Getters
    public String getRoadId() {
        return roadId;
    }

    public String getStartLocationId() {
        return startLocationId;
    }

    public String getEndLocationId() {
        return endLocationId;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public double getRiskScore() {
        return riskScore;
    }

    public boolean isPassable() {
        return passable;
    }

    // Update road passability
    public void setPassable(boolean passable) {
        this.passable = passable;
    }

    // Display road information
    @Override
    public String toString() {
        return "Road ID: " + roadId +
               "\nStarting Location: " + startLocationId +
               "\nEnding Location: " + endLocationId +
               "\nDistance: " + distanceKm + " km" +
               "\nRisk Score: " + riskScore +
               "\nPassable: " + passable;
    }
}
