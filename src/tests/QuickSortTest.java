
package tests;

import algorithms.QuickSort;
import classes.EvacuationRequest;
import enums.DisasterType;
import enums.UrgencyLevel;
import enums.RequestStatus;

import java.util.Arrays;

public class QuickSortTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("          QUICK SORT TESTS");
        System.out.println("======================================");

        testIntegerSorting();
        testIntegerBoundaries();
        testIntegerInvalidInput();

        testRequestSorting();
        testRequestBoundaries();
        testRequestInvalidInput();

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

        QuickSort.sort(values);

        check("Sorts unsorted integer array",
                Arrays.equals(values, new int[]{1, 2, 3, 5, 8}));

        int[] reversed = {9, 7, 5, 3, 1};

        QuickSort.sort(reversed);

        check("Sorts reverse-ordered integer array",
                Arrays.equals(reversed, new int[]{1, 3, 5, 7, 9}));

        int[] sorted = {1, 2, 3, 4, 5};

        QuickSort.sort(sorted);

        check("Handles already sorted integer array",
                Arrays.equals(sorted, new int[]{1, 2, 3, 4, 5}));

        int[] duplicates = {4, 2, 4, 1, 2};

        QuickSort.sort(duplicates);

        check("Handles duplicate integer values",
                Arrays.equals(duplicates, new int[]{1, 2, 2, 4, 4}));

        int[] negative = {-5, 3, -1, 0, 2};

        QuickSort.sort(negative);

        check("Handles negative and positive integers",
                Arrays.equals(negative, new int[]{-5, -1, 0, 2, 3}));
    }

    private static void testIntegerBoundaries() {

        int[] empty = {};

        QuickSort.sort(empty);

        check("Handles empty integer array",
                empty.length == 0);

        int[] single = {10};

        QuickSort.sort(single);

        check("Handles single-element integer array",
                Arrays.equals(single, new int[]{10}));

        int[] twoElements = {9, 2};

        QuickSort.sort(twoElements);

        check("Handles two-element integer array",
                Arrays.equals(twoElements, new int[]{2, 9}));
    }

    private static void testIntegerInvalidInput() {

        boolean exceptionThrown = false;

        try {
            QuickSort.sort((int[]) null);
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
                createRequest("REQ003"),
                createRequest("REQ001"),
                createRequest("REQ005"),
                createRequest("REQ002"),
                createRequest("REQ004")
        };

        QuickSort.sort(requests);

        check("Sorts request IDs in descending order",
                requestIdOrder(requests,
                        "REQ005", "REQ004", "REQ003",
                        "REQ002", "REQ001"));

        EvacuationRequest[] ascending = {
                createRequest("REQ001"),
                createRequest("REQ002"),
                createRequest("REQ003"),
                createRequest("REQ004")
        };

        QuickSort.sort(ascending);

        check("Sorts ascending input into descending order",
                requestIdOrder(ascending,
                        "REQ004", "REQ003", "REQ002", "REQ001"));

        EvacuationRequest[] sorted = {
                createRequest("REQ005"),
                createRequest("REQ004"),
                createRequest("REQ003"),
                createRequest("REQ002"),
                createRequest("REQ001")
        };

        QuickSort.sort(sorted);

        check("Handles already descending request IDs",
                requestIdOrder(sorted,
                        "REQ005", "REQ004", "REQ003",
                        "REQ002", "REQ001"));

        EvacuationRequest[] mixedCase = {
                createRequest("reqb"),
                createRequest("REQa"),
                createRequest("ReqC")
        };

        QuickSort.sort(mixedCase);

        check("Sorts request IDs case-insensitively",
                requestIdOrder(mixedCase, "ReqC", "reqb", "REQa"));

        EvacuationRequest[] duplicates = {
                createRequest("REQ002"),
                createRequest("REQ001"),
                createRequest("REQ002"),
                createRequest("REQ003")
        };

        QuickSort.sort(duplicates);

        check("Handles duplicate request IDs",
                requestIdOrder(duplicates,
                        "REQ003", "REQ002", "REQ002", "REQ001"));
    }

    private static void testRequestBoundaries() {

        EvacuationRequest[] empty = {};

        QuickSort.sort(empty);

        check("Handles empty request array",
                empty.length == 0);

        EvacuationRequest[] single = {
                createRequest("REQ001")
        };

        QuickSort.sort(single);

        check("Handles single-element request array",
                single.length == 1
                        && single[0].getRequestId().equals("REQ001"));
    }

    private static void testRequestInvalidInput() {

        boolean exceptionThrown = false;

        try {
            QuickSort.sort((EvacuationRequest[]) null);
        } catch (IllegalArgumentException e) {
            exceptionThrown = true;
        }

        check("Null request array throws IllegalArgumentException",
                exceptionThrown);
    }

    // ======================================
    // HELPER METHOD
    // ======================================

    private static boolean requestIdOrder(
            EvacuationRequest[] requests, String... expected) {

        if (requests.length != expected.length) {
            return false;
        }

        for (int i = 0; i < requests.length; i++) {

            if (requests[i] == null
                    || !requests[i].getRequestId()
                            .equalsIgnoreCase(expected[i])) {
                return false;
            }
        }

        return true;
    }
}
