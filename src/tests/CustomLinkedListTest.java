
package tests;

import classes.MovementRecord;
import datastructures.CustomLinkedList;

import java.util.List;

public class CustomLinkedListTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("    CUSTOM LINKED LIST TESTS");
        System.out.println("======================================");

        testNewListIsEmpty();
        testAddRecord();
        testAddMultipleRecords();
        testFindExistingRecord();
        testFindMissingRecord();
        testFindInvalidID();
        testRemoveFirstRecord();
        testRemoveMiddleRecord();
        testRemoveLastRecord();
        testRemoveMissingRecord();
        testRemoveInvalidID();
        testRemoveFromEmptyList();
        testAddNullRecord();
        testGetAllRecords();
        testGetAllRecordsIndependence();

        System.out.println("\n======================================");
        System.out.println("             TEST RESULTS");
        System.out.println("======================================");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total : " + (passed + failed));
        System.out.println("======================================");
    }

    private static MovementRecord createRecord(String id) {
        return new MovementRecord(
                id,
                "HH001",
                "Umapad",
                "Tipolo",
                "COMPLETED"
        );
    }

    private static void check(String testName, boolean condition) {

        if (condition) {
            passed++;
            System.out.println("[PASS] " + testName);
        } else {
            failed++;
            System.out.println("[FAIL] " + testName);
        }
    }

    private static void testNewListIsEmpty() {

        CustomLinkedList list = new CustomLinkedList();

        check("New list is empty", list.isEmpty());
        check("New list has size zero", list.size() == 0);
    }

    private static void testAddRecord() {

        CustomLinkedList list = new CustomLinkedList();
        MovementRecord record = createRecord("MV001");

        list.add(record);

        check("Add increases list size", list.size() == 1);
        check("List is not empty after adding",
                !list.isEmpty());
        check("Added record can be found",
                list.findByMovementId("MV001") == record);
    }

    private static void testAddMultipleRecords() {

        CustomLinkedList list = new CustomLinkedList();

        list.add(createRecord("MV002"));
        list.add(createRecord("MV003"));
        list.add(createRecord("MV004"));

        check("Multiple records are added",
                list.size() == 3);
    }

    private static void testFindExistingRecord() {

        CustomLinkedList list = new CustomLinkedList();
        MovementRecord record = createRecord("MV005");

        list.add(record);

        check("Find returns the correct record",
                list.findByMovementId("MV005") == record);
    }

    private static void testFindMissingRecord() {

        CustomLinkedList list = new CustomLinkedList();

        list.add(createRecord("MV006"));

        check("Missing movement ID returns null",
                list.findByMovementId("MV999") == null);
    }

    private static void testFindInvalidID() {

        CustomLinkedList list = new CustomLinkedList();

        list.add(createRecord("MV007"));

        check("Find with null ID returns null",
                list.findByMovementId(null) == null);

        check("Find with blank ID returns null",
                list.findByMovementId("   ") == null);
    }

    private static void testRemoveFirstRecord() {

        CustomLinkedList list = new CustomLinkedList();

        list.add(createRecord("MV008"));
        list.add(createRecord("MV009"));

        boolean removed = list.remove("MV008");

        check("Remove first record succeeds", removed);
        check("First record is no longer found",
                list.findByMovementId("MV008") == null);
        check("List size decreases correctly", list.size() == 1);
    }

    private static void testRemoveMiddleRecord() {

        CustomLinkedList list = new CustomLinkedList();

        list.add(createRecord("MV010"));
        list.add(createRecord("MV011"));
        list.add(createRecord("MV012"));

        boolean removed = list.remove("MV011");

        check("Remove middle record succeeds", removed);
        check("Middle record is no longer found",
                list.findByMovementId("MV011") == null);
        check("Remaining list size is two", list.size() == 2);
    }

    private static void testRemoveLastRecord() {

        CustomLinkedList list = new CustomLinkedList();

        list.add(createRecord("MV013"));
        list.add(createRecord("MV014"));

        boolean removed = list.remove("MV014");

        check("Remove last record succeeds", removed);
        check("Last record is no longer found",
                list.findByMovementId("MV014") == null);
        check("List size decreases correctly", list.size() == 1);

        list.add(createRecord("MV015"));

        check("List accepts a new record after tail removal",
                list.size() == 2);
    }

    private static void testRemoveMissingRecord() {

        CustomLinkedList list = new CustomLinkedList();

        list.add(createRecord("MV016"));

        check("Removing missing ID returns false",
                !list.remove("MV999"));

        check("Missing removal does not change size",
                list.size() == 1);
    }

    private static void testRemoveInvalidID() {

        CustomLinkedList list = new CustomLinkedList();

        list.add(createRecord("MV017"));

        check("Remove with null ID returns false",
                !list.remove(null));

        check("Remove with blank ID returns false",
                !list.remove("   "));

        check("Invalid removal does not change size",
                list.size() == 1);
    }

    private static void testRemoveFromEmptyList() {

        CustomLinkedList list = new CustomLinkedList();

        check("Remove from empty list returns false",
                !list.remove("MV018"));

        check("Empty list remains empty",
                list.isEmpty());
    }

    private static void testAddNullRecord() {

        CustomLinkedList list = new CustomLinkedList();
        boolean exceptionThrown = false;

        try {
            list.add(null);
        } catch (IllegalArgumentException e) {
            exceptionThrown = true;
        }

        check("Adding null throws IllegalArgumentException",
                exceptionThrown);

        check("Invalid addition does not change list size",
                list.size() == 0);
    }

    private static void testGetAllRecords() {

        CustomLinkedList list = new CustomLinkedList();

        MovementRecord first = createRecord("MV019");
        MovementRecord second = createRecord("MV020");

        list.add(first);
        list.add(second);

        List<MovementRecord> records = list.getAllRecords();

        check("Get all records returns correct count",
                records.size() == 2);

        check("Records retain insertion order",
                records.get(0) == first && records.get(1) == second);
    }

    private static void testGetAllRecordsIndependence() {

        CustomLinkedList list = new CustomLinkedList();

        list.add(createRecord("MV021"));

        List<MovementRecord> records = list.getAllRecords();

        records.clear();

        check("Clearing returned list does not clear linked list",
                list.size() == 1);
    }
}
