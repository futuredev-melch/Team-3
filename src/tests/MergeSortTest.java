
package tests;

import algorithms.MergeSort;
import classes.Shelter;

import java.util.Arrays;

public class MergeSortTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("          MERGE SORT TESTS");
        System.out.println("======================================");

        testIntegerSorting();
        testIntegerBoundaries();
        testIntegerInvalidInput();

        testShelterSorting();
        testShelterBoundaries();
        testShelterInvalidInput();
        testNullCapacities();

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

    private static Shelter createShelter(
            String id, Integer capacity, Integer occupancy) {

        return new Shelter(
                id,
                "Test Shelter " + id,
                "Mandaue",
                capacity,
                occupancy,
                "SIMULATED",
                "Test data"
        );
    }

    // ======================================
    // INTEGER ARRAY TESTS
    // ======================================

    private static void testIntegerSorting() {

        int[] values = {8, 3, 6, 1, 9, 2};

        MergeSort.sort(values);

        check("Sorts unsorted integer array",
                Arrays.equals(values, new int[]{1, 2, 3, 6, 8, 9}));

        int[] reversed = {9, 7, 5, 3, 1};

        MergeSort.sort(reversed);

        check("Sorts reverse-ordered integer array",
                Arrays.equals(reversed, new int[]{1, 3, 5, 7, 9}));

        int[] sorted = {1, 2, 3, 4, 5};

        MergeSort.sort(sorted);

        check("Handles already sorted integer array",
                Arrays.equals(sorted, new int[]{1, 2, 3, 4, 5}));

        int[] duplicates = {4, 2, 4, 1, 2, 4};

        MergeSort.sort(duplicates);

        check("Handles duplicate integer values",
                Arrays.equals(duplicates, new int[]{1, 2, 2, 4, 4, 4}));

        int[] negative = {-5, 3, -1, 0, 2};

        MergeSort.sort(negative);

        check("Handles negative and positive integers",
                Arrays.equals(negative, new int[]{-5, -1, 0, 2, 3}));
    }

    private static void testIntegerBoundaries() {

        int[] empty = {};

        MergeSort.sort(empty);

        check("Handles empty integer array",
                empty.length == 0);

        int[] single = {10};

        MergeSort.sort(single);

        check("Handles single-element integer array",
                Arrays.equals(single, new int[]{10}));

        int[] twoElements = {9, 2};

        MergeSort.sort(twoElements);

        check("Handles two-element integer array",
                Arrays.equals(twoElements, new int[]{2, 9}));
    }

    private static void testIntegerInvalidInput() {

        boolean exceptionThrown = false;

        try {
            MergeSort.sort((int[]) null);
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
                createShelter("SH001", 200, 150), // 50 slots
                createShelter("SH002", 250, 100), // 150 slots
                createShelter("SH003", 180, 80),  // 100 slots
                createShelter("SH004", 300, 100)  // 200 slots
        };

        MergeSort.sort(shelters);

        check("Sorts shelters by available capacity descending",
                availableSlotsOrder(shelters, 200, 150, 100, 50));

        Shelter[] reversed = {
                createShelter("SH005", 100, 90),  // 10 slots
                createShelter("SH006", 200, 100), // 100 slots
                createShelter("SH007", 150, 50),  // 100 slots
                createShelter("SH008", 300, 100)  // 200 slots
        };

        MergeSort.sort(reversed);

        check("Sorts reverse-ordered shelter capacities",
                availableSlotsOrder(reversed, 200, 100, 100, 10));

        Shelter[] sorted = {
                createShelter("SH009", 300, 100), // 200 slots
                createShelter("SH010", 250, 100), // 150 slots
                createShelter("SH011", 180, 80),  // 100 slots
                createShelter("SH012", 200, 150)  // 50 slots
        };

        MergeSort.sort(sorted);

        check("Handles already sorted shelter capacities",
                availableSlotsOrder(sorted, 200, 150, 100, 50));
    }

    private static void testShelterBoundaries() {

        Shelter[] empty = {};

        MergeSort.sort(empty);

        check("Handles empty shelter array",
                empty.length == 0);

        Shelter[] single = {
                createShelter("SH013", 100, 40)
        };

        MergeSort.sort(single);

        check("Handles single-element shelter array",
                single.length == 1
                        && single[0].getAvailableSlots() == 60);

        Shelter[] duplicates = {
                createShelter("SH014", 200, 100),
                createShelter("SH015", 150, 50),
                createShelter("SH016", 300, 200)
        };

        MergeSort.sort(duplicates);

        check("Handles duplicate available capacities",
                availableSlotsOrder(duplicates, 100, 100, 100));

        check("Preserves order of equal-capacity shelters",
                duplicates[0].getShelterId().equals("SH014")
                        && duplicates[1].getShelterId().equals("SH015")
                        && duplicates[2].getShelterId().equals("SH016"));
    }

    private static void testShelterInvalidInput() {

        boolean exceptionThrown = false;

        try {
            MergeSort.sort((Shelter[]) null);
        } catch (IllegalArgumentException e) {
            exceptionThrown = true;
        }

        check("Null shelter array throws IllegalArgumentException",
                exceptionThrown);
    }

    private static void testNullCapacities() {

        Shelter[] shelters = {
                createShelter("SH017", 200, 100), // 100 slots
                createShelter("SH018", null, 50), // Unknown
                createShelter("SH019", 300, 100), // 200 slots
                createShelter("SH020", 150, 50)   // 100 slots
        };

        MergeSort.sort(shelters);

        check("Places unknown capacities last",
                shelters[3].getAvailableSlots() == null);

check("Sorts known capacities before unknown capacities",
        availableSlotsOrder(shelters, 200, 100, 100, null));

        check("Retains the shelter with unknown capacity",
                shelters[3].getShelterId().equals("SH018"));
    }

    // ======================================
    // HELPER METHODS
    // ======================================

private static boolean availableSlotsOrder(
        Shelter[] shelters, Integer... expected) {

    if (shelters.length != expected.length) {
        return false;
    }

    for (int i = 0; i < shelters.length; i++) {

        if (shelters[i] == null
                || !java.util.Objects.equals(
                        expected[i], shelters[i].getAvailableSlots())) {
            return false;
        }
    }

    return true;
    }
}
