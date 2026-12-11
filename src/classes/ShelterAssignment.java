
package classes;

import java.time.LocalDateTime;

public class ShelterAssignment {

    // Assignment information
    private String assignmentId;
    private String householdId;
    private String shelterId;
    private int assignedMembers;
    private LocalDateTime assignmentTime;

    // Constructor
    public ShelterAssignment(String assignmentId,
                             String householdId,
                             String shelterId,
                             int assignedMembers) {

        if (assignmentId == null || assignmentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Assignment ID is required.");
        }

        if (householdId == null || householdId.trim().isEmpty()) {
            throw new IllegalArgumentException("Household ID is required.");
        }

        if (shelterId == null || shelterId.trim().isEmpty()) {
            throw new IllegalArgumentException("Shelter ID is required.");
        }

        if (assignedMembers <= 0) {
            throw new IllegalArgumentException("Assigned members must be greater than zero.");
        }

        this.assignmentId = assignmentId;
        this.householdId = householdId;
        this.shelterId = shelterId;
        this.assignedMembers = assignedMembers;
        this.assignmentTime = LocalDateTime.now();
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

    // Display assignment information
    @Override
    public String toString() {
        return "Assignment ID: " + assignmentId +
               "\nHousehold ID: " + householdId +
               "\nShelter ID: " + shelterId +
               "\nAssigned Members: " + assignedMembers +
               "\nAssignment Time: " + assignmentTime;
    }
}
