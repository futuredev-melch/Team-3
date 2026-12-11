
package classes;

import java.time.LocalDateTime;

public class MovementRecord {

    // Movement information
    private String movementId;
    private String householdId;
    private String fromLocationId;
    private String toLocationId;
    private LocalDateTime movementTime;
    private String movementStatus;

    // Constructor
    public MovementRecord(String movementId,
                          String householdId,
                          String fromLocationId,
                          String toLocationId,
                          String movementStatus) {

        if (movementId == null || movementId.trim().isEmpty()) {
            throw new IllegalArgumentException("Movement ID is required.");
        }

        if (householdId == null || householdId.trim().isEmpty()) {
            throw new IllegalArgumentException("Household ID is required.");
        }

        if (fromLocationId == null || fromLocationId.trim().isEmpty()
                || toLocationId == null || toLocationId.trim().isEmpty()) {
            throw new IllegalArgumentException("Location IDs are required.");
        }

        if (fromLocationId.equals(toLocationId)) {
            throw new IllegalArgumentException("Origin and destination must be different.");
        }

        if (movementStatus == null || movementStatus.trim().isEmpty()) {
            throw new IllegalArgumentException("Movement status is required.");
        }

        this.movementId = movementId;
        this.householdId = householdId;
        this.fromLocationId = fromLocationId;
        this.toLocationId = toLocationId;
        this.movementStatus = movementStatus;
        this.movementTime = LocalDateTime.now();
    }

    // Getters
    public String getMovementId() {
        return movementId;
    }

    public String getHouseholdId() {
        return householdId;
    }

    public String getFromLocationId() {
        return fromLocationId;
    }

    public String getToLocationId() {
        return toLocationId;
    }

    public LocalDateTime getMovementTime() {
        return movementTime;
    }

    public String getMovementStatus() {
        return movementStatus;
    }

    // Update movement status
    public void setMovementStatus(String movementStatus) {
        if (movementStatus == null || movementStatus.trim().isEmpty()) {
            throw new IllegalArgumentException("Movement status is required.");
        }

        this.movementStatus = movementStatus;
    }

    // Display movement information
    @Override
    public String toString() {
        return "Movement ID: " + movementId +
               "\nHousehold ID: " + householdId +
               "\nFrom Location: " + fromLocationId +
               "\nTo Location: " + toLocationId +
               "\nMovement Time: " + movementTime +
               "\nMovement Status: " + movementStatus;
    }
}
