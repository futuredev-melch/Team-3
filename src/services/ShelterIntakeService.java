
package services;

import java.util.HashSet;
import java.util.Set;

import classes.Household;
import datastructures.CustomQueue;

public class ShelterIntakeService {

    private final CustomQueue<Household> intakeQueue;
    private final HouseholdService householdService;
    private final Set<String> queuedHouseholdIds;

    // Constructor
    public ShelterIntakeService(
            HouseholdService householdService,
            int queueCapacity) {

        if (householdService == null) {
            throw new IllegalArgumentException(
                    "HouseholdService cannot be null.");
        }

        intakeQueue = new CustomQueue<>(queueCapacity);
        this.householdService = householdService;
        queuedHouseholdIds = new HashSet<>();
    }

    // Add household to intake queue
    public boolean enqueueHousehold(String householdId) {

        if (householdId == null || householdId.trim().isEmpty()) {
            return false;
        }

        Household household =
                householdService.findById(householdId.trim());

        if (household == null) {
            return false;
        }

        String id = household.getHouseholdId().toLowerCase();

        if (queuedHouseholdIds.contains(id)) {
            return false;
        }

        if (!intakeQueue.enqueue(household)) {
            return false;
        }

        queuedHouseholdIds.add(id);

        return true;
    }

    // Process next household in FIFO order
    public Household processNextHousehold() {

        Household household = intakeQueue.dequeue();

        if (household != null) {
            queuedHouseholdIds.remove(
                    household.getHouseholdId().toLowerCase());
        }

        return household;
    }

    // View next household without removing it
    public Household viewNextHousehold() {
        return intakeQueue.peek();
    }

    // Display all households waiting for intake
    public void displayIntakeQueue() {
        intakeQueue.display();
    }

    // Get current queue size
    public int getQueueSize() {
        return intakeQueue.size();
    }

    // Check whether queue is empty
    public boolean isEmpty() {
        return intakeQueue.isEmpty();
    }

    // Check whether queue is full
    public boolean isFull() {
        return intakeQueue.isFull();
    }

    // Get queue capacity
    public int getQueueCapacity() {
        return intakeQueue.getCapacity();
    }

    // Clear intake queue
    public void clearQueue() {
        intakeQueue.clear();
        queuedHouseholdIds.clear();
    }
}
