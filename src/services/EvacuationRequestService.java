
package services;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;

import classes.EvacuationRequest;
import enums.RequestStatus;
import enums.UrgencyLevel;

public class EvacuationRequestService {

    private final PriorityQueue<QueueEntry> requestQueue;
    private final List<EvacuationRequest> allRequests;
    private final Set<String> queuedRequestIds;
    private final Set<String> usedRequestIds;

    private long sequenceNumber;

    private static class QueueEntry {

        private final EvacuationRequest request;
        private final long sequence;

        public QueueEntry(EvacuationRequest request, long sequence) {
            this.request = request;
            this.sequence = sequence;
        }
    }

    public EvacuationRequestService() {

        Comparator<QueueEntry> comparator = Comparator
                .comparingInt((QueueEntry entry) ->
                        getUrgencyPriority(entry.request.getUrgency()))
                .thenComparingLong(entry -> entry.sequence);

        requestQueue = new PriorityQueue<>(comparator);
        allRequests = new ArrayList<>();
        queuedRequestIds = new HashSet<>();
        usedRequestIds = new HashSet<>();

        sequenceNumber = 0;
    }

    private int getUrgencyPriority(UrgencyLevel urgency) {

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
                return Integer.MAX_VALUE;
        }
    }

    public boolean addRequest(EvacuationRequest request) {

        if (request == null) {
            return false;
        }

        if (request.getRequestStatus() != RequestStatus.PENDING) {
            return false;
        }

        String requestId =
                request.getRequestId().trim().toLowerCase();

        if (usedRequestIds.contains(requestId)) {
            return false;
        }

        requestQueue.offer(
                new QueueEntry(request, sequenceNumber++));

        allRequests.add(request);

        queuedRequestIds.add(requestId);
        usedRequestIds.add(requestId);

        return true;
    }

    // Returns a separate collection of all registered requests.
    public List<EvacuationRequest> getAllRequests() {
        return new ArrayList<>(allRequests);
    }

    public EvacuationRequest processNextRequest() {

        QueueEntry entry = requestQueue.poll();

        if (entry == null) {
            return null;
        }

        queuedRequestIds.remove(
                entry.request.getRequestId().trim().toLowerCase());

        return entry.request;
    }

    public EvacuationRequest viewNextRequest() {

        QueueEntry entry = requestQueue.peek();

        return entry == null ? null : entry.request;
    }

    public void displayPriorityQueue() {

        if (requestQueue.isEmpty()) {
            System.out.println(
                    "No pending requests in the priority queue.");
            return;
        }

        PriorityQueue<QueueEntry> temporaryQueue =
                new PriorityQueue<>(requestQueue);

        System.out.println("\nEVACUATION REQUEST PRIORITY QUEUE");
        System.out.println("----------------------------------------");

        while (!temporaryQueue.isEmpty()) {

            QueueEntry entry = temporaryQueue.poll();

            System.out.println(entry.request);
            System.out.println("----------------------------------------");
        }
    }

    public int getQueueSize() {
        return requestQueue.size();
    }

    public int getTotalRequests() {
        return allRequests.size();
    }

    public boolean isEmpty() {
        return requestQueue.isEmpty();
    }

    public boolean containsRequest(String requestId) {

        if (requestId == null) {
            return false;
        }

        return queuedRequestIds.contains(
                requestId.trim().toLowerCase());
    }

    public void clearQueue() {
        requestQueue.clear();
        queuedRequestIds.clear();
    }
}
