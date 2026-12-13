
package datastructures;

import classes.MovementRecord;
import java.util.ArrayList;
import java.util.List;

public class CustomLinkedList {

    // Node stores one MovementRecord and a reference
    // to the next node.
    private static class Node {
        private MovementRecord data;
        private Node next;

        public Node(MovementRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public CustomLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }
    // Return all movement records as a separate list
public List<MovementRecord> getAllRecords() {

    List<MovementRecord> records = new ArrayList<>();

    Node current = head;

    while (current != null) {
        records.add(current.data);
        current = current.next;
    }

    return records;
}
    // Add a movement record at the end of the list.
    public void add(MovementRecord record) {

        if (record == null) {
            throw new IllegalArgumentException(
                    "Movement record cannot be null.");
        }

        Node newNode = new Node(record);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        size++;
    }

    // Find a movement record using its movement ID.
    public MovementRecord findByMovementId(String movementId) {

        if (movementId == null || movementId.trim().isEmpty()) {
            return null;
        }

        Node current = head;

        while (current != null) {

            if (current.data.getMovementId().equals(movementId)) {
                return current.data;
            }

            current = current.next;
        }

        return null;
    }

    // Display all movement records belonging to a household.
    public void displayByHouseholdId(String householdId) {

        if (householdId == null || householdId.trim().isEmpty()) {
            System.out.println("Invalid household ID.");
            return;
        }

        Node current = head;
        boolean found = false;

        System.out.println(
                "--- MOVEMENT HISTORY: " + householdId + " ---");

        while (current != null) {

            if (current.data.getHouseholdId().equals(householdId)) {
                System.out.println(current.data);
                System.out.println("-------------------------");
                found = true;
            }

            current = current.next;
        }

        if (!found) {
            System.out.println(
                    "No movement history found for " + householdId);
        }
    }

    // Remove a movement record using its movement ID.
    public boolean remove(String movementId) {

        if (movementId == null || movementId.trim().isEmpty()
                || head == null) {
            return false;
        }

        // If the first node is the target.
        if (head.data.getMovementId().equals(movementId)) {

            head = head.next;
            size--;

            if (head == null) {
                tail = null;
            }

            return true;
        }

        Node current = head;

        while (current.next != null) {

            if (current.next.data.getMovementId().equals(movementId)) {

                Node removedNode = current.next;
                current.next = removedNode.next;

                if (removedNode == tail) {
                    tail = current;
                }

                size--;
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // Display every movement record.
    public void displayAll() {

        if (isEmpty()) {
            System.out.println("No movement records available.");
            return;
        }

        Node current = head;

        while (current != null) {
            System.out.println(current.data);
            System.out.println("-------------------------");

            current = current.next;
        }
    }

    // Check whether the list is empty.
    public boolean isEmpty() {
        return size == 0;
    }

    // Return the number of records.
    public int size() {
        return size;
    }
}
