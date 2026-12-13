
package services;

import java.util.ArrayList;
import java.util.List;

import classes.Shelter;
import classes.ShelterAssignment;
import datastructures.CustomStack;

public class ShelterAssignmentService {

    private final CustomStack assignmentStack;
    private final ShelterService shelterService;
    private final List<ShelterAssignment> activeAssignments;

    public ShelterAssignmentService(ShelterService shelterService) {

        if (shelterService == null) {
            throw new IllegalArgumentException(
                    "ShelterService cannot be null.");
        }

        assignmentStack = new CustomStack();
        this.shelterService = shelterService;
        activeAssignments = new ArrayList<>();
    }

    // Create a new shelter assignment
    public boolean assignHousehold(ShelterAssignment assignment) {

        if (assignment == null) {
            return false;
        }

        Shelter shelter = shelterService.findShelter(
                assignment.getShelterId());

        if (shelter == null || findActiveAssignment(
                assignment.getAssignmentId()) != null) {
            return false;
        }

        // Update shelter occupancy first.
        if (!shelter.addOccupants(assignment.getAssignedMembers())) {
            return false;
        }

        assignmentStack.push(assignment);
        activeAssignments.add(assignment);

        return true;
    }

    // View latest assignment
    public ShelterAssignment viewLatestAssignment() {
        return assignmentStack.peek();
    }

    // Reverse the latest assignment
    public ShelterAssignment reverseLatestAssignment() {

        ShelterAssignment latest = assignmentStack.peek();

        if (latest == null) {
            return null;
        }

        Shelter shelter = shelterService.findShelter(
                latest.getShelterId());

        if (shelter == null) {
            return null;
        }

        // Restore shelter occupancy.
        if (!shelter.removeOccupants(latest.getAssignedMembers())) {
            return null;
        }

        ShelterAssignment reversed = assignmentStack.pop();
        activeAssignments.remove(reversed);

        return reversed;
    }

    // Search active assignment by ID
    public ShelterAssignment findActiveAssignment(String assignmentId) {

        if (assignmentId == null) {
            return null;
        }

        for (ShelterAssignment assignment : activeAssignments) {

            if (assignment.getAssignmentId()
                    .equalsIgnoreCase(assignmentId.trim())) {
                return assignment;
            }
        }

        return null;
    }

    // Display active assignments
    public void displayActiveAssignments() {

        if (activeAssignments.isEmpty()) {
            System.out.println("No active shelter assignments.");
            return;
        }

        for (ShelterAssignment assignment : activeAssignments) {
            System.out.println();
            System.out.println(assignment);
            System.out.println("--------------------------------");
        }
    }

    // Check whether a shelter has active assignments
public boolean hasActiveAssignments(String shelterId) {

    if (shelterId == null) {
        return false;
    }

    for (ShelterAssignment assignment : activeAssignments) {

        if (assignment.getShelterId()
                .equalsIgnoreCase(shelterId.trim())) {
            return true;
        }
    }

    return false;
}
    // Display assignment stack
    public void displayAssignmentStack() {
        assignmentStack.display();
    }

    // Get total active assignments
    public int getTotalActiveAssignments() {
        return activeAssignments.size();
    }

    // Get total assignments in stack
    public int getTotalStackAssignments() {
        return assignmentStack.size();
    }

    // Get all shelters from the central service
    public List<Shelter> getShelters() {
        return shelterService.getAllShelters();
    }
}
