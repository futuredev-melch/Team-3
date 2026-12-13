
package datastructures;

import classes.ShelterAssignment;

public class CustomStack {

    // Node class
    private static class Node {

        private ShelterAssignment data;
        private Node next;

        public Node(ShelterAssignment data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;
    private int size;

    // Constructor
    public CustomStack() {
        top = null;
        size = 0;
    }

    // Push assignment onto stack
    public void push(ShelterAssignment assignment) {

        if (assignment == null) {
            throw new IllegalArgumentException(
                    "Shelter assignment cannot be null.");
        }

        Node newNode = new Node(assignment);

        newNode.next = top;
        top = newNode;

        size++;
    }

    // Remove and return latest assignment
    public ShelterAssignment pop() {

        if (isEmpty()) {
            return null;
        }

        ShelterAssignment assignment = top.data;

        top = top.next;
        size--;

        return assignment;
    }

    // View latest assignment without removing it
    public ShelterAssignment peek() {

        if (isEmpty()) {
            return null;
        }

        return top.data;
    }

    // Check whether stack is empty
    public boolean isEmpty() {
        return top == null;
    }

    // Return total assignments
    public int size() {
        return size;
    }

    // Display all assignments from newest to oldest
    public void display() {

        if (isEmpty()) {
            System.out.println("No shelter assignments in the stack.");
            return;
        }

        Node current = top;

        System.out.println("\n--- SHELTER ASSIGNMENT STACK ---");

        while (current != null) {

            System.out.println(current.data);
            System.out.println("--------------------------------");

            current = current.next;
        }
    }

    // Search assignment by ID
    public ShelterAssignment search(String assignmentId) {

        if (assignmentId == null || assignmentId.trim().isEmpty()) {
            return null;
        }

        Node current = top;

        while (current != null) {

            if (current.data.getAssignmentId()
                    .equalsIgnoreCase(assignmentId.trim())) {
                return current.data;
            }

            current = current.next;
        }

        return null;
    }
}
