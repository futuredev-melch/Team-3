
package tests;

import algorithms.BinarySearch;
import classes.EvacuationRequest;
import classes.Shelter;

import enums.DisasterType;
import enums.UrgencyLevel;
import enums.RequestStatus;

public class BinarySearchTest {

    public static void main(String[] args) {

        testRequestSearch();
        testShelterSearch();

        System.out.println("\nAll Iterative Binary Search tests passed!");
    }

    private static void testRequestSearch() {

        EvacuationRequest[] requests = {
                createRequest("REQ-001"),
                createRequest("REQ-002"),
                createRequest("REQ-003"),
                createRequest("REQ-004"),
                createRequest("REQ-005")
        };

        check(BinarySearch.searchRequest(requests, "REQ-001") == 0,
                "Find first request");

        check(BinarySearch.searchRequest(requests, "REQ-003") == 2,
                "Find middle request");

        check(BinarySearch.searchRequest(requests, "REQ-005") == 4,
                "Find last request");

        check(BinarySearch.searchRequest(requests, "REQ-999") == -1,
                "Request not found");

        check(BinarySearch.searchRequest(requests, "req-003") == 2,
                "Case-insensitive request search");

        check(BinarySearch.searchRequest(null, "REQ-001") == -1,
                "Null request array");

        check(BinarySearch.searchRequest(requests, null) == -1,
                "Null request ID");

        check(BinarySearch.searchRequestRecursive(requests, "REQ-003") == 2,
                "Recursive search for middle request");

        check(BinarySearch.searchRequestRecursive(requests, "REQ-999") == -1,
                "Recursive request not found");
    }

    private static void testShelterSearch() {

        Shelter[] shelters = {
                createShelter("SH-001"),
                createShelter("SH-002"),
                createShelter("SH-003"),
                createShelter("SH-004"),
                createShelter("SH-005")
        };

        check(BinarySearch.searchShelter(shelters, "SH-001") == 0,
                "Find first shelter");

        check(BinarySearch.searchShelter(shelters, "SH-003") == 2,
                "Find middle shelter");

        check(BinarySearch.searchShelter(shelters, "SH-005") == 4,
                "Find last shelter");

        check(BinarySearch.searchShelter(shelters, "SH-999") == -1,
                "Shelter not found");

        check(BinarySearch.searchShelter(shelters, "sh-003") == 2,
                "Case-insensitive shelter search");

        check(BinarySearch.searchShelter(null, "SH-001") == -1,
                "Null shelter array");

        check(BinarySearch.searchShelter(shelters, null) == -1,
                "Null shelter ID");

        check(BinarySearch.searchShelterRecursive(shelters, "SH-003") == 2,
                "Recursive search for middle shelter");

        check(BinarySearch.searchShelterRecursive(shelters, "SH-999") == -1,
                "Recursive shelter not found");
    }

    private static EvacuationRequest createRequest(String id) {
        return new EvacuationRequest(
                id, "HH-001", "Barangay A",
                DisasterType.values()[0],
                UrgencyLevel.values()[0],
                RequestStatus.values()[0],
                "Verified");
    }

    private static Shelter createShelter(String id) {
        return new Shelter(
                id, "Test Shelter", "Barangay A",
                100, 20, "Verified", null);
    }

    private static void check(boolean condition, String testName) {

        if (condition) {
            System.out.println("[PASS] " + testName);
        } else {
            System.out.println("[FAIL] " + testName);
            throw new AssertionError(testName);
        }
    }
}
