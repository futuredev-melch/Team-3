
package classes;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ShelterAssignment {

    // Assignment information
    private String assignmentId;
    private String householdId;
    private String shelterId;
    private int assignedMembers;
    private LocalDateTime assignmentTime;

    // Constructor using the current date and time
    public ShelterAssignment(
            String assignmentId,
            String householdId,
            String shelterId,
            int assignedMembers) {

        this(
                assignmentId,
                householdId,
                shelterId,
                assignedMembers,
                LocalDateTime.now()
        );
    }

    // Constructor with a specified assignment time
    public ShelterAssignment(
            String assignmentId,
            String householdId,
            String shelterId,
            int assignedMembers,
            LocalDateTime assignmentTime) {

        if (assignmentId == null || assignmentId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Assignment ID is required.");
        }

        if (householdId == null || householdId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Household ID is required.");
        }

        if (shelterId == null || shelterId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Shelter ID is required.");
        }

        if (assignedMembers <= 0) {
            throw new IllegalArgumentException(
                    "Assigned members must be greater than zero.");
        }

        if (assignmentTime == null) {
            throw new IllegalArgumentException(
                    "Assignment time is required.");
        }

        this.assignmentId = assignmentId;
        this.householdId = householdId;
        this.shelterId = shelterId;
        this.assignedMembers = assignedMembers;
        this.assignmentTime = assignmentTime;
    }

    // Getters
    public String getAssignmentId() {
        return assignmentId;
    }

    public String getHouseholdId() {
        return householdId;
    }

    public String getShelterId() {
        return shelterId;
    }

    public int getAssignedMembers() {
        return assignedMembers;
    }

    public LocalDateTime getAssignmentTime() {
        return assignmentTime;
    }

    // Update assigned member count
    public void setAssignedMembers(int assignedMembers) {

        if (assignedMembers <= 0) {
            throw new IllegalArgumentException(
                    "Assigned members must be greater than zero.");
        }

        this.assignedMembers = assignedMembers;
    }

    // Display assignment information
    @Override
    public String toString() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        return "SHELTER ASSIGNMENT\n" +
               "Assignment ID    : " + assignmentId + "\n" +
               "Household ID     : " + householdId + "\n" +
               "Shelter ID       : " + shelterId + "\n" +
               "Assigned Members : " + assignedMembers + "\n" +
               "Assignment Time  : " +
                    assignmentTime.format(formatter);
    }
}
