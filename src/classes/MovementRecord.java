
package classes;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MovementRecord {

    // Movement information
    private String movementId;
    private String householdId;
    private String fromLocationId;
    private String toLocationId;
    private LocalDateTime movementTime;
    private String movementStatus;

    // Constructor using the current date and time
    public MovementRecord(
            String movementId,
            String householdId,
            String fromLocationId,
            String toLocationId,
            String movementStatus) {

        this(
                movementId,
                householdId,
                fromLocationId,
                toLocationId,
                LocalDateTime.now(),
                movementStatus
        );
    }

    // Constructor with a specified movement time
    public MovementRecord(
            String movementId,
            String householdId,
            String fromLocationId,
            String toLocationId,
            LocalDateTime movementTime,
            String movementStatus) {

        if (movementId == null || movementId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Movement ID is required.");
        }

        if (householdId == null || householdId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Household ID is required.");
        }

        if (fromLocationId == null || fromLocationId.trim().isEmpty()
                || toLocationId == null || toLocationId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Location IDs are required.");
        }

        if (fromLocationId.equals(toLocationId)) {
            throw new IllegalArgumentException(
                    "Origin and destination must be different.");
        }

        if (movementTime == null) {
            throw new IllegalArgumentException(
                    "Movement time is required.");
        }

        if (movementStatus == null || movementStatus.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Movement status is required.");
        }

        this.movementId = movementId;
        this.householdId = householdId;
        this.fromLocationId = fromLocationId;
        this.toLocationId = toLocationId;
        this.movementTime = movementTime;
        this.movementStatus = movementStatus;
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
            throw new IllegalArgumentException(
                    "Movement status is required.");
        }

        this.movementStatus = movementStatus;
    }

    // Display movement information
    @Override
    public String toString() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        return "MOVEMENT RECORD\n" +
               "Movement ID   : " + movementId + "\n" +
               "Household ID  : " + householdId + "\n" +
               "From Location : " + fromLocationId + "\n" +
               "To Location   : " + toLocationId + "\n" +
               "Movement Time : " + movementTime.format(formatter) + "\n" +
               "Movement Status: " + movementStatus;
    }
}
