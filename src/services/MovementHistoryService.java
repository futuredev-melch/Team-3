
package services;

import java.util.ArrayList;
import java.util.List;

import algorithms.InsertionSort;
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

    // Get movement records sorted chronologically using Insertion Sort
    public List<MovementRecord> getMovementsSortedByDate() {

        List<MovementRecord> sorted =
                movementHistory.getAllRecords();

        MovementRecord[] records =
                sorted.toArray(new MovementRecord[0]);

        InsertionSort.sort(records);

        List<MovementRecord> result = new ArrayList<>();

        for (MovementRecord record : records) {
            result.add(record);
        }

        return result;
    }
}
