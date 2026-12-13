
package algorithms;

import classes.Shelter;

public class SelectionSort {

    public static void sort(int[] array) {

        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }

        int n = array.length;

        for (int i = 0; i < n - 1; i++) {

            int minimumIndex = i;

            for (int j = i + 1; j < n; j++) {

                if (array[j] < array[minimumIndex]) {
                    minimumIndex = j;
                }
            }

            int temp = array[i];
            array[i] = array[minimumIndex];
            array[minimumIndex] = temp;
        }
    }

    // Sort shelters by current occupancy, lowest to highest.
    // Unknown occupancy values are placed last.
    public static void sort(Shelter[] array) {

        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null.");
        }

        int n = array.length;

        for (int i = 0; i < n - 1; i++) {

            int minimumIndex = i;

            for (int j = i + 1; j < n; j++) {

                Integer current = array[j].getCurrentOccupancy();
                Integer minimum = array[minimumIndex].getCurrentOccupancy();

                if (current != null &&
                        (minimum == null || current < minimum)) {

                    minimumIndex = j;
                }
            }

            Shelter temp = array[i];
            array[i] = array[minimumIndex];
            array[minimumIndex] = temp;
        }
    }
}
