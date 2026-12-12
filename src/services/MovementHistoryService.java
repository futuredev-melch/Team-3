
package services;

import classes.MovementRecord;
import datastructures.CustomLinkedList;

public class MovementHistoryService {

    private final CustomLinkedList movementHistory;

    public MovementHistoryService() {
        movementHistory = new CustomLinkedList();
    }

    public boolean addMovement(MovementRecord record) {

        if (record == null ||
                movementHistory.findByMovementId(
                        record.getMovementId()) != null) {
            return false;
        }

        movementHistory.add(record);
        return true;
    }

    public MovementRecord findByMovementId(String movementId) {
        return movementHistory.findByMovementId(movementId);
    }

    public void displayAll() {
        movementHistory.displayAll();
    }

    public void displayByHouseholdId(String householdId) {
        movementHistory.displayByHouseholdId(householdId);
    }

    public boolean removeMovement(String movementId) {
        return movementHistory.remove(movementId);
    }

    public int getTotalRecords() {
        return movementHistory.size();
    }
}
