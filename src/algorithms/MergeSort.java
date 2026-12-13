
package algorithms;

import classes.Shelter;

public class MergeSort {

    // Merge Sort for integer arrays (ascending order)
    public static void sort(int[] array) {

        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }

        if (array.length <= 1) {
            return;
        }

        mergeSort(array, 0, array.length - 1);
    }

    private static void mergeSort(int[] array, int left, int right) {

        if (left < right) {

            int middle = left + (right - left) / 2;

            mergeSort(array, left, middle);
            mergeSort(array, middle + 1, right);

            merge(array, left, middle, right);
        }
    }

    private static void merge(
            int[] array, int left, int middle, int right) {

        int leftSize = middle - left + 1;
        int rightSize = right - middle;

        int[] leftArray = new int[leftSize];
        int[] rightArray = new int[rightSize];

        for (int i = 0; i < leftSize; i++) {
            leftArray[i] = array[left + i];
        }

        for (int i = 0; i < rightSize; i++) {
            rightArray[i] = array[middle + 1 + i];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < leftSize && j < rightSize) {

            if (leftArray[i] <= rightArray[j]) {
                array[k++] = leftArray[i++];
            } else {
                array[k++] = rightArray[j++];
            }
        }

        while (i < leftSize) {
            array[k++] = leftArray[i++];
        }

        while (j < rightSize) {
            array[k++] = rightArray[j++];
        }
    }

    // Merge Sort for shelters (available capacity: highest to lowest)
    public static void sort(Shelter[] shelters) {

        if (shelters == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }

        if (shelters.length <= 1) {
            return;
        }

        mergeSortShelters(shelters, 0, shelters.length - 1);
    }

    private static void mergeSortShelters(
            Shelter[] shelters, int left, int right) {

        if (left < right) {

            int middle = left + (right - left) / 2;

            mergeSortShelters(shelters, left, middle);
            mergeSortShelters(shelters, middle + 1, right);

            mergeShelters(shelters, left, middle, right);
        }
    }

    private static void mergeShelters(
            Shelter[] shelters, int left, int middle, int right) {

        int leftSize = middle - left + 1;
        int rightSize = right - middle;

        Shelter[] leftArray = new Shelter[leftSize];
        Shelter[] rightArray = new Shelter[rightSize];

        for (int i = 0; i < leftSize; i++) {
            leftArray[i] = shelters[left + i];
        }

        for (int j = 0; j < rightSize; j++) {
            rightArray[j] = shelters[middle + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < leftSize && j < rightSize) {

            Integer leftSlots = leftArray[i].getAvailableSlots();
            Integer rightSlots = rightArray[j].getAvailableSlots();

            // Unknown capacity values are placed last.
            if (leftSlots == null) {
                shelters[k++] = rightArray[j++];
            } else if (rightSlots == null) {
                shelters[k++] = leftArray[i++];
            } else if (leftSlots >= rightSlots) {
                shelters[k++] = leftArray[i++];
            } else {
                shelters[k++] = rightArray[j++];
            }
        }

        while (i < leftSize) {
            shelters[k++] = leftArray[i++];
        }

        while (j < rightSize) {
            shelters[k++] = rightArray[j++];
        }
    }
}
