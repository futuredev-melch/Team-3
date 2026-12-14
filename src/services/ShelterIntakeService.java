
package services;

import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;

import classes.Household;
import datastructures.CustomQueue;
import datastructures.CustomHeap;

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

    // Display households ranked using Custom Max Heap
    public void displayHouseholdsByPriority() {

        if (intakeQueue.isEmpty()) {
            System.out.println("\nNo households are waiting for intake.");
            return;
        }

        CustomHeap priorityHeap = new CustomHeap();
        List<Household> temporaryList = new ArrayList<>();

        // Temporarily retrieve households from FIFO queue
        while (!intakeQueue.isEmpty()) {

            Household household = intakeQueue.dequeue();

            temporaryList.add(household);

            // Number of vulnerable members is the priority score
            priorityHeap.insert(
                    household,
                    household.getVulnerableMembers());
        }

        // Restore original FIFO queue order
        for (Household household : temporaryList) {
            intakeQueue.enqueue(household);
        }

        // Display priority ranking
        System.out.println("\n========== HOUSEHOLD PRIORITY RANKING ==========");

        System.out.printf(
                "%-6s %-16s %-22s %-10s%n",
                "Rank",
                "Household ID",
                "Vulnerable Members",
                "Priority");

        System.out.println(
                "----------------------------------------------------------");

        int rank = 1;

        while (!priorityHeap.isEmpty()) {

            CustomHeap.HouseholdPriority entry =
                    priorityHeap.extractMax();

            Household household = entry.getHousehold();

            System.out.printf(
                    "%-6d %-16s %-22d %-10d%n",
                    rank,
                    household.getHouseholdId(),
                    household.getVulnerableMembers(),
                    entry.getPriority());

            rank++;
        }

        System.out.println(
                "==========================================================");

        System.out.println(
                "Note: Higher vulnerable-member counts receive higher priority.");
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
