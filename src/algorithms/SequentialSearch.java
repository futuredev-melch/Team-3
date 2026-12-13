
package algorithms;

import classes.EvacuationRequest;
import classes.Shelter;

public class SequentialSearch {

    // Search for an Evacuation Request using Request ID
    public static int searchRequest(
            EvacuationRequest[] requests,
            String requestId) {

        if (requests == null || requestId == null) {
            return -1;
        }

        for (int i = 0; i < requests.length; i++) {

            if (requests[i] != null &&
                    requests[i].getRequestId().equalsIgnoreCase(requestId.trim())) {
                return i;
            }
        }

        return -1;
    }

    // Search for a Shelter using Shelter ID
    public static int searchShelter(
            Shelter[] shelters,
            String shelterId) {

        if (shelters == null || shelterId == null) {
            return -1;
        }

        for (int i = 0; i < shelters.length; i++) {

            if (shelters[i] != null &&
                    shelters[i].getShelterId().equalsIgnoreCase(shelterId.trim())) {
                return i;
            }
        }

        return -1;
    }
}
