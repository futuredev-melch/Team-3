
package algorithms;

import classes.EvacuationRequest;
import classes.Shelter;

public class BinarySearch {

    // Iterative Binary Search for Evacuation Requests
    public static int searchRequest(
            EvacuationRequest[] requests,
            String requestId) {

        if (requests == null || requestId == null) {
            return -1;
        }

        int left = 0;
        int right = requests.length - 1;

        while (left <= right) {

            int middle = left + (right - left) / 2;

            if (requests[middle] == null) {
                return -1;
            }

            int comparison = requests[middle].getRequestId()
                    .compareToIgnoreCase(requestId.trim());

            if (comparison == 0) {
                return middle;
            }

            if (comparison < 0) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        return -1;
    }

    // Iterative Binary Search for Shelters
    public static int searchShelter(
            Shelter[] shelters,
            String shelterId) {

        if (shelters == null || shelterId == null) {
            return -1;
        }

        int left = 0;
        int right = shelters.length - 1;

        while (left <= right) {

            int middle = left + (right - left) / 2;

            if (shelters[middle] == null) {
                return -1;
            }

            int comparison = shelters[middle].getShelterId()
                    .compareToIgnoreCase(shelterId.trim());

            if (comparison == 0) {
                return middle;
            }

            if (comparison < 0) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        return -1;
    }

    // Recursive Binary Search for Evacuation Requests
    public static int searchRequestRecursive(
            EvacuationRequest[] requests,
            String requestId) {

        if (requests == null || requestId == null) {
            return -1;
        }

        return requestRequestRecursive(
                requests, requestId.trim(), 0, requests.length - 1
        );
    }

    private static int requestRequestRecursive(
            EvacuationRequest[] requests,
            String requestId,
            int left,
            int right) {

        if (left > right) {
            return -1;
        }

        int middle = left + (right - left) / 2;

        if (requests[middle] == null) {
            return -1;
        }

        int comparison = requests[middle].getRequestId()
                .compareToIgnoreCase(requestId);

        if (comparison == 0) {
            return middle;
        }

        if (comparison < 0) {
            return requestRequestRecursive(
                    requests, requestId, middle + 1, right
            );
        }

        return requestRequestRecursive(
                requests, requestId, left, middle - 1
        );
    }

    // Recursive Binary Search for Shelters
    public static int searchShelterRecursive(
            Shelter[] shelters,
            String shelterId) {

        if (shelters == null || shelterId == null) {
            return -1;
        }

        return shelterRecursive(
                shelters, shelterId.trim(), 0, shelters.length - 1
        );
    }

    private static int shelterRecursive(
            Shelter[] shelters,
            String shelterId,
            int left,
            int right) {

        if (left > right) {
            return -1;
        }

        int middle = left + (right - left) / 2;

        if (shelters[middle] == null) {
            return -1;
        }

        int comparison = shelters[middle].getShelterId()
                .compareToIgnoreCase(shelterId);

        if (comparison == 0) {
            return middle;
        }

        if (comparison < 0) {
            return shelterRecursive(
                    shelters, shelterId, middle + 1, right
            );
        }

        return shelterRecursive(
                shelters, shelterId, left, middle - 1
        );
    }

}
