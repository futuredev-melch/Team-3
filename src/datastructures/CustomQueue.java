
package datastructures;

public class CustomQueue<T> {

    private Object[] queue;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    // Constructor
    public CustomQueue(int capacity) {

        if (capacity <= 0) {
            throw new IllegalArgumentException(
                "Queue capacity must be greater than zero."
            );
        }

        this.capacity = capacity;
        this.queue = new Object[capacity];

        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    // Add an element to the rear
    public boolean enqueue(T element) {

        if (element == null || isFull()) {
            return false;
        }

        rear = (rear + 1) % capacity;
        queue[rear] = element;
        size++;

        return true;
    }

    // Remove and return the front element
    @SuppressWarnings("unchecked")
    public T dequeue() {

        if (isEmpty()) {
            return null;
        }

        T element = (T) queue[front];

        queue[front] = null;
        front = (front + 1) % capacity;
        size--;

        if (size == 0) {
            front = 0;
            rear = -1;
        }

        return element;
    }

    // View the front element without removing it
    @SuppressWarnings("unchecked")
    public T peek() {

        if (isEmpty()) {
            return null;
        }

        return (T) queue[front];
    }

    // Check whether the queue is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Check whether the queue is full
    public boolean isFull() {
        return size == capacity;
    }

    // Return the current number of elements
    public int size() {
        return size;
    }

    // Return maximum capacity
    public int getCapacity() {
        return capacity;
    }

    // Display elements from front to rear
    @SuppressWarnings("unchecked")
    public void display() {

        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.println("\nSHELTER INTAKE QUEUE");

        for (int i = 0; i < size; i++) {

            int index = (front + i) % capacity;

            T element = (T) queue[index];

            System.out.println((i + 1) + ". " + element);
        }
    }

    // Remove all elements
    public void clear() {

        queue = new Object[capacity];

        front = 0;
        rear = -1;
        size = 0;
    }
}
