
package algorithms;

import classes.MovementRecord;

public class InsertionSort {

    // Existing integer Insertion Sort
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

    // Sort movement records by date and time, oldest to newest
    public static void sort(MovementRecord[] array) {

        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }

        for (int i = 1; i < array.length; i++) {

            MovementRecord key = array[i];
            int j = i - 1;

            while (j >= 0 &&
                    array[j].getMovementTime()
                            .isAfter(key.getMovementTime())) {

                array[j + 1] = array[j];
                j--;
            }

            array[j + 1] = key;
        }
    }
}
