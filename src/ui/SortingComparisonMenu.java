
package ui;

import algorithms.BubbleSort;
import algorithms.SelectionSort;
import algorithms.InsertionSort;
import algorithms.MergeSort;
import algorithms.QuickSort;

import java.util.Arrays;
import java.util.Scanner;

public class SortingComparisonMenu {

    private static final String GREEN = "\u001B[32m";
    private static final String WHITE = "\u001B[37m";
    private static final String CYAN = "\u001B[36m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED = "\u001B[31m";
    private static final String RESET = "\u001B[0m";

    private static final int TRIALS = 5;

    private final Scanner scanner;

    public SortingComparisonMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public void display() {

        printHeader();

        System.out.println(CYAN + "\n          SORTING ALGORITHM COMPARISON" + RESET);

        System.out.println(WHITE + "\nThis program compares five sorting algorithms.");
        System.out.println("All algorithms will receive identical datasets.");
        System.out.println("Each algorithm will run " + TRIALS + " trials." + RESET);

        int size = readPositiveInt("\nEnter number of elements: ");

        int[] original = new int[size];

        System.out.println("\nEnter your dataset:");

        for (int i = 0; i < size; i++) {
            System.out.print(YELLOW + "Element [" + (i + 1) + "]: " + RESET);
            original[i] = readInt();
        }

        System.out.println(CYAN + "\nOriginal Dataset:" + RESET);
        System.out.println(Arrays.toString(original));

        System.out.println(CYAN + "\nStarting algorithm comparison..." + RESET);

        compare("Bubble Sort", original, BubbleSort::sort);
        compare("Selection Sort", original, SelectionSort::sort);
        compare("Insertion Sort", original, InsertionSort::sort);
        compare("Merge Sort", original, MergeSort::sort);
        compare("Quick Sort", original, QuickSort::sort);

        System.out.println(GREEN + "\n------------------------------------------------");
        System.out.println("             COMPARISON COMPLETED");
        System.out.println("------------------------------------------------" + RESET);

        pause();
    }

    private void compare(
            String name,
            int[] original,
            Sorter sorter) {

        long[] times = new long[TRIALS];

        int[] finalResult = null;

        // Warm-up run to reduce initial JVM overhead.
        int[] warmup = Arrays.copyOf(original, original.length);
        sorter.sort(warmup);

        for (int i = 0; i < TRIALS; i++) {

            // Give every trial an identical copy.
            int[] copy = Arrays.copyOf(original, original.length);

            long startTime = System.nanoTime();

            sorter.sort(copy);

            long endTime = System.nanoTime();

            times[i] = endTime - startTime;

            if (i == 0) {
                finalResult = Arrays.copyOf(copy, copy.length);
            }
        }

        Arrays.sort(times);

        long medianTime = times[TRIALS / 2];

        System.out.println(GREEN + "\n------------------------------------------------" + RESET);
        System.out.println(WHITE + "Algorithm: " + name + RESET);
        System.out.println("Sorted Output: " + Arrays.toString(finalResult));
        System.out.println("Median Execution Time: " + medianTime + " ns");
    }

    private void printHeader() {

        System.out.println(GREEN);
        System.out.println("------------------------------------------------");
        System.out.println("|             DISASTER EVACUATION SYSTEM       |");
        System.out.println("|              EVACUATION MANAGEMENT           |");
        System.out.println("------------------------------------------------");
        System.out.println(RESET);
    }

    private int readInt() {

        while (!scanner.hasNextInt()) {
            System.out.print(RED + "Invalid input. Enter an integer: " + RESET);
            scanner.next();
        }

        return scanner.nextInt();
    }

    private int readPositiveInt(String message) {

        int value;

        do {
            System.out.print(YELLOW + message + RESET);
            value = readInt();

            if (value <= 0) {
                System.out.println(RED + "Please enter a number greater than zero." + RESET);
            }

        } while (value <= 0);

        return value;
    }

    private void pause() {

        System.out.print(WHITE + "\nPress Enter to return to Main Menu..." + RESET);

        scanner.nextLine();
        scanner.nextLine();
    }

    @FunctionalInterface
    private interface Sorter {
        void sort(int[] array);
    }
}
