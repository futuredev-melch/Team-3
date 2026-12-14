
package tests;

import classes.Household;
import datastructures.CustomHeap;

public class CustomHeapTest {

    private static int testsPassed = 0;
    private static int testsFailed = 0;

    public static void main(String[] args) {

        testInsertion();
        testPeek();
        testExtractionOrder();
        testEqualPriority();
        testEmptyHeap();
        testClear();
        testInvalidInsertion();

        System.out.println("\n==================================");
        System.out.println("CUSTOM HEAP TEST RESULTS");
        System.out.println("Tests passed: " + testsPassed);
        System.out.println("Tests failed: " + testsFailed);
        System.out.println("==================================");
    }

    private static Household createHousehold(
            String id, int vulnerableMembers) {

        return new Household(
                id,
                "Umapad",
                5,
                vulnerableMembers,
                "ZONE-01",
                "SIMULATED"
        );
    }

    private static void testInsertion() {

        CustomHeap heap = new CustomHeap();

        heap.insert(createHousehold("HH-001", 1), 1);
        heap.insert(createHousehold("HH-002", 3), 3);
        heap.insert(createHousehold("HH-003", 2), 2);

        check(heap.size() == 3,
                "Household insertion and size");
    }

    private static void testPeek() {

        CustomHeap heap = new CustomHeap();

        heap.insert(createHousehold("HH-001", 1), 1);
        heap.insert(createHousehold("HH-002", 4), 4);
        heap.insert(createHousehold("HH-003", 2), 2);

        CustomHeap.HouseholdPriority highest = heap.peek();

        check(highest != null
                        && highest.getHousehold()
                                .getHouseholdId().equals("HH-002")
                        && highest.getPriority() == 4,
                "Peek highest-priority household");

        check(heap.size() == 3,
                "Peek does not remove household");
    }

    private static void testExtractionOrder() {

        CustomHeap heap = new CustomHeap();

        heap.insert(createHousehold("HH-001", 1), 1);
        heap.insert(createHousehold("HH-002", 3), 3);
        heap.insert(createHousehold("HH-003", 2), 2);
        heap.insert(createHousehold("HH-004", 5), 5);

        String[] expected = {
            "HH-004",
            "HH-002",
            "HH-003",
            "HH-001"
        };

        boolean correct = true;

        for (String expectedId : expected) {

            CustomHeap.HouseholdPriority entry =
                    heap.extractMax();

            if (entry == null
                    || !entry.getHousehold()
                            .getHouseholdId().equals(expectedId)) {
                correct = false;
                break;
            }
        }

        check(correct,
                "Maximum priority extraction order");
    }

    private static void testEqualPriority() {

        CustomHeap heap = new CustomHeap();

        heap.insert(createHousehold("HH-003", 2), 2);
        heap.insert(createHousehold("HH-001", 2), 2);
        heap.insert(createHousehold("HH-002", 2), 2);

        String[] expected = {
            "HH-001",
            "HH-002",
            "HH-003"
        };

        boolean correct = true;

        for (String expectedId : expected) {

            CustomHeap.HouseholdPriority entry =
                    heap.extractMax();

            if (entry == null
                    || !entry.getHousehold()
                            .getHouseholdId().equals(expectedId)) {
                correct = false;
                break;
            }
        }

        check(correct,
                "Equal priority alphabetical tie-breaking");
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

        heap.insert(createHousehold("HH-001", 1), 1);
        heap.insert(createHousehold("HH-002", 2), 2);

        heap.clear();

        check(heap.isEmpty() && heap.size() == 0,
                "Clear heap");
    }

    private static void testInvalidInsertion() {

        CustomHeap heap = new CustomHeap();

        boolean nullRejected = false;
        boolean negativeRejected = false;

        try {
            heap.insert(null, 1);
        } catch (IllegalArgumentException e) {
            nullRejected = true;
        }

        try {
            heap.insert(createHousehold("HH-001", 1), -1);
        } catch (IllegalArgumentException e) {
            negativeRejected = true;
        }

        check(nullRejected && negativeRejected,
                "Reject invalid household insertion");
    }

    private static void check(
            boolean condition, String testName) {

        if (condition) {
            testsPassed++;
            System.out.println("[PASS] " + testName);
        } else {
            testsFailed++;
            System.out.println("[FAIL] " + testName);
        }
    }
}
