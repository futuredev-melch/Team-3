
package tests;

import algorithms.SelectionSort;
import classes.Shelter;

import java.util.Arrays;

public class SelectionSortTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       SELECTION SORT TESTS");
        System.out.println("======================================");

        testIntegerSorting();
        testIntegerBoundaries();
        testIntegerInvalidInput();

        testShelterSorting();
        testShelterBoundaries();
        testShelterInvalidInput();
        testNullOccupancy();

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

    private static Shelter createShelter(String id, Integer occupancy) {

        return new Shelter(
                id,
                "Test Shelter",
                "Umapad",
                200,
                occupancy,
                "SIMULATED",
                "Test record"
        );
    }

    // ======================================
    // INTEGER ARRAY TESTS
    // ======================================

    private static void testIntegerSorting() {

        int[] values = {5, 2, 8, 1, 3};

        SelectionSort.sort(values);

        check("Sorts unsorted integer array",
                Arrays.equals(values, new int[]{1, 2, 3, 5, 8}));

        int[] reversed = {9, 7, 5, 3, 1};

        SelectionSort.sort(reversed);

        check("Sorts reverse-ordered integer array",
                Arrays.equals(reversed, new int[]{1, 3, 5, 7, 9}));

        int[] sorted = {1, 2, 3, 4, 5};

        SelectionSort.sort(sorted);

        check("Handles already sorted integer array",
                Arrays.equals(sorted, new int[]{1, 2, 3, 4, 5}));

        int[] duplicates = {4, 2, 4, 1, 2};

        SelectionSort.sort(duplicates);

        check("Handles duplicate integer values",
                Arrays.equals(duplicates, new int[]{1, 2, 2, 4, 4}));

        int[] negative = {-5, 3, -1, 0, 2};

        SelectionSort.sort(negative);

        check("Handles negative and positive integers",
                Arrays.equals(negative, new int[]{-5, -1, 0, 2, 3}));
    }

    private static void testIntegerBoundaries() {

        int[] empty = {};

        SelectionSort.sort(empty);

        check("Handles empty integer array", empty.length == 0);

        int[] single = {10};

        SelectionSort.sort(single);

        check("Handles single-element integer array",
                Arrays.equals(single, new int[]{10}));

        int[] twoElements = {9, 2};

        SelectionSort.sort(twoElements);

        check("Handles two-element integer array",
                Arrays.equals(twoElements, new int[]{2, 9}));
    }

    private static void testIntegerInvalidInput() {

        boolean exceptionThrown = false;

        try {
            SelectionSort.sort((int[]) null);
        } catch (IllegalArgumentException e) {
            exceptionThrown = true;
        }

        check("Null integer array throws IllegalArgumentException",
                exceptionThrown);
    }

    // ======================================
    // SHELTER SORTING TESTS
    // ======================================

    private static void testShelterSorting() {

        Shelter[] shelters = {
                createShelter("SH001", 80),
                createShelter("SH002", 20),
                createShelter("SH003", 60),
                createShelter("SH004", 10)
        };

        SelectionSort.sort(shelters);

        check("Sorts shelters by occupancy ascending",
                occupancyOrder(shelters, 10, 20, 60, 80));

        Shelter[] sorted = {
                createShelter("SH005", 10),
                createShelter("SH006", 20),
                createShelter("SH007", 30)
        };

        SelectionSort.sort(sorted);

        check("Handles already sorted shelters",
                occupancyOrder(sorted, 10, 20, 30));

        Shelter[] reversed = {
                createShelter("SH008", 90),
                createShelter("SH009", 60),
                createShelter("SH010", 30)
        };

        SelectionSort.sort(reversed);

        check("Sorts reverse-ordered shelters",
                occupancyOrder(reversed, 30, 60, 90));

        Shelter[] duplicates = {
                createShelter("SH011", 40),
                createShelter("SH012", 20),
                createShelter("SH013", 40),
                createShelter("SH014", 20)
        };

        SelectionSort.sort(duplicates);

        check("Handles duplicate shelter occupancies",
                occupancyOrder(duplicates, 20, 20, 40, 40));
    }

    private static void testShelterBoundaries() {

        Shelter[] empty = {};

        SelectionSort.sort(empty);

        check("Handles empty shelter array",
                empty.length == 0);

        Shelter[] single = {
                createShelter("SH015", 50)
        };

        SelectionSort.sort(single);

        check("Handles single-element shelter array",
                single.length == 1
                        && single[0].getCurrentOccupancy() == 50);
    }

    private static void testShelterInvalidInput() {

        boolean exceptionThrown = false;

        try {
            SelectionSort.sort((Shelter[]) null);
        } catch (IllegalArgumentException e) {
            exceptionThrown = true;
        }

        check("Null shelter array throws IllegalArgumentException",
                exceptionThrown);
    }

    private static void testNullOccupancy() {

        Shelter[] shelters = {
                createShelter("SH016", 50),
                createShelter("SH017", null),
                createShelter("SH018", 20),
                createShelter("SH019", null)
        };

        SelectionSort.sort(shelters);

        check("Places known occupancies before unknown occupancies",
                shelters[0].getCurrentOccupancy() == 20
                        && shelters[1].getCurrentOccupancy() == 50
                        && shelters[2].getCurrentOccupancy() == null
                        && shelters[3].getCurrentOccupancy() == null);

        check("Preserves all shelter records",
                shelters.length == 4);
    }

    // ======================================
    // HELPER METHOD
    // ======================================

    private static boolean occupancyOrder(
            Shelter[] shelters,
            int... expected) {

        if (shelters.length != expected.length) {
            return false;
        }

        for (int i = 0; i < shelters.length; i++) {

            if (shelters[i] == null
                    || shelters[i].getCurrentOccupancy() == null
                    || shelters[i].getCurrentOccupancy() != expected[i]) {
                return false;
            }
        }

        return true;
    }
}
