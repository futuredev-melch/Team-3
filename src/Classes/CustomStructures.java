package evacuation;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class CustomStructures {

    // =========================================================================
    // 1. Custom Singly Linked List: Household Movement History
    // =========================================================================
    public static class MovementHistoryList {
        private static class Node {
            final String movementEvent;
            Node next;

            Node(String movementEvent) {
                this.movementEvent = movementEvent;
            }
        }

        private Node head;
        private Node tail;
        private int size;

        public void addMovement(String event) {
            if (event == null || event.isBlank()) {
                throw new IllegalArgumentException("Movement event cannot be blank.");
            }
            Node newNode = new Node(event.trim());
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
            size++;
        }

        public void prependMovement(String event) {
            if (event == null || event.isBlank()) {
                throw new IllegalArgumentException("Movement event cannot be blank.");
            }
            Node newNode = new Node(event.trim());
            if (head == null) {
                head = tail = newNode;
            } else {
                newNode.next = head;
                head = newNode;
            }
            size++;
        }

        public String removeLatestMovement() {
            if (isEmpty()) {
                throw new NoSuchElementException("Movement history is empty.");
            }
            if (head == tail) {
                String val = head.movementEvent;
                head = tail = null;
                size = 0;
                return val;
            }
            Node curr = head;
            while (curr.next != tail) {
                curr = curr.next;
            }
            String val = tail.movementEvent;
            tail = curr;
            tail.next = null;
            size--;
            return val;
        }

        public String getAt(int index) {
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException("Invalid movement index: " + index);
            }
            Node curr = head;
            for (int i = 0; i < index; i++) {
                curr = curr.next;
            }
            return curr.movementEvent;
        }

        public boolean contains(String event) {
            Node curr = head;
            while (curr != null) {
                if (curr.movementEvent.equals(event)) {
                    return true;
                }
                curr = curr.next;
            }
            return false;
        }

        public int size() { return size; }
        public boolean isEmpty() { return size == 0; }

        public List<String> toList() {
            List<String> list = new ArrayList<>(size);
            Node curr = head;
            while (curr != null) {
                list.add(curr.movementEvent);
                curr = curr.next;
            }
            return list;
        }
    }

    // =========================================================================
    // 2. Custom Stack: Reversing the Latest Shelter Assignment
    // =========================================================================
    public static class AssignmentStack<T> {
        private static class Node<E> {
            final E data;
            Node<E> next;

            Node(E data) {
                this.data = data;
            }
        }

        private Node<T> top;
        private int size;

        public void push(T item) {
            if (item == null) {
                throw new IllegalArgumentException("Cannot push null item onto stack.");
            }
            Node<T> node = new Node<>(item);
            node.next = top;
            top = node;
            size++;
        }

        public T pop() {
            if (isEmpty()) {
                throw new NoSuchElementException("Assignment stack is empty; nothing to reverse.");
            }
            T val = top.data;
            top = top.next;
            size--;
            return val;
        }

        public T peek() {
            if (isEmpty()) {
                throw new NoSuchElementException("Assignment stack is empty.");
            }
            return top.data;
        }

        public boolean isEmpty() { return size == 0; }
        public int size() { return size; }
    }

    // =========================================================================
    // 3. Custom Queue: Shelter Intake Processing (FIFO)
    // =========================================================================
    public static class ShelterIntakeQueue<T> {
        private static class Node<E> {
            final E data;
            Node<E> next;

            Node(E data) {
                this.data = data;
            }
        }

        private Node<T> front;
        private Node<T> rear;
        private int size;

        public void enqueue(T item) {
            if (item == null) {
                throw new IllegalArgumentException("Cannot enqueue null item.");
            }
            Node<T> node = new Node<>(item);
            if (rear == null) {
                front = rear = node;
            } else {
                rear.next = node;
                rear = node;
            }
            size++;
        }

        public T dequeue() {
            if (isEmpty()) {
                throw new NoSuchElementException("Shelter intake queue is empty.");
            }
            T val = front.data;
            front = front.next;
            if (front == null) {
                rear = null;
            }
            size--;
            return val;
        }

        public T peek() {
            if (isEmpty()) {
                throw new NoSuchElementException("Shelter intake queue is empty.");
            }
            return front.data;
        }

        public boolean isEmpty() { return size == 0; }
        public int size() { return size; }
    }

    // =========================================================================
    // 4. Custom Max-Heap: Priority-Based Processing
    // =========================================================================
    public static class PriorityRequestMaxHeap {
        private Models.EvacuationRequest[] heap;
        private int size;

        public PriorityRequestMaxHeap(int initialCapacity) {
            if (initialCapacity <= 0) {
                throw new IllegalArgumentException("Heap initial capacity must be positive.");
            }
            this.heap = new Models.EvacuationRequest[initialCapacity];
            this.size = 0;
        }

        public void insert(Models.EvacuationRequest request) {
            if (request == null) {
                throw new IllegalArgumentException("Request cannot be null.");
            }
            if (size == heap.length) {
                grow();
            }
            heap[size] = request;
            siftUp(size);
            size++;
        }

        public Models.EvacuationRequest extractMax() {
            if (isEmpty()) {
                throw new NoSuchElementException("Priority heap is empty.");
            }
            Models.EvacuationRequest max = heap[0];
            size--;
            heap[size] = null;
            if (size > 0) {
                heap[0] = heap[size];
                heap[size] = null;
                siftDown(0);
            }
            return max;
        }

        public Models.EvacuationRequest peekMax() {
            if (isEmpty()) {
                throw new NoSuchElementException("Priority heap is empty.");
            }
            return heap[0];
        }

        public int size() { return size; }
        public boolean isEmpty() { return size == 0; }

        private void grow() {
            Models.EvacuationRequest[] next = new Models.EvacuationRequest[heap.length * 2];
            System.arraycopy(heap, 0, next, 0, heap.length);
            heap = next;
        }

        private boolean hasHigherPriority(Models.EvacuationRequest a, Models.EvacuationRequest b) {
            if (a.getPriorityScore() != b.getPriorityScore()) {
                return a.getPriorityScore() > b.getPriorityScore();
            }
            if (a.getHousehold().getUrgencyLevel() != b.getHousehold().getUrgencyLevel()) {
                return a.getHousehold().getUrgencyLevel() < b.getHousehold().getUrgencyLevel();
            }
            return a.getTimestamp() < b.getTimestamp();
        }

        private void siftUp(int idx) {
            while (idx > 0) {
                int parent = (idx - 1) / 2;
                if (hasHigherPriority(heap[idx], heap[parent])) {
                    swap(idx, parent);
                    idx = parent;
                } else {
                    break;
                }
            }
        }

        private void siftDown(int idx) {
            while (true) {
                int left = 2 * idx + 1;
                int right = 2 * idx + 2;
                int best = idx;

                if (left < size && hasHigherPriority(heap[left], heap[best])) {
                    best = left;
                }
                if (right < size && hasHigherPriority(heap[right], heap[best])) {
                    best = right;
                }
                if (best != idx) {
                    swap(idx, best);
                    idx = best;
                } else {
                    break;
                }
            }
        }

        private void swap(int i, int j) {
            Models.EvacuationRequest tmp = heap[i];
            heap[i] = heap[j];
            heap[j] = tmp;
        }
    }

    // =========================================================================
    // 5. Custom Binary Search Tree (BST): Household ID Indexing
    // =========================================================================
    public static class HouseholdBST {
        private static class TreeNode {
            final int householdId;
            Models.Household household;
            TreeNode left;
            TreeNode right;

            TreeNode(Models.Household household) {
                this.householdId = household.getId();
                this.household = household;
            }
        }

        private TreeNode root;
        private int size;

        public void insert(Models.Household household) {
            if (household == null) {
                throw new IllegalArgumentException("Household cannot be null.");
            }
            root = insertRec(root, household);
            size++;
        }

        private TreeNode insertRec(TreeNode node, Models.Household household) {
            if (node == null) {
                return new TreeNode(household);
            }
            int id = household.getId();
            if (id < node.householdId) {
                node.left = insertRec(node.left, household);
            } else if (id > node.householdId) {
                node.right = insertRec(node.right, household);
            } else {
                throw new IllegalArgumentException("Duplicate Household ID in BST: " + id);
            }
            return node;
        }

        public Models.Household search(int householdId) {
            TreeNode curr = root;
            while (curr != null) {
                if (householdId == curr.householdId) {
                    return curr.household;
                } else if (householdId < curr.householdId) {
                    curr = curr.left;
                } else {
                    curr = curr.right;
                }
            }
            return null;
        }

        public boolean delete(int householdId) {
            if (search(householdId) == null) {
                return false;
            }
            root = deleteRec(root, householdId);
            size--;
            return true;
        }

        private TreeNode deleteRec(TreeNode node, int id) {
            if (node == null) return null;

            if (id < node.householdId) {
                node.left = deleteRec(node.left, id);
            } else if (id > node.householdId) {
                node.right = deleteRec(node.right, id);
            } else {
                if (node.left == null) return node.right;
                if (node.right == null) return node.left;

                TreeNode successor = minNode(node.right);
                node.household = successor.household;
                node.right = deleteRec(node.right, successor.householdId);
            }
            return node;
        }

        private TreeNode minNode(TreeNode node) {
            while (node.left != null) {
                node = node.left;
            }
            return node;
        }

        public List<Models.Household> inOrderTraversal() {
            List<Models.Household> result = new ArrayList<>(size);
            inOrderRec(root, result);
            return result;
        }

        private void inOrderRec(TreeNode node, List<Models.Household> result) {
            if (node == null) return;
            inOrderRec(node.left, result);
            result.add(node.household);
            inOrderRec(node.right, result);
        }

        public int size() { return size; }
        public boolean isEmpty() { return size == 0; }
    }
}
