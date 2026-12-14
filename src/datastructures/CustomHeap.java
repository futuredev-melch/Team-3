
package datastructures;

import java.util.ArrayList;
import java.util.List;

import classes.Household;

public class CustomHeap {

    private final ArrayList<HouseholdPriority> heap;

    public CustomHeap() {
        heap = new ArrayList<>();
    }

    // Insert a household with its priority score
    public void insert(Household household, int priority) {

        if (household == null || priority < 0) {
            throw new IllegalArgumentException(
                    "Invalid household or priority.");
        }

        HouseholdPriority entry =
                new HouseholdPriority(household, priority);

        heap.add(entry);

        int currentIndex = heap.size() - 1;

        while (currentIndex > 0) {

            int parentIndex = (currentIndex - 1) / 2;

            if (compare(heap.get(currentIndex),
                    heap.get(parentIndex)) <= 0) {
                break;
            }

            swap(currentIndex, parentIndex);
            currentIndex = parentIndex;
        }
    }

    // Return highest-priority household without removing it
    public HouseholdPriority peek() {

        if (isEmpty()) {
            return null;
        }

        return heap.get(0);
    }

    // Remove and return highest-priority household
    public HouseholdPriority extractMax() {

        if (isEmpty()) {
            return null;
        }

        HouseholdPriority max = heap.get(0);

        int lastIndex = heap.size() - 1;

        swap(0, lastIndex);
        heap.remove(lastIndex);

        if (!isEmpty()) {
            heapifyDown(0);
        }

        return max;
    }

    // Compare priority scores, then household IDs
    private int compare(
            HouseholdPriority first,
            HouseholdPriority second) {

        int priorityComparison =
                Integer.compare(first.getPriority(),
                        second.getPriority());

        if (priorityComparison != 0) {
            return priorityComparison;
        }

        // Alphabetically smaller ID gets higher priority
        return second.getHousehold().getHouseholdId()
                .compareToIgnoreCase(
                        first.getHousehold().getHouseholdId());
    }

    // Restore Max-Heap property
    private void heapifyDown(int index) {

        int largest = index;
        int leftChild = (2 * index) + 1;
        int rightChild = (2 * index) + 2;

        if (leftChild < heap.size()
                && compare(heap.get(leftChild),
                        heap.get(largest)) > 0) {
            largest = leftChild;
        }

        if (rightChild < heap.size()
                && compare(heap.get(rightChild),
                        heap.get(largest)) > 0) {
            largest = rightChild;
        }

        if (largest != index) {
            swap(index, largest);
            heapifyDown(largest);
        }
    }

    // Swap two entries
    private void swap(int first, int second) {

        HouseholdPriority temporary = heap.get(first);

        heap.set(first, heap.get(second));
        heap.set(second, temporary);
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    public void clear() {
        heap.clear();
    }

    // Stores a household and its priority score
    public static class HouseholdPriority {

        private final Household household;
        private final int priority;

        public HouseholdPriority(
                Household household,
                int priority) {

            this.household = household;
            this.priority = priority;
        }

        public Household getHousehold() {
            return household;
        }

        public int getPriority() {
            return priority;
        }
    }
}
