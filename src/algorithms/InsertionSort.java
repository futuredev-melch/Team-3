
package algorithms;

import classes.EvacuationRequest;
import enums.UrgencyLevel;

public class InsertionSort {

    // Insertion Sort for integer arrays (ascending order)
    public static void sort(int[] array) {

        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }

        for (int i = 1; i < array.length; i++) {

            int key = array[i];
            int j = i - 1;

            while (j >= 0 && array[j] > key) {

                array[j + 1] = array[j];
                j--;
            }

            array[j + 1] = key;
        }
    }

    // Insertion Sort for evacuation requests (highest urgency first)
    public static void sort(EvacuationRequest[] requests) {

        if (requests == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }

        for (int i = 1; i < requests.length; i++) {

            EvacuationRequest key = requests[i];
            int j = i - 1;

            while (j >= 0 && requests[j] != null && key != null
                    && getUrgencyRank(requests[j].getUrgency())
                    > getUrgencyRank(key.getUrgency())) {

                requests[j + 1] = requests[j];
                j--;
            }

            requests[j + 1] = key;
        }
    }

    // Assign priority ranks to urgency levels
    private static int getUrgencyRank(UrgencyLevel urgency) {

        if (urgency == null) {
            return 5;
        }

        switch (urgency) {
            case CRITICAL:
                return 1;
            case HIGH:
                return 2;
            case MEDIUM:
                return 3;
            case LOW:
                return 4;
            default:
                return 5;
        }
    }
}
