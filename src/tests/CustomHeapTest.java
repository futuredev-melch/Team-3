
package tests;

import datastructures.CustomHeap;

public class CustomHeapTest {

    private static int testsPassed = 0;

    public static void main(String[] args) {

        testInsertion();
        testPeek();
        testExtractionOrder();
        testDuplicateValues();
        testNegativeValues();
        testEmptyHeap();
        testClear();

        System.out.println("\n==================================");
        System.out.println("CUSTOM HEAP TEST RESULTS");
        System.out.println("Tests passed: " + testsPassed);
        System.out.println("==================================");
    }

    private static void testInsertion() {

        CustomHeap heap = new CustomHeap();

        heap.insert(40);
        heap.insert(20);
        heap.insert(60);
        heap.insert(10);
        heap.insert(80);

        check(heap.size() == 5, "Insertion and size");
    }

    private static void testPeek() {

        CustomHeap heap = new CustomHeap();

        heap.insert(40);
        heap.insert(80);
        heap.insert(20);

        check(heap.peek() == 80, "Peek maximum value");
        check(heap.size() == 3, "Peek does not remove element");
    }

    private static void testExtractionOrder() {

        CustomHeap heap = new CustomHeap();

        int[] values = {40, 20, 60, 10, 80};

        for (int value : values) {
            heap.insert(value);
        }

        int[] expected = {80, 60, 40, 20, 10};

        boolean correct = true;

        for (int value : expected) {
            if (heap.extractMax() != value) {
                correct = false;
                break;
            }
        }

        check(correct, "Maximum extraction order");
    }

    private static void testDuplicateValues() {

        CustomHeap heap = new CustomHeap();

        heap.insert(50);
        heap.insert(50);
        heap.insert(30);

        check(heap.extractMax() == 50
                && heap.extractMax() == 50,
                "Duplicate values");
    }

    private static void testNegativeValues() {

        CustomHeap heap = new CustomHeap();

        heap.insert(-10);
        heap.insert(-30);
        heap.insert(-5);

        check(heap.peek() == -5, "Negative values");
    }

    private static void testEmptyHeap() {

        CustomHeap heap = new CustomHeap();

        check(heap.isEmpty()
                && heap.peek() == null
                && heap.extractMax() == null,
                "Empty heap behavior");
    }

    private static void testClear() {

        CustomHeap heap = new CustomHeap();

        heap.insert(10);
        heap.insert(20);

        heap.clear();

        check(heap.isEmpty() && heap.size() == 0,
                "Clear heap");
    }

    private static void check(boolean condition, String testName) {

        if (condition) {
            testsPassed++;
            System.out.println("[PASS] " + testName);
        } else {
            System.out.println("[FAIL] " + testName);
        }
    }
}
