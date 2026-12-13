
package tests;

import datastructures.CustomQueue;

public class CustomQueueTest {

    public static void main(String[] args) {

        testEnqueue();
        testDequeue();
        testPeek();
        testFIFO();
        testEmptyQueue();
        testFullQueue();
        testCircularArray();
        testClear();
        testInvalidCapacity();
        testNullElement();

        System.out.println("\n================================");
        System.out.println("ALL CUSTOM QUEUE TESTS PASSED!");
        System.out.println("================================");
    }

    private static void testEnqueue() {

        CustomQueue<String> queue = new CustomQueue<>(5);

        check(queue.enqueue("HH-001"), "Enqueue first household");
        check(queue.enqueue("HH-002"), "Enqueue second household");
        check(queue.size() == 2, "Check queue size");
    }

    private static void testDequeue() {

        CustomQueue<String> queue = new CustomQueue<>(5);

        queue.enqueue("HH-001");
        queue.enqueue("HH-002");

        check("HH-001".equals(queue.dequeue()),
                "Dequeue first household");

        check(queue.size() == 1,
                "Check size after dequeue");
    }

    private static void testPeek() {

        CustomQueue<String> queue = new CustomQueue<>(5);

        queue.enqueue("HH-001");
        queue.enqueue("HH-002");

        check("HH-001".equals(queue.peek()),
                "Peek front household");

        check(queue.size() == 2,
                "Peek does not remove element");
    }

    private static void testFIFO() {

        CustomQueue<String> queue = new CustomQueue<>(5);

        queue.enqueue("HH-001");
        queue.enqueue("HH-002");
        queue.enqueue("HH-003");

        check("HH-001".equals(queue.dequeue()),
                "FIFO: First household");

        check("HH-002".equals(queue.dequeue()),
                "FIFO: Second household");

        check("HH-003".equals(queue.dequeue()),
                "FIFO: Third household");
    }

    private static void testEmptyQueue() {

        CustomQueue<String> queue = new CustomQueue<>(3);

        check(queue.isEmpty(), "New queue is empty");
        check(queue.dequeue() == null, "Dequeue empty queue");
        check(queue.peek() == null, "Peek empty queue");
        check(queue.size() == 0, "Empty queue size");
    }

    private static void testFullQueue() {

        CustomQueue<String> queue = new CustomQueue<>(2);

        queue.enqueue("HH-001");
        queue.enqueue("HH-002");

        check(queue.isFull(), "Queue is full");

        check(!queue.enqueue("HH-003"),
                "Reject enqueue when full");

        check(queue.size() == 2,
                "Size unchanged after rejected enqueue");
    }

    private static void testCircularArray() {

        CustomQueue<String> queue = new CustomQueue<>(3);

        queue.enqueue("HH-001");
        queue.enqueue("HH-002");
        queue.enqueue("HH-003");

        queue.dequeue();
        queue.dequeue();

        check(queue.enqueue("HH-004"),
                "Reuse available array position");

        check(queue.enqueue("HH-005"),
                "Reuse another array position");

        check("HH-003".equals(queue.dequeue()),
                "Circular FIFO: Third household");

        check("HH-004".equals(queue.dequeue()),
                "Circular FIFO: Fourth household");

        check("HH-005".equals(queue.dequeue()),
                "Circular FIFO: Fifth household");
    }

    private static void testClear() {

        CustomQueue<String> queue = new CustomQueue<>(5);

        queue.enqueue("HH-001");
        queue.enqueue("HH-002");

        queue.clear();

        check(queue.isEmpty(), "Clear empties queue");
        check(queue.size() == 0, "Clear resets size");

        check(queue.enqueue("HH-003"),
                "Enqueue after clear");
    }

    private static void testInvalidCapacity() {

        boolean exceptionThrown = false;

        try {
            new CustomQueue<String>(0);
        } catch (IllegalArgumentException e) {
            exceptionThrown = true;
        }

        check(exceptionThrown, "Reject zero capacity");
    }

    private static void testNullElement() {

        CustomQueue<String> queue = new CustomQueue<>(3);

        check(!queue.enqueue(null),
                "Reject null element");

        check(queue.isEmpty(),
                "Queue remains empty after null insertion");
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
