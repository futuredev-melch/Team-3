package evacuation;

import java.util.Objects;

public class Models {

    public static class Household {
        private final int id;
        private final String headName;
        private final int members;
        private final int urgencyLevel; // 1 = highest urgency, 5 = lowest
        private String currentLocation;
        private String assignedShelter;

        public Household(int id, String headName, int members, int urgencyLevel, String currentLocation) {
            if (id <= 0) {
                throw new IllegalArgumentException("Household ID must be positive.");
            }
            if (headName == null || headName.isBlank()) {
                throw new IllegalArgumentException("Head of household name cannot be blank.");
            }
            if (members <= 0) {
                throw new IllegalArgumentException("Member count must be at least 1.");
            }
            if (urgencyLevel < 1 || urgencyLevel > 5) {
                throw new IllegalArgumentException("Urgency level must be between 1 (highest) and 5 (lowest).");
            }
            if (currentLocation == null || currentLocation.isBlank()) {
                throw new IllegalArgumentException("Current location cannot be blank.");
            }
            this.id = id;
            this.headName = headName.trim();
            this.members = members;
            this.urgencyLevel = urgencyLevel;
            this.currentLocation = currentLocation.trim();
            this.assignedShelter = "Unassigned";
        }

        public int getId() { return id; }
        public String getHeadName() { return headName; }
        public int getMembers() { return members; }
        public int getUrgencyLevel() { return urgencyLevel; }
        public String getCurrentLocation() { return currentLocation; }
        public String getAssignedShelter() { return assignedShelter; }

        public void setCurrentLocation(String currentLocation) {
            if (currentLocation == null || currentLocation.isBlank()) {
                throw new IllegalArgumentException("Location cannot be blank.");
            }
            this.currentLocation = currentLocation.trim();
        }

        public void setAssignedShelter(String assignedShelter) {
            this.assignedShelter = (assignedShelter == null || assignedShelter.isBlank())
                    ? "Unassigned"
                    : assignedShelter.trim();
        }

        @Override
        public String toString() {
            return String.format("Household[id=%d, head='%s', members=%d, urgency=%d, loc='%s', shelter='%s']",
                    id, headName, members, urgencyLevel, currentLocation, assignedShelter);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Household)) return false;
            Household that = (Household) o;
            return id == that.id;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }
    }

    public static class EvacuationRequest {
        private final String requestId;
        private final Household household;
        private final int priorityScore; // Higher score = higher priority in custom heap
        private final long timestamp;

        public EvacuationRequest(String requestId, Household household, int priorityScore, long timestamp) {
            if (requestId == null || requestId.isBlank()) {
                throw new IllegalArgumentException("Request ID cannot be blank.");
            }
            if (household == null) {
                throw new IllegalArgumentException("Household cannot be null.");
            }
            if (priorityScore < 0) {
                throw new IllegalArgumentException("Priority score cannot be negative.");
            }
            this.requestId = requestId.trim();
            this.household = household;
            this.priorityScore = priorityScore;
            this.timestamp = timestamp;
        }

        public String getRequestId() { return requestId; }
        public Household getHousehold() { return household; }
        public int getPriorityScore() { return priorityScore; }
        public long getTimestamp() { return timestamp; }

        @Override
        public String toString() {
            return String.format("Request[id=%s, hhId=%d, urgency=%d, score=%d, ts=%d]",
                    requestId, household.getId(), household.getUrgencyLevel(), priorityScore, timestamp);
        }
    }

    public static class Shelter {
        private final String code;
        private final String name;
        private final int capacity;
        private int occupancy;

        public Shelter(String code, String name, int capacity) {
            if (code == null || code.isBlank() || name == null || name.isBlank()) {
                throw new IllegalArgumentException("Shelter code and name are required.");
            }
            if (capacity <= 0) {
                throw new IllegalArgumentException("Shelter capacity must be positive.");
            }
            this.code = code.trim();
            this.name = name.trim();
            this.capacity = capacity;
            this.occupancy = 0;
        }

        public String getCode() { return code; }
        public String getName() { return name; }
        public int getCapacity() { return capacity; }
        public int getOccupancy() { return occupancy; }
        public int getAvailableSlots() { return capacity - occupancy; }

        public boolean admit(int count) {
            if (count <= 0 || occupancy + count > capacity) {
                return false;
            }
            occupancy += count;
            return true;
        }

        public boolean release(int count) {
            if (count <= 0 || occupancy - count < 0) {
                return false;
            }
            occupancy -= count;
            return true;
        }

        @Override
        public String toString() {
            return String.format("Shelter[%s - %s, %d/%d]", code, name, occupancy, capacity);
        }
    }

    public static class LocationRecord {
        private final String id;
        private final String name;
        private final double riskLevel; // 0.0 (safe) to 10.0 (critical)

        public LocationRecord(String id, String name, double riskLevel) {
            if (id == null || id.isBlank() || name == null || name.isBlank()) {
                throw new IllegalArgumentException("Location ID and name are required.");
            }
            if (riskLevel < 0.0 || riskLevel > 10.0) {
                throw new IllegalArgumentException("Risk level must be between 0.0 and 10.0.");
            }
            this.id = id.trim();
            this.name = name.trim();
            this.riskLevel = riskLevel;
        }

        public String getId() { return id; }
        public String getName() { return name; }
        public double getRiskLevel() { return riskLevel; }

        @Override
        public String toString() {
            return String.format("Location[id=%s, name='%s', risk=%.1f]", id, name, riskLevel);
        }
    }

    public static class RoadRecord {
        private final String roadId;
        private final String fromLocationId;
        private final String toLocationId;
        private final double distanceKm;
        private boolean passable;

        public RoadRecord(String roadId, String fromLocationId, String toLocationId, double distanceKm, boolean passable) {
            if (roadId == null || roadId.isBlank()) {
                throw new IllegalArgumentException("Road ID cannot be blank.");
            }
            if (distanceKm <= 0) {
                throw new IllegalArgumentException("Distance must be positive.");
            }
            this.roadId = roadId.trim();
            this.fromLocationId = fromLocationId.trim();
            this.toLocationId = toLocationId.trim();
            this.distanceKm = distanceKm;
            this.passable = passable;
        }

        public String getRoadId() { return roadId; }
        public String getFromLocationId() { return fromLocationId; }
        public String getToLocationId() { return toLocationId; }
        public double getDistanceKm() { return distanceKm; }
        public boolean isPassable() { return passable; }
        public void setPassable(boolean passable) { this.passable = passable; }

        @Override
        public String toString() {
            return String.format("Road[%s: %s -> %s, %.1f km, passable=%s]",
                    roadId, fromLocationId, toLocationId, distanceKm, passable);
        }
    }

    public static class AssignmentRecord {
        private final int householdId;
        private final String shelterCode;
        private final int partySize;

        public AssignmentRecord(int householdId, String shelterCode, int partySize) {
            this.householdId = householdId;
            this.shelterCode = shelterCode;
            this.partySize = partySize;
        }

        public int getHouseholdId() { return householdId; }
        public String getShelterCode() { return shelterCode; }
        public int getPartySize() { return partySize; }

        @Override
        public String toString() {
            return String.format("Assignment[hhId=%d -> shelter=%s, size=%d]",
                    householdId, shelterCode, partySize);
        }
    }
}
