
package algorithms;

import classes.EvacuationRequest;

public class QuickSort {

    // Quick Sort for integer arrays (ascending order)
    public static void sort(int[] array) {

        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }

        if (array.length <= 1) {
            return;
        }

        quickSort(array, 0, array.length - 1);
    }

    // Quick Sort for evacuation requests (Request ID descending)
    public static void sort(EvacuationRequest[] requests) {

        if (requests == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }

        if (requests.length <= 1) {
            return;
        }

        quickSort(requests, 0, requests.length - 1);
    }

    private static void quickSort(
            EvacuationRequest[] requests, int low, int high) {

        if (low < high) {

            int pivotIndex = partition(requests, low, high);

            quickSort(requests, low, pivotIndex - 1);
            quickSort(requests, pivotIndex + 1, high);
        }
    }

    private static int partition(
            EvacuationRequest[] requests, int low, int high) {

        String pivot = requests[high].getRequestId();

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (requests[j].getRequestId()
                    .compareToIgnoreCase(pivot) >= 0) {

                i++;

                EvacuationRequest temp = requests[i];
                requests[i] = requests[j];
                requests[j] = temp;
            }
        }

        EvacuationRequest temp = requests[i + 1];
        requests[i + 1] = requests[high];
        requests[high] = temp;

        return i + 1;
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
}
