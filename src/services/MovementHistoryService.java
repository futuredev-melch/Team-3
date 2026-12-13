
package services;

import classes.MovementRecord;
import datastructures.CustomLinkedList;

public class MovementHistoryService {

    private final CustomLinkedList movementHistory;

    public MovementHistoryService() {
        movementHistory = new CustomLinkedList();
    }

    // Add movement record
    public boolean addMovement(MovementRecord record) {

        if (record == null ||
                movementHistory.findByMovementId(
                        record.getMovementId()) != null) {
            return false;
        }

        movementHistory.add(record);
        return true;
    }

    // Find movement record by ID
    public MovementRecord findByMovementId(String movementId) {
        return movementHistory.findByMovementId(movementId);
    }

    // Display all movement records
    public void displayAll() {
        movementHistory.displayAll();
    }

    // Display movement records by household ID
    public void displayByHouseholdId(String householdId) {
        movementHistory.displayByHouseholdId(householdId);
    }

    // Remove movement record
    public boolean removeMovement(String movementId) {
        return movementHistory.remove(movementId);
    }

    // Get total movement records
    public int getTotalRecords() {
        return movementHistory.size();
    }
}