
package tests;

import algorithms.InsertionSort;
import classes.EvacuationRequest;
import enums.DisasterType;
import enums.UrgencyLevel;
import enums.RequestStatus;

import java.util.Arrays;

public class InsertionSortTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       INSERTION SORT TESTS");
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

    private static EvacuationRequest createRequest(
            String id, UrgencyLevel urgency) {

        return new EvacuationRequest(
                id,
                "HH001",
                "Umapad",
                DisasterType.FLOOD,
                urgency,
                RequestStatus.PENDING,
                "SIMULATED"
        );
    }

    // ======================================
    // INTEGER ARRAY TESTS
    // ======================================

    private static void testIntegerSorting() {

        int[] values = {5, 2, 8, 1, 3};

        InsertionSort.sort(values);

        check("Sorts unsorted integer array",
                Arrays.equals(values, new int[]{1, 2, 3, 5, 8}));

        int[] reversed = {9, 7, 5, 3, 1};

        InsertionSort.sort(reversed);

        check("Sorts reverse-ordered integer array",
                Arrays.equals(reversed, new int[]{1, 3, 5, 7, 9}));

        int[] sorted = {1, 2, 3, 4, 5};

        InsertionSort.sort(sorted);

        check("Handles already sorted integer array",
                Arrays.equals(sorted, new int[]{1, 2, 3, 4, 5}));

        int[] duplicates = {4, 2, 4, 1, 2};

        InsertionSort.sort(duplicates);

        check("Handles duplicate integer values",
                Arrays.equals(duplicates, new int[]{1, 2, 2, 4, 4}));

        int[] negative = {-5, 3, -1, 0, 2};

        InsertionSort.sort(negative);

        check("Handles negative and positive integers",
                Arrays.equals(negative, new int[]{-5, -1, 0, 2, 3}));
    }

    private static void testIntegerBoundaries() {

        int[] empty = {};

        InsertionSort.sort(empty);

        check("Handles empty integer array",
                empty.length == 0);

        int[] single = {10};

        InsertionSort.sort(single);

        check("Handles single-element integer array",
                Arrays.equals(single, new int[]{10}));

        int[] twoElements = {9, 2};

        InsertionSort.sort(twoElements);

        check("Handles two-element integer array",
                Arrays.equals(twoElements, new int[]{2, 9}));
    }

    private static void testIntegerInvalidInput() {

        boolean exceptionThrown = false;

        try {
            InsertionSort.sort((int[]) null);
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
                createRequest("REQ001", UrgencyLevel.LOW),
                createRequest("REQ002", UrgencyLevel.CRITICAL),
                createRequest("REQ003", UrgencyLevel.MEDIUM),
                createRequest("REQ004", UrgencyLevel.HIGH)
        };

        InsertionSort.sort(requests);

        check("Sorts requests by urgency",
                urgencyOrder(requests,
                        UrgencyLevel.CRITICAL,
                        UrgencyLevel.HIGH,
                        UrgencyLevel.MEDIUM,
                        UrgencyLevel.LOW));

        EvacuationRequest[] reversed = {
                createRequest("REQ005", UrgencyLevel.LOW),
                createRequest("REQ006", UrgencyLevel.MEDIUM),
                createRequest("REQ007", UrgencyLevel.HIGH),
                createRequest("REQ008", UrgencyLevel.CRITICAL)
        };

        InsertionSort.sort(reversed);

        check("Sorts reverse-ordered urgency levels",
                urgencyOrder(reversed,
                        UrgencyLevel.CRITICAL,
                        UrgencyLevel.HIGH,
                        UrgencyLevel.MEDIUM,
                        UrgencyLevel.LOW));

        EvacuationRequest[] sorted = {
                createRequest("REQ009", UrgencyLevel.CRITICAL),
                createRequest("REQ010", UrgencyLevel.HIGH),
                createRequest("REQ011", UrgencyLevel.MEDIUM),
                createRequest("REQ012", UrgencyLevel.LOW)
        };

        InsertionSort.sort(sorted);

        check("Handles already sorted urgency levels",
                urgencyOrder(sorted,
                        UrgencyLevel.CRITICAL,
                        UrgencyLevel.HIGH,
                        UrgencyLevel.MEDIUM,
                        UrgencyLevel.LOW));
    }

    private static void testRequestBoundaries() {

        EvacuationRequest[] empty = {};

        InsertionSort.sort(empty);

        check("Handles empty request array",
                empty.length == 0);

        EvacuationRequest[] single = {
                createRequest("REQ013", UrgencyLevel.HIGH)
        };

        InsertionSort.sort(single);

        check("Handles single-element request array",
                single.length == 1
                        && single[0].getUrgency() == UrgencyLevel.HIGH);

        EvacuationRequest[] duplicates = {
                createRequest("REQ014", UrgencyLevel.MEDIUM),
                createRequest("REQ015", UrgencyLevel.CRITICAL),
                createRequest("REQ016", UrgencyLevel.MEDIUM),
                createRequest("REQ017", UrgencyLevel.HIGH)
        };

        InsertionSort.sort(duplicates);

        check("Handles duplicate urgency levels",
                urgencyOrder(duplicates,
                        UrgencyLevel.CRITICAL,
                        UrgencyLevel.HIGH,
                        UrgencyLevel.MEDIUM,
                        UrgencyLevel.MEDIUM));

        check("Preserves order of equal-urgency requests",
                duplicates[2].getRequestId().equals("REQ014")
                        && duplicates[3].getRequestId().equals("REQ016"));
    }

    private static void testRequestInvalidInput() {

        boolean exceptionThrown = false;

        try {
            InsertionSort.sort((EvacuationRequest[]) null);
        } catch (IllegalArgumentException e) {
            exceptionThrown = true;
        }

        check("Null request array throws IllegalArgumentException",
                exceptionThrown);
    }

    private static void testNullRequestElements() {

        EvacuationRequest[] requests = {
                createRequest("REQ018", UrgencyLevel.LOW),
                null,
                createRequest("REQ019", UrgencyLevel.CRITICAL)
        };

        boolean exceptionThrown = false;

        try {
            InsertionSort.sort(requests);
        } catch (Exception e) {
            exceptionThrown = true;
        }

        check("Null request element does not cause an exception",
                !exceptionThrown);

        check("Null request element remains in the array",
                requests[1] == null);

        check("Non-null requests retain their relative order",
                requests[0].getRequestId().equals("REQ018")
                        && requests[2].getRequestId().equals("REQ019"));
    }

    // ======================================
    // HELPER METHOD
    // ======================================

    private static boolean urgencyOrder(
            EvacuationRequest[] requests,
            UrgencyLevel... expected) {

        if (requests.length != expected.length) {
            return false;
        }

        for (int i = 0; i < requests.length; i++) {

            if (requests[i] == null
                    || requests[i].getUrgency() != expected[i]) {
                return false;
            }
        }

        return true;
    }
}
