
package ui;

import algorithms.BubbleSort;
import algorithms.SelectionSort;
import algorithms.InsertionSort;
import algorithms.MergeSort;
import algorithms.QuickSort;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class SortingComparisonMenu {

    private static final String GREEN = "\u001B[32m";
    private static final String WHITE = "\u001B[37m";
    private static final String CYAN = "\u001B[36m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED = "\u001B[31m";
    private static final String RESET = "\u001B[0m";

    private static final int TRIALS = 5;
    private static final int WARMUP_RUNS = 1;

    private static final int[] DATASET_SIZES = {100, 500, 1000};

    private static final int MIN_VALUE = 1;
    private static final int MAX_VALUE = 10000;

    private final Scanner scanner;
    private final Random random = new Random();

    public SortingComparisonMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public void display() {

        printHeader();

        System.out.println(CYAN + "\n          SORTING ALGORITHM BENCHMARK" + RESET);

        System.out.println(WHITE);
        System.out.println("Algorithms: Bubble, Selection, Insertion, Merge, Quick");
        System.out.println("Dataset sizes: 100, 500, and 1,000 elements");
        System.out.println("Input condition: Randomly generated, unsorted integers");
        System.out.println("Value range: " + MIN_VALUE + " to " + MAX_VALUE);
        System.out.println("Warm-up runs: " + WARMUP_RUNS);
        System.out.println("Measured trials: " + TRIALS);
        System.out.println("Reported time: Median execution time");
        System.out.println(RESET);

        System.out.println(CYAN + "\nStarting benchmark..." + RESET);

        for (int size : DATASET_SIZES) {

            int[] original = generateDataset(size);

            System.out.println(GREEN + "\n================================================");
            System.out.println("             DATASET SIZE: " + size);
            System.out.println("================================================" + RESET);

            System.out.println(WHITE + "Input Conditions:");
            System.out.println("Number of elements: " + size);
            System.out.println("Value range: " + MIN_VALUE + " to " + MAX_VALUE);
            System.out.println("Input order: Random and unsorted" + RESET);

            compare("Bubble Sort", original, BubbleSort::sort);
            compare("Selection Sort", original, SelectionSort::sort);
            compare("Insertion Sort", original, InsertionSort::sort);
            compare("Merge Sort", original, MergeSort::sort);
            compare("Quick Sort", original, QuickSort::sort);
        }

        System.out.println(GREEN + "\n================================================");
        System.out.println("             BENCHMARK COMPLETED");
        System.out.println("================================================" + RESET);

        pause();
    }

    private int[] generateDataset(int size) {

        int[] dataset = new int[size];

        for (int i = 0; i < size; i++) {
            dataset[i] = random.nextInt(
                    MAX_VALUE - MIN_VALUE + 1) + MIN_VALUE;
        }

        return dataset;
    }

    private void compare(
            String name,
            int[] original,
            Sorter sorter) {

        long[] times = new long[TRIALS];

        int[] expected = Arrays.copyOf(original, original.length);
        Arrays.sort(expected);

        boolean correct = true;

        // Warm-up run.
        for (int i = 0; i < WARMUP_RUNS; i++) {

            int[] warmup = Arrays.copyOf(original, original.length);
            sorter.sort(warmup);
        }

        // Five measured trials.
        for (int i = 0; i < TRIALS; i++) {

            int[] copy = Arrays.copyOf(original, original.length);

            long startTime = System.nanoTime();

            sorter.sort(copy);

            long endTime = System.nanoTime();

            times[i] = endTime - startTime;

            // Verify the sorting result.
            if (!Arrays.equals(copy, expected)) {
                correct = false;
            }
        }

        Arrays.sort(times);

        long medianTime = times[TRIALS / 2];

        System.out.println(GREEN + "\n----------------------------------------------" + RESET);
        System.out.println(WHITE + "Algorithm: " + name + RESET);
        System.out.println("Median Execution Time: " + medianTime + " ns");
        System.out.println("Correctness: " +
                (correct
                        ? GREEN + "PASSED" + RESET
                        : RED + "FAILED" + RESET));
    }

    private void printHeader() {

        System.out.println(GREEN);
        System.out.println("------------------------------------------------");
        System.out.println("|             DISASTER EVACUATION SYSTEM       |");
        System.out.println("|              EVACUATION MANAGEMENT           |");
        System.out.println("------------------------------------------------");
        System.out.println(RESET);
    }

    private void pause() {

        System.out.print(WHITE + "\nPress Enter to return to Main Menu..." + RESET);

        scanner.nextLine();
    }

    @FunctionalInterface
    private interface Sorter {
        void sort(int[] array);
    }
}
