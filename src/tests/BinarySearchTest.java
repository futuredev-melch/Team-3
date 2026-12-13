
package tests;

import algorithms.BinarySearch;
import classes.EvacuationRequest;
import classes.Shelter;

import enums.DisasterType;
import enums.UrgencyLevel;
import enums.RequestStatus;

public class BinarySearchTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("        BINARY SEARCH TESTS");
        System.out.println("======================================");

        testIterativeRequestSearch();
        testRecursiveRequestSearch();

        testIterativeShelterSearch();
        testRecursiveShelterSearch();

        testRequestBoundaries();
        testShelterBoundaries();

        testRequestInvalidInputs();
        testShelterInvalidInputs();

        testNullElements();

        System.out.println("\n======================================");
        System.out.println("             TEST RESULTS");
        System.out.println("======================================");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total : " + (passed + failed));
        System.out.println("======================================");
    }

    private static void check(boolean condition, String testName) {

        if (condition) {
            passed++;
            System.out.println("[PASS] " + testName);
        } else {
            failed++;
            System.out.println("[FAIL] " + testName);
        }
    }

    private static EvacuationRequest createRequest(String id) {

        return new EvacuationRequest(
                id,
                "HH-001",
                "Barangay A",
                DisasterType.values()[0],
                UrgencyLevel.values()[0],
                RequestStatus.values()[0],
                "SIMULATED"
        );
    }

    private static Shelter createShelter(String id) {

        return new Shelter(
                id,
                "Test Shelter",
                "Barangay A",
                100,
                20,
                "SIMULATED",
                null
        );
    }

    // ======================================
    // ITERATIVE REQUEST SEARCH
    // ======================================

    private static void testIterativeRequestSearch() {

        EvacuationRequest[] requests = {
                createRequest("REQ-001"),
                createRequest("REQ-002"),
                createRequest("REQ-003"),
                createRequest("REQ-004"),
                createRequest("REQ-005")
        };

        check(BinarySearch.searchRequest(requests, "REQ-001") == 0,
                "Iterative: Find first request");

        check(BinarySearch.searchRequest(requests, "REQ-003") == 2,
                "Iterative: Find middle request");

        check(BinarySearch.searchRequest(requests, "REQ-005") == 4,
                "Iterative: Find last request");

        check(BinarySearch.searchRequest(requests, "REQ-999") == -1,
                "Iterative: Missing request");

        check(BinarySearch.searchRequest(requests, "req-003") == 2,
                "Iterative: Case-insensitive search");

        check(BinarySearch.searchRequest(requests, " REQ-003 ") == 2,
                "Iterative: Trims search ID");
    }

    // ======================================
    // RECURSIVE REQUEST SEARCH
    // ======================================

    private static void testRecursiveRequestSearch() {

        EvacuationRequest[] requests = {
                createRequest("REQ-001"),
                createRequest("REQ-002"),
                createRequest("REQ-003"),
                createRequest("REQ-004"),
                createRequest("REQ-005")
        };

        check(BinarySearch.searchRequestRecursive(requests, "REQ-001") == 0,
                "Recursive: Find first request");

        check(BinarySearch.searchRequestRecursive(requests, "REQ-003") == 2,
                "Recursive: Find middle request");

        check(BinarySearch.searchRequestRecursive(requests, "REQ-005") == 4,
                "Recursive: Find last request");

        check(BinarySearch.searchRequestRecursive(requests, "REQ-999") == -1,
                "Recursive: Missing request");

        check(BinarySearch.searchRequestRecursive(requests, "req-003") == 2,
                "Recursive: Case-insensitive search");

        check(BinarySearch.searchRequestRecursive(requests, " REQ-003 ") == 2,
                "Recursive: Trims search ID");
    }

    // ======================================
    // ITERATIVE SHELTER SEARCH
    // ======================================

    private static void testIterativeShelterSearch() {

        Shelter[] shelters = {
                createShelter("SH-001"),
                createShelter("SH-002"),
                createShelter("SH-003"),
                createShelter("SH-004"),
                createShelter("SH-005")
        };

        check(BinarySearch.searchShelter(shelters, "SH-001") == 0,
                "Iterative: Find first shelter");

        check(BinarySearch.searchShelter(shelters, "SH-003") == 2,
                "Iterative: Find middle shelter");

        check(BinarySearch.searchShelter(shelters, "SH-005") == 4,
                "Iterative: Find last shelter");

        check(BinarySearch.searchShelter(shelters, "SH-999") == -1,
                "Iterative: Missing shelter");

        check(BinarySearch.searchShelter(shelters, "sh-003") == 2,
                "Iterative: Case-insensitive search");

        check(BinarySearch.searchShelter(shelters, " SH-003 ") == 2,
                "Iterative: Trims search ID");
    }

    // ======================================
    // RECURSIVE SHELTER SEARCH
    // ======================================

    private static void testRecursiveShelterSearch() {

        Shelter[] shelters = {
                createShelter("SH-001"),
                createShelter("SH-002"),
                createShelter("SH-003"),
                createShelter("SH-004"),
                createShelter("SH-005")
        };

        check(BinarySearch.searchShelterRecursive(shelters, "SH-001") == 0,
                "Recursive: Find first shelter");

        check(BinarySearch.searchShelterRecursive(shelters, "SH-003") == 2,
                "Recursive: Find middle shelter");

        check(BinarySearch.searchShelterRecursive(shelters, "SH-005") == 4,
                "Recursive: Find last shelter");

        check(BinarySearch.searchShelterRecursive(shelters, "SH-999") == -1,
                "Recursive: Missing shelter");

        check(BinarySearch.searchShelterRecursive(shelters, "sh-003") == 2,
                "Recursive: Case-insensitive search");

        check(BinarySearch.searchShelterRecursive(shelters, " SH-003 ") == 2,
                "Recursive: Trims search ID");
    }

    // ======================================
    // REQUEST BOUNDARY TESTS
    // ======================================

    private static void testRequestBoundaries() {

        EvacuationRequest[] empty = {};

        check(BinarySearch.searchRequest(empty, "REQ-001") == -1,
                "Iterative: Empty request array");

        check(BinarySearch.searchRequestRecursive(empty, "REQ-001") == -1,
                "Recursive: Empty request array");

        EvacuationRequest[] single = {
                createRequest("REQ-010")
        };

        check(BinarySearch.searchRequest(single, "REQ-010") == 0,
                "Iterative: Single-element request array");

        check(BinarySearch.searchRequestRecursive(single, "REQ-010") == 0,
                "Recursive: Single-element request array");

        check(BinarySearch.searchRequest(single, "REQ-999") == -1,
                "Iterative: Missing ID in single-element array");

        check(BinarySearch.searchRequestRecursive(single, "REQ-999") == -1,
                "Recursive: Missing ID in single-element array");
    }

    // ======================================
    // SHELTER BOUNDARY TESTS
    // ======================================

    private static void testShelterBoundaries() {

        Shelter[] empty = {};

        check(BinarySearch.searchShelter(empty, "SH-001") == -1,
                "Iterative: Empty shelter array");

        check(BinarySearch.searchShelterRecursive(empty, "SH-001") == -1,
                "Recursive: Empty shelter array");

        Shelter[] single = {
                createShelter("SH-010")
        };

        check(BinarySearch.searchShelter(single, "SH-010") == 0,
                "Iterative: Single-element shelter array");

        check(BinarySearch.searchShelterRecursive(single, "SH-010") == 0,
                "Recursive: Single-element shelter array");

        check(BinarySearch.searchShelter(single, "SH-999") == -1,
                "Iterative: Missing ID in single-element array");

        check(BinarySearch.searchShelterRecursive(single, "SH-999") == -1,
                "Recursive: Missing ID in single-element array");
    }

    // ======================================
    // REQUEST INVALID INPUTS
    // ======================================

    private static void testRequestInvalidInputs() {

        EvacuationRequest[] requests = {
                createRequest("REQ-001")
        };

        check(BinarySearch.searchRequest(null, "REQ-001") == -1,
                "Iterative: Null request array");

        check(BinarySearch.searchRequestRecursive(null, "REQ-001") == -1,
                "Recursive: Null request array");

        check(BinarySearch.searchRequest(requests, null) == -1,
                "Iterative: Null request ID");

        check(BinarySearch.searchRequestRecursive(requests, null) == -1,
                "Recursive: Null request ID");

        check(BinarySearch.searchRequest(requests, "   ") == -1,
                "Iterative: Blank request ID");

        check(BinarySearch.searchRequestRecursive(requests, "   ") == -1,
                "Recursive: Blank request ID");
    }

    // ======================================
    // SHELTER INVALID INPUTS
    // ======================================

    private static void testShelterInvalidInputs() {

        Shelter[] shelters = {
                createShelter("SH-001")
        };

        check(BinarySearch.searchShelter(null, "SH-001") == -1,
                "Iterative: Null shelter array");

        check(BinarySearch.searchShelterRecursive(null, "SH-001") == -1,
                "Recursive: Null shelter array");

        check(BinarySearch.searchShelter(shelters, null) == -1,
                "Iterative: Null shelter ID");

        check(BinarySearch.searchShelterRecursive(shelters, null) == -1,
                "Recursive: Null shelter ID");

        check(BinarySearch.searchShelter(shelters, "   ") == -1,
                "Iterative: Blank shelter ID");

        check(BinarySearch.searchShelterRecursive(shelters, "   ") == -1,
                "Recursive: Blank shelter ID");
    }

    // ======================================
    // NULL ELEMENT TESTS
    // ======================================

    private static void testNullElements() {

        EvacuationRequest[] requests = {
                createRequest("REQ-001"),
                null,
                createRequest("REQ-003")
        };

        Shelter[] shelters = {
                createShelter("SH-001"),
                null,
                createShelter("SH-003")
        };

check(BinarySearch.searchRequest(requests, "REQ-001") == -1,
        "Iterative request: Null middle element returns -1");

        check(BinarySearch.searchRequest(requests, "REQ-003") == -1,
                "Iterative request: Null middle element returns -1");

        check(BinarySearch.searchRequestRecursive(requests, "REQ-003") == -1,
                "Recursive request: Null middle element returns -1");

check(BinarySearch.searchShelter(shelters, "SH-001") == -1,
        "Iterative shelter: Null middle element returns -1");

        check(BinarySearch.searchShelter(shelters, "SH-003") == -1,
                "Iterative shelter: Null middle element returns -1");

        check(BinarySearch.searchShelterRecursive(shelters, "SH-003") == -1,
                "Recursive shelter: Null middle element returns -1");
    }
}
