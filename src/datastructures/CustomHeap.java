
package datastructures;

import java.util.ArrayList;

public class CustomHeap {

    private final ArrayList<Integer> heap;

    public CustomHeap() {
        heap = new ArrayList<>();
    }

    // Insert a value into the Max-Heap
    public void insert(int value) {

        heap.add(value);

        int currentIndex = heap.size() - 1;

        // Move the inserted value upward
        while (currentIndex > 0) {

            int parentIndex = (currentIndex - 1) / 2;

            if (heap.get(currentIndex) <= heap.get(parentIndex)) {
                break;
            }

            swap(currentIndex, parentIndex);
            currentIndex = parentIndex;
        }
    }

    // Return the maximum value without removing it
    public Integer peek() {

        if (isEmpty()) {
            return null;
        }

        return heap.get(0);
    }

    // Remove and return the maximum value
    public Integer extractMax() {

        if (isEmpty()) {
            return null;
        }

        int maxValue = heap.get(0);
        int lastIndex = heap.size() - 1;

        swap(0, lastIndex);
        heap.remove(lastIndex);

        if (!isEmpty()) {
            heapifyDown(0);
        }

        return maxValue;
    }

    // Restore Max-Heap property downward
    private void heapifyDown(int index) {

        int largest = index;
        int leftChild = (2 * index) + 1;
        int rightChild = (2 * index) + 2;

        if (leftChild < heap.size()
                && heap.get(leftChild) > heap.get(largest)) {
            largest = leftChild;
        }

        if (rightChild < heap.size()
                && heap.get(rightChild) > heap.get(largest)) {
            largest = rightChild;
        }

        if (largest != index) {

            swap(index, largest);
            heapifyDown(largest);
        }
    }

    // Swap two elements
    private void swap(int first, int second) {

        int temporary = heap.get(first);

        heap.set(first, heap.get(second));
        heap.set(second, temporary);
    }

    // Check if heap is empty
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    // Get heap size
    public int size() {
        return heap.size();
    }

    // Display heap elements
    public void display() {

        if (isEmpty()) {
            System.out.println("Heap is empty.");
            return;
        }

        System.out.println("Max-Heap Elements:");

        for (int value : heap) {
            System.out.print(value + " ");
        }

        System.out.println();
    }

    // Clear heap
    public void clear() {
        heap.clear();
    }
}
