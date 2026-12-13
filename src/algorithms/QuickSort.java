
package algorithms;

import classes.Household;

public class QuickSort {

    // Existing integer Quick Sort
    public static void sort(int[] array) {

        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }

        if (array.length <= 1) {
            return;
        }

        quickSort(array, 0, array.length - 1);
    }

    private static void quickSort(int[] array, int low, int high) {

        if (low < high) {

            int pivotIndex = partition(array, low, high);

            quickSort(array, low, pivotIndex - 1);
            quickSort(array, pivotIndex + 1, high);
        }
    }

    private static int partition(int[] array, int low, int high) {

        int pivot = array[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (array[j] <= pivot) {

                i++;

                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;

        return i + 1;
    }

    // Sort households by vulnerable members, highest to lowest
    public static void sort(Household[] array) {

        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }

        if (array.length <= 1) {
            return;
        }

        quickSortHouseholds(array, 0, array.length - 1);
    }

    private static void quickSortHouseholds(
            Household[] array, int low, int high) {

        if (low < high) {

            int pivotIndex = partitionHouseholds(array, low, high);

            quickSortHouseholds(array, low, pivotIndex - 1);
            quickSortHouseholds(array, pivotIndex + 1, high);
        }
    }

    private static int partitionHouseholds(
            Household[] array, int low, int high) {

        int pivot = array[high].getVulnerableMembers();
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (array[j].getVulnerableMembers() >= pivot) {

                i++;

                Household temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        Household temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;

        return i + 1;
    }
}
