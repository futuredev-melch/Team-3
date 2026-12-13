
package tests;

import algorithms.SequentialSearch;
import classes.EvacuationRequest;
import classes.Shelter;
import enums.DisasterType;
import enums.UrgencyLevel;
import enums.RequestStatus;

public class SequentialSearchTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("      SEQUENTIAL SEARCH TESTS");
        System.out.println("======================================");

        testRequestSearch();
        testRequestBoundaries();
        testRequestInvalidInputs();

        testShelterSearch();
        testShelterBoundaries();
        testShelterInvalidInputs();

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

    private static Shelter createShelter(String id) {

        return new Shelter(
                id,
                "Sample Shelter",
                "Umapad",
                200,
                80,
                "SIMULATED",
                "Test record"
        );
    }

    // ======================================
    // REQUEST SEARCH TESTS
    // ======================================

    private static void testRequestSearch() {

        EvacuationRequest[] requests = {
                createRequest("REQ001"),
                createRequest("REQ002"),
                createRequest("REQ003")
        };

        check("Find request at first position",
                SequentialSearch.searchRequest(requests, "REQ001") == 0);

        check("Find request at middle position",
                SequentialSearch.searchRequest(requests, "REQ002") == 1);

        check("Find request at last position",
                SequentialSearch.searchRequest(requests, "REQ003") == 2);

        check("Missing request returns -1",
                SequentialSearch.searchRequest(requests, "REQ999") == -1);
    }

    private static void testRequestBoundaries() {

        EvacuationRequest[] empty = {};

        check("Empty request array returns -1",
                SequentialSearch.searchRequest(empty, "REQ001") == -1);

        EvacuationRequest[] single = {
                createRequest("REQ004")
        };

        check("Single-element request is found",
                SequentialSearch.searchRequest(single, "REQ004") == 0);
    }

    private static void testRequestInvalidInputs() {

        EvacuationRequest[] requests = {
                createRequest("REQ005")
        };

        check("Null request array returns -1",
                SequentialSearch.searchRequest(null, "REQ005") == -1);

        check("Null request ID returns -1",
                SequentialSearch.searchRequest(requests, null) == -1);

        check("Blank request ID returns -1",
                SequentialSearch.searchRequest(requests, "   ") == -1);
    }

    // ======================================
    // SHELTER SEARCH TESTS
    // ======================================

    private static void testShelterSearch() {

        Shelter[] shelters = {
                createShelter("SH001"),
                createShelter("SH002"),
                createShelter("SH003")
        };

        check("Find shelter at first position",
                SequentialSearch.searchShelter(shelters, "SH001") == 0);

        check("Find shelter at middle position",
                SequentialSearch.searchShelter(shelters, "SH002") == 1);

        check("Find shelter at last position",
                SequentialSearch.searchShelter(shelters, "SH003") == 2);

        check("Missing shelter returns -1",
                SequentialSearch.searchShelter(shelters, "SH999") == -1);
    }

    private static void testShelterBoundaries() {

        Shelter[] empty = {};

        check("Empty shelter array returns -1",
                SequentialSearch.searchShelter(empty, "SH001") == -1);

        Shelter[] single = {
                createShelter("SH004")
        };

        check("Single-element shelter is found",
                SequentialSearch.searchShelter(single, "SH004") == 0);
    }

    private static void testShelterInvalidInputs() {

        Shelter[] shelters = {
                createShelter("SH005")
        };

        check("Null shelter array returns -1",
                SequentialSearch.searchShelter(null, "SH005") == -1);

        check("Null shelter ID returns -1",
                SequentialSearch.searchShelter(shelters, null) == -1);

        check("Blank shelter ID returns -1",
                SequentialSearch.searchShelter(shelters, "   ") == -1);
    }
}
