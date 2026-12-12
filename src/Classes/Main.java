package evacuation;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Disaster Evacuation & Shelter Coordination System ===\n");

        // ---------------------------------------------------------------------
        // 1. ArrayList: Dynamic collections for system records
        // ---------------------------------------------------------------------
        List<Models.Household> households = new ArrayList<>();
        List<Models.EvacuationRequest> requests = new ArrayList<>();
        List<Models.Shelter> shelters = new ArrayList<>();
        List<Models.LocationRecord> locations = new ArrayList<>();
        List<Models.RoadRecord> roads = new ArrayList<>();

        Models.Household hh1 = new Models.Household(104, "Santos Family", 5, 1, "Zone A - Riverside");
        Models.Household hh2 = new Models.Household(101, "Reyes Family", 3, 2, "Zone B - Hilltop");
        Models.Household hh3 = new Models.Household(109, "Lim Family", 4, 1, "Zone A - Riverside");
        Models.Household hh4 = new Models.Household(102, "Diaz Family", 2, 4, "Zone C - Market");
        Models.Household hh5 = new Models.Household(107, "Gomez Family", 6, 3, "Zone B - Hilltop");

        households.add(hh1);
        households.add(hh2);
        households.add(hh3);
        households.add(hh4);
        households.add(hh5);

        requests.add(new Models.EvacuationRequest("REQ-1", hh1, 95, 1001L));
        requests.add(new Models.EvacuationRequest("REQ-2", hh2, 80, 1002L));
        requests.add(new Models.EvacuationRequest("REQ-3", hh3, 95, 1003L));
        requests.add(new Models.EvacuationRequest("REQ-4", hh4, 45, 1004L));
        requests.add(new Models.EvacuationRequest("REQ-5", hh5, 70, 1005L));

        Models.Shelter sh1 = new Models.Shelter("SH-01", "Barangay Hall", 10);
        Models.Shelter sh2 = new Models.Shelter("SH-02", "Central High School Gym", 25);
        shelters.add(sh1);
        shelters.add(sh2);

        locations.add(new Models.LocationRecord("LOC-A", "Zone A - Riverside", 8.8));
        locations.add(new Models.LocationRecord("LOC-B", "Zone B - Hilltop", 2.5));
        locations.add(new Models.LocationRecord("LOC-C", "Zone C - Market", 5.2));

        roads.add(new Models.RoadRecord("RD-1", "LOC-A", "LOC-B", 2.4, true));
        roads.add(new Models.RoadRecord("RD-2", "LOC-C", "LOC-B", 3.1, true));

        System.out.println("[ArrayList] Loaded " + households.size() + " households, "
                + shelters.size() + " shelters, " + locations.size() + " locations, "
                + roads.size() + " roads.");

        Models.Household removedTempHh = new Models.Household(999, "Temp Household", 1, 5, "Zone C - Market");
        households.add(removedTempHh);
        System.out.println("[ArrayList] Retrieved at index 1: " + households.get(1));
        boolean removed = households.remove(removedTempHh);
        System.out.println("[ArrayList] Removed temporary household? " + removed + " (count now: " + households.size() + ")\n");

        // ---------------------------------------------------------------------
        // 2. Arrays: Fixed-size collection & temporary copies
        // ---------------------------------------------------------------------
        String[] fixedZones = {"Zone A - Riverside", "Zone B - Hilltop", "Zone C - Market"};
        int[] benchmarkSizes = {10, 50, 100};
        Models.EvacuationRequest[] requestsArray = requests.toArray(new Models.EvacuationRequest[0]);
        Models.EvacuationRequest[] tempCopyForComparison = new Models.EvacuationRequest[requestsArray.length];
        System.arraycopy(requestsArray, 0, tempCopyForComparison, 0, requestsArray.length);

        System.out.println("[Arrays] Fixed zones count: " + fixedZones.length
                + ", benchmark sizes: [" + benchmarkSizes[0] + ", " + benchmarkSizes[1] + ", " + benchmarkSizes[2] + "]"
                + ", copied records: " + tempCopyForComparison.length + "\n");

        // ---------------------------------------------------------------------
        // 3. Custom Linked List: Household Movement History
        // ---------------------------------------------------------------------
        CustomStructures.MovementHistoryList hh1History = new CustomStructures.MovementHistoryList();
        hh1History.prependMovement("Registered at Zone A - Riverside");
        hh1History.addMovement("Moved to Checkpoint Alpha");
        hh1History.addMovement("Arrived at Barangay Hall");

        System.out.println("[Custom Linked List] Size: " + hh1History.size()
                + ", Contains 'Moved to Checkpoint Alpha'? " + hh1History.contains("Moved to Checkpoint Alpha")
                + ", Item at index 1: " + hh1History.getAt(1));
        System.out.println("[Custom Linked List] History: " + hh1History.toList());
        System.out.println("[Custom Linked List] Removed latest movement: " + hh1History.removeLatestMovement());
        System.out.println("[Custom Linked List] After removal: " + hh1History.toList() + "\n");

        // ---------------------------------------------------------------------
        // 4. Custom Stack: Reversing the Latest Shelter Assignment
        // ---------------------------------------------------------------------
        CustomStructures.AssignmentStack<Models.AssignmentRecord> assignmentStack = new CustomStructures.AssignmentStack<>();
        Models.AssignmentRecord a1 = new Models.AssignmentRecord(hh1.getId(), sh1.getCode(), hh1.getMembers());
        sh1.admit(hh1.getMembers());
        hh1.setAssignedShelter(sh1.getCode());
        assignmentStack.push(a1);

        Models.AssignmentRecord a2 = new Models.AssignmentRecord(hh2.getId(), sh1.getCode(), hh2.getMembers());
        sh1.admit(hh2.getMembers());
        hh2.setAssignedShelter(sh1.getCode());
        assignmentStack.push(a2);

        System.out.println("[Custom Stack] Top assignment (peek): " + assignmentStack.peek());
        Models.AssignmentRecord undone = assignmentStack.pop();
        sh1.release(undone.getPartySize());
        hh2.setAssignedShelter("Unassigned");
        System.out.println("[Custom Stack] Reversed latest assignment: " + undone
                + " | Stack size now: " + assignmentStack.size()
                + " | Is empty? " + assignmentStack.isEmpty() + "\n");

        // ---------------------------------------------------------------------
        // 5. Custom Queue: Shelter Intake Processing (FIFO)
        // ---------------------------------------------------------------------
        CustomStructures.ShelterIntakeQueue<Models.Household> intakeQueue = new CustomStructures.ShelterIntakeQueue<>();
        intakeQueue.enqueue(hh1);
        intakeQueue.enqueue(hh3);
        System.out.println("[Custom Queue] Next in line (peek): " + intakeQueue.peek().getHeadName());
        System.out.println("[Custom Queue] Processing intake (dequeue): " + intakeQueue.dequeue().getHeadName());
        System.out.println("[Custom Queue] Remaining in queue: " + intakeQueue.size()
                + ", Is empty? " + intakeQueue.isEmpty() + "\n");

        // ---------------------------------------------------------------------
        // 6. Custom Heap: Priority-Based Processing
        // ---------------------------------------------------------------------
        CustomStructures.PriorityRequestMaxHeap customHeap = new CustomStructures.PriorityRequestMaxHeap(4);
        for (Models.EvacuationRequest r : requests) {
            customHeap.insert(r);
        }
        System.out.println("[Custom Heap] Highest priority request (peekMax): " + customHeap.peekMax());
        System.out.println("[Custom Heap] Extracting top two priority requests:");
        System.out.println("  -> " + customHeap.extractMax());
        System.out.println("  -> " + customHeap.extractMax());
        System.out.println("[Custom Heap] Remaining size: " + customHeap.size() + "\n");

        // ---------------------------------------------------------------------
        // 7. Binary Search Tree (BST): Household ID Indexing
        // ---------------------------------------------------------------------
        CustomStructures.HouseholdBST householdBST = new CustomStructures.HouseholdBST();
        for (Models.Household h : households) {
            householdBST.insert(h);
        }
        System.out.println("[BST] In-order (sorted by ID): " + householdBST.inOrderTraversal());
        System.out.println("[BST] Search ID 109: " + householdBST.search(109));
        System.out.println("[BST] Search ID 999 (missing): " + householdBST.search(999));
        System.out.println("[BST] Delete ID 104: " + householdBST.delete(104));
        System.out.println("[BST] In-order after deleting 104 (size=" + householdBST.size() + "): "
                + householdBST.inOrderTraversal() + "\n");

        // ---------------------------------------------------------------------
        // 8. Java PriorityQueue with a Comparator: Urgent Evacuation Requests
        // ---------------------------------------------------------------------
        Comparator<Models.EvacuationRequest> urgentRequestComparator = Comparator
                .comparingInt((Models.EvacuationRequest r) -> r.getHousehold().getUrgencyLevel())
                .thenComparing(Comparator.comparingInt(Models.EvacuationRequest::getPriorityScore).reversed())
                .thenComparingLong(Models.EvacuationRequest::getTimestamp);

        PriorityQueue<Models.EvacuationRequest> urgentQueue = new PriorityQueue<>(urgentRequestComparator);
        urgentQueue.addAll(requests);

        System.out.println("[Java PriorityQueue] Most urgent request (peek): " + urgentQueue.peek());
        System.out.println("[Java PriorityQueue] Polling all requests in urgency order:");
        while (!urgentQueue.isEmpty()) {
            System.out.println("  -> " + urgentQueue.poll());
        }
        System.out.println();

        // ---------------------------------------------------------------------
        // 9. Input Validation & Boundary / Empty-Structure Handling
        // ---------------------------------------------------------------------
        System.out.println("[Validation & Edge Cases]");
        try {
            householdBST.insert(hh2);
        } catch (IllegalArgumentException e) {
            System.out.println("  Caught duplicate BST ID: " + e.getMessage());
        }

        try {
            hh1History.getAt(50);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("  Caught invalid linked list index: " + e.getMessage());
        }

        CustomStructures.AssignmentStack<Models.AssignmentRecord> emptyStack = new CustomStructures.AssignmentStack<>();
        try {
            emptyStack.pop();
        } catch (NoSuchElementException e) {
            System.out.println("  Caught empty stack pop: " + e.getMessage());
        }

        CustomStructures.ShelterIntakeQueue<Models.Household> emptyQueue = new CustomStructures.ShelterIntakeQueue<>();
        try {
            emptyQueue.dequeue();
        } catch (NoSuchElementException e) {
            System.out.println("  Caught empty queue dequeue: " + e.getMessage());
        }

        CustomStructures.PriorityRequestMaxHeap emptyHeap = new CustomStructures.PriorityRequestMaxHeap(2);
        try {
            emptyHeap.extractMax();
        } catch (NoSuchElementException e) {
            System.out.println("  Caught empty heap extractMax: " + e.getMessage());
        }

        try {
            new Models.Household(-5, "", 0, 9, "");
        } catch (IllegalArgumentException e) {
            System.out.println("  Caught invalid Household input: " + e.getMessage());
        }

        System.out.println("\n=== Done ===");
    }
}
