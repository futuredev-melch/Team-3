
package classes;

public class Road {

    // Road information
    private String roadId;
    private String startLocationId;
    private String endLocationId;
    private double distanceKm;
    private String riskLevel;
    private boolean accessible;
    private String dataStatus;

    // Constructor
    public Road(
            String roadId,
            String startLocationId,
            String endLocationId,
            double distanceKm,
            String riskLevel,
            boolean accessible,
            String dataStatus) {

        if (roadId == null || roadId.trim().isEmpty()) {
            throw new IllegalArgumentException("Road ID is required.");
        }

        if (startLocationId == null || startLocationId.trim().isEmpty()
                || endLocationId == null || endLocationId.trim().isEmpty()) {
            throw new IllegalArgumentException("Road nodes are required.");
        }

        if (startLocationId.equals(endLocationId)) {
            throw new IllegalArgumentException(
                    "Road must connect two different locations.");
        }

        if (distanceKm <= 0) {
            throw new IllegalArgumentException(
                    "Distance must be greater than zero.");
        }

        if (riskLevel == null ||
                !(riskLevel.equals("LOW")
                || riskLevel.equals("MEDIUM")
                || riskLevel.equals("HIGH"))) {
            throw new IllegalArgumentException(
                    "Risk level must be LOW, MEDIUM, or HIGH.");
        }

        if (dataStatus == null || dataStatus.trim().isEmpty()) {
            throw new IllegalArgumentException("Data status is required.");
        }

        this.roadId = roadId;
        this.startLocationId = startLocationId;
        this.endLocationId = endLocationId;
        this.distanceKm = distanceKm;
        this.riskLevel = riskLevel;
        this.accessible = accessible;
        this.dataStatus = dataStatus;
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

    public String getRiskLevel() {
        return riskLevel;
    }

    public boolean isAccessible() {
        return accessible;
    }

    public String getDataStatus() {
        return dataStatus;
    }

    // Compatibility method for existing graph code
    public boolean isPassable() {
        return accessible;
    }

    // Update accessibility
    public void setAccessible(boolean accessible) {
        this.accessible = accessible;
    }

    // Compatibility method for existing graph code
    public void setPassable(boolean passable) {
        this.accessible = passable;
    }

    // Display road information
    @Override
    public String toString() {
        return "ROAD INFORMATION\n" +
               "Road ID       : " + roadId + "\n" +
               "Starting Node : " + startLocationId + "\n" +
               "Ending Node   : " + endLocationId + "\n" +
               "Distance      : " + distanceKm + " km\n" +
               "Risk Level    : " + riskLevel + "\n" +
               "Accessible    : " + accessible + "\n" +
               "Data Status   : " + dataStatus;
    }
}
