
package algorithms;

import classes.EvacuationRequest;

public class BubbleSort {

    // Bubble Sort for integer arrays (ascending order)
    public static void sort(int[] array) {

        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }

        int n = array.length;

        for (int i = 0; i < n - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {

                if (array[j] > array[j + 1]) {

                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;

                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

    // Bubble Sort for evacuation requests (Request ID ascending)
    public static void sort(EvacuationRequest[] requests) {

        if (requests == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }

        for (int i = 0; i < requests.length - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < requests.length - i - 1; j++) {

                if (requests[j] == null || requests[j + 1] == null) {
                    continue;
                }

                String firstId = requests[j].getRequestId();
                String secondId = requests[j + 1].getRequestId();

                if (firstId.compareToIgnoreCase(secondId) > 0) {

                    EvacuationRequest temp = requests[j];
                    requests[j] = requests[j + 1];
                    requests[j + 1] = temp;

                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }
}
