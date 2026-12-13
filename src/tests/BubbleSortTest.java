
package tests;

import algorithms.BubbleSort;
import classes.EvacuationRequest;
import enums.DisasterType;
import enums.UrgencyLevel;
import enums.RequestStatus;

import java.util.Arrays;

public class BubbleSortTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("         BUBBLE SORT TESTS");
        System.out.println("======================================");

        testIntegerSorting();
        testIntegerBoundaries();
        testIntegerInvalidInput();

        testRequestSorting();
        testRequestBoundaries();
        testRequestInvalidInput();
        testNullRequestElements();

        System.out.println("\n======================================");
        System.out.println("             TEST RESULTS");
        System.out.println("======================================");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total : " + (passed + failed));
        System.out.println("======================================");
    }

    private static void check(String name, boolean condition) {

        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    private static EvacuationRequest createRequest(String id) {

        return new EvacuationRequest(
                id,
                "HH001",
                "Umapad",
                DisasterType.FLOOD,
                UrgencyLevel.HIGH,
                RequestStatus.PENDING,
                "SIMULATED"
        );
    }

    // ======================================
    // INTEGER ARRAY TESTS
    // ======================================

    private static void testIntegerSorting() {

        int[] values = {5, 2, 8, 1, 3};

        BubbleSort.sort(values);

        check("Sorts unsorted integer array",
                Arrays.equals(values, new int[]{1, 2, 3, 5, 8}));

        int[] reversed = {9, 7, 5, 3, 1};

        BubbleSort.sort(reversed);

        check("Sorts reverse-ordered integer array",
                Arrays.equals(reversed, new int[]{1, 3, 5, 7, 9}));

        int[] sorted = {1, 2, 3, 4, 5};

        BubbleSort.sort(sorted);

        check("Handles already sorted integer array",
                Arrays.equals(sorted, new int[]{1, 2, 3, 4, 5}));

        int[] duplicates = {4, 2, 4, 1, 2};

        BubbleSort.sort(duplicates);

        check("Handles duplicate integer values",
                Arrays.equals(duplicates, new int[]{1, 2, 2, 4, 4}));

        int[] negative = {-5, 3, -1, 0, 2};

        BubbleSort.sort(negative);

        check("Handles negative and positive integers",
                Arrays.equals(negative, new int[]{-5, -1, 0, 2, 3}));
    }

    private static void testIntegerBoundaries() {

        int[] empty = {};

        BubbleSort.sort(empty);

        check("Handles empty integer array",
                empty.length == 0);

        int[] single = {10};

        BubbleSort.sort(single);

        check("Handles single-element integer array",
                Arrays.equals(single, new int[]{10}));

        int[] twoElements = {9, 2};

        BubbleSort.sort(twoElements);

        check("Handles two-element integer array",
                Arrays.equals(twoElements, new int[]{2, 9}));
    }

    private static void testIntegerInvalidInput() {

        boolean exceptionThrown = false;

        try {
            BubbleSort.sort((int[]) null);
        } catch (IllegalArgumentException e) {
            exceptionThrown = true;
        }

        check("Null integer array throws IllegalArgumentException",
                exceptionThrown);
    }

    // ======================================
    // EVACUATION REQUEST TESTS
    // ======================================

    private static void testRequestSorting() {

        EvacuationRequest[] requests = {
                createRequest("REQ-005"),
                createRequest("REQ-002"),
                createRequest("REQ-004"),
                createRequest("REQ-001"),
                createRequest("REQ-003")
        };

        BubbleSort.sort(requests);

        check("Sorts unsorted evacuation requests",
                requestIDsEqual(requests,
                        "REQ-001", "REQ-002", "REQ-003",
                        "REQ-004", "REQ-005"));

        EvacuationRequest[] reversed = {
                createRequest("REQ-005"),
                createRequest("REQ-004"),
                createRequest("REQ-003"),
                createRequest("REQ-002"),
                createRequest("REQ-001")
        };

        BubbleSort.sort(reversed);

        check("Sorts reverse-ordered evacuation requests",
                requestIDsEqual(reversed,
                        "REQ-001", "REQ-002", "REQ-003",
                        "REQ-004", "REQ-005"));

        EvacuationRequest[] sorted = {
                createRequest("REQ-001"),
                createRequest("REQ-002"),
                createRequest("REQ-003")
        };

        BubbleSort.sort(sorted);

        check("Handles already sorted evacuation requests",
                requestIDsEqual(sorted,
                        "REQ-001", "REQ-002", "REQ-003"));

        EvacuationRequest[] caseInsensitive = {
                createRequest("req-003"),
                createRequest("REQ-001"),
                createRequest("Req-002")
        };

        BubbleSort.sort(caseInsensitive);

        check("Sorts request IDs case-insensitively",
                requestIDsEqual(caseInsensitive,
                        "REQ-001", "REQ-002", "REQ-003"));
    }

    private static void testRequestBoundaries() {

        EvacuationRequest[] empty = {};

        BubbleSort.sort(empty);

        check("Handles empty request array",
                empty.length == 0);

        EvacuationRequest[] single = {
                createRequest("REQ-001")
        };

        BubbleSort.sort(single);

        check("Handles single-element request array",
                requestIDsEqual(single, "REQ-001"));

        EvacuationRequest[] duplicates = {
                createRequest("REQ-002"),
                createRequest("REQ-001"),
                createRequest("REQ-002")
        };

        BubbleSort.sort(duplicates);

        check("Handles duplicate request IDs",
                requestIDsEqual(duplicates,
                        "REQ-001", "REQ-002", "REQ-002"));
    }

    private static void testRequestInvalidInput() {

        boolean exceptionThrown = false;

        try {
            BubbleSort.sort((EvacuationRequest[]) null);
        } catch (IllegalArgumentException e) {
            exceptionThrown = true;
        }

        check("Null request array throws IllegalArgumentException",
                exceptionThrown);
    }

    private static void testNullRequestElements() {

        EvacuationRequest[] requests = {
                createRequest("REQ-003"),
                null,
                createRequest("REQ-001")
        };

        boolean exceptionThrown = false;

        try {
            BubbleSort.sort(requests);
        } catch (Exception e) {
            exceptionThrown = true;
        }

        check("Null request element does not cause an exception",
                !exceptionThrown);

        check("Null request element remains in the array",
                requests[1] == null);
    }

    private static boolean requestIDsEqual(
            EvacuationRequest[] requests,
            String... expectedIDs) {

        if (requests.length != expectedIDs.length) {
            return false;
        }

        for (int i = 0; i < requests.length; i++) {

            if (requests[i] == null ||
                    !requests[i].getRequestId()
                            .equalsIgnoreCase(expectedIDs[i])) {
                return false;
            }
        }

        return true;
    }
}
