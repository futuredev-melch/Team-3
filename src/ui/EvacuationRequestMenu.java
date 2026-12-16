
package ui;

import java.util.Scanner;

import classes.EvacuationRequest;
import enums.DisasterType;
import enums.RequestStatus;
import enums.UrgencyLevel;
import services.EvacuationRequestService;
import services.HouseholdService;
import algorithms.InsertionSort;
import algorithms.QuickSort;
import java.util.Arrays;
import java.util.Comparator;

import algorithms.SequentialSearch;
import algorithms.BinarySearch;

import java.util.List;
import algorithms.BubbleSort;

public class EvacuationRequestMenu {

    private static final String GREEN = "\u001B[32m";
    private static final String WHITE = "\u001B[37m";
    private static final String CYAN = "\u001B[36m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED = "\u001B[31m";
    private static final String RESET = "\u001B[0m";

    private final Scanner scanner;
    private final EvacuationRequestService requestService;
    private final HouseholdService householdService;

    public EvacuationRequestMenu(
            Scanner scanner,
            EvacuationRequestService requestService,
            HouseholdService householdService) {

        this.scanner = scanner;
        this.requestService = requestService;
        this.householdService = householdService;
    }

    public void display() {

        int choice;

        do {
            System.out.println(GREEN);
            System.out.println("----------------------------------------");
            System.out.println("|    EVACUATION REQUEST MANAGEMENT     |");
            System.out.println("----------------------------------------");
            System.out.println(RESET);

            System.out.println(WHITE + "[01] Create Evacuation Request");
            System.out.println("[02] View Priority Queue");
            System.out.println("[03] Process Next Priority Request");
            System.out.println("[04] View Next Priority Request");
            System.out.println("[05] Sort All Requests by Request ID (Bubble Sort)");
            System.out.println("[06] Sort All Request1s by Urgency (Insertion Sort)");
            System.out.println("[07] Sort All Requests by Request ID Descending (Quick Sort)");
            System.out.println("[08] Search Request by ID (Sequential Search)");
            System.out.println("[09] Search Request by ID (Iterative Binary Search)");
            System.out.println("[10] Search Request by ID (Recursive Binary Search)");

            System.out.println(GREEN + "----------------------------------------");
            System.out.println(WHITE + "[00] Return to Main Menu");
            System.out.println(GREEN + "----------------------------------------" + RESET);

            System.out.print(YELLOW + "\nEnter your choice: " + RESET);

            choice = readInt();

            switch (choice) {

                case 1:
                    createRequest();
                    break;

                case 2:
                    System.out.println(CYAN + "\nPRIORITY QUEUE" + RESET);
                    requestService.displayPriorityQueue();
                    pause();
                    break;

                case 3:
                    processNextRequest();
                    break;

                case 4:
                    viewNextRequest();
                    break;
                case 5:
                    sortRequestsById();
                    break;
                case 6:
                    sortRequestsByUrgency();
                    break;

                case 7:
                    sortRequestsByIdDescending();
                    break;

                case 8:
                    searchRequestSequential();
                    break;

                case 9:
                    searchRequestBinaryIterative();
                    break;

                case 10:
                    searchRequestBinaryRecursive();
                    break;

                case 0:
                    System.out.println(GREEN
                            + "\nReturning to Main Menu..."
                            + RESET);
                    break;

                default:
                    System.out.println(RED + "\nInvalid choice." + RESET);
                    pause();
            }

        } while (choice != 0);
    }

    private void sortRequestsByIdDescending() {

        System.out.println(CYAN
                + "\nEVACUATION REQUESTS SORTED BY REQUEST ID"
                + RESET);

        System.out.println("Sorting Algorithm: Quick Sort");
        System.out.println("Order: Descending");

        List<EvacuationRequest> requests = requestService.getAllRequests();

        if (requests.isEmpty()) {

            System.out.println(RED
                    + "\nNo evacuation requests available."
                    + RESET);

            pause();
            return;
        }

        EvacuationRequest[] sortedRequests = requests.toArray(new EvacuationRequest[0]);

        QuickSort.sort(sortedRequests);

        for (EvacuationRequest request : sortedRequests) {

            if (request != null) {
                System.out.println();
                System.out.println(request);
                System.out.println("----------------------------------------");
            }
        }

        pause();
    }

    // Sequential Search for evacuation requests
    private void searchRequestSequential() {

        System.out.println(CYAN
                + "\nSEARCH REQUEST - SEQUENTIAL SEARCH"
                + RESET);

        System.out.print("Enter Request ID: ");
        String requestId = scanner.nextLine().trim();

        List<EvacuationRequest> requests =
                requestService.getAllRequests();

        EvacuationRequest[] requestArray =
                requests.toArray(new EvacuationRequest[0]);

        int index = SequentialSearch.searchRequest(
                requestArray, requestId);

        displaySearchResult(requestArray, index);
    }

    // Iterative Binary Search for evacuation requests
    private void searchRequestBinaryIterative() {

        System.out.println(CYAN
                + "\nSEARCH REQUEST - ITERATIVE BINARY SEARCH"
                + RESET);

        System.out.print("Enter Request ID: ");
        String requestId = scanner.nextLine().trim();

        List<EvacuationRequest> requests =
                requestService.getAllRequests();

        EvacuationRequest[] requestArray =
                requests.toArray(new EvacuationRequest[0]);

        // Binary Search requires ascending Request ID order.
        Arrays.sort(requestArray,
                Comparator.comparing(
                        EvacuationRequest::getRequestId,
                        String.CASE_INSENSITIVE_ORDER));

        int index = BinarySearch.searchRequest(
                requestArray, requestId);

        displaySearchResult(requestArray, index);
    }

    // Recursive Binary Search for evacuation requests
    private void searchRequestBinaryRecursive() {

        System.out.println(CYAN
                + "\nSEARCH REQUEST - RECURSIVE BINARY SEARCH"
                + RESET);

        System.out.print("Enter Request ID: ");
        String requestId = scanner.nextLine().trim();

        List<EvacuationRequest> requests =
                requestService.getAllRequests();

        EvacuationRequest[] requestArray =
                requests.toArray(new EvacuationRequest[0]);

        // Binary Search requires ascending Request ID order.
        Arrays.sort(requestArray,
                Comparator.comparing(
                        EvacuationRequest::getRequestId,
                        String.CASE_INSENSITIVE_ORDER));

        int index = BinarySearch.searchRequestRecursive(
                requestArray, requestId);

        displaySearchResult(requestArray, index);
    }

    // Display the search result
    private void displaySearchResult(
            EvacuationRequest[] requests,
            int index) {

        if (index >= 0) {

            System.out.println(GREEN
                    + "\nEvacuation request found!"
                    + RESET);

            System.out.println(requests[index]);

        } else {

            System.out.println(RED
                    + "\nEvacuation request not found."
                    + RESET);
        }

        pause();
    }

    
    private void sortRequestsByUrgency() {

        System.out.println(CYAN
                + "\nEVACUATION REQUESTS SORTED BY URGENCY"
                + RESET);

        System.out.println("Sorting Algorithm: Insertion Sort");
        System.out.println("Order: CRITICAL to LOW");

        List<EvacuationRequest> requests = requestService.getAllRequests();

        if (requests.isEmpty()) {

            System.out.println(RED
                    + "\nNo evacuation requests available."
                    + RESET);

            pause();
            return;
        }

        EvacuationRequest[] sortedRequests = requests.toArray(new EvacuationRequest[0]);

        InsertionSort.sort(sortedRequests);

        for (EvacuationRequest request : sortedRequests) {

            if (request != null) {
                System.out.println();
                System.out.println(request);
                System.out.println("----------------------------------------");
            }
        }

        pause();
    }

    private void sortRequestsById() {

        System.out.println(CYAN
                + "\nEVACUATION REQUESTS SORTED BY REQUEST ID"
                + RESET);

        System.out.println("Sorting Algorithm: Bubble Sort");
        System.out.println("Order: Ascending");

        List<EvacuationRequest> requests = requestService.getAllRequests();

        if (requests.isEmpty()) {

            System.out.println(RED
                    + "\nNo evacuation requests available."
                    + RESET);

            pause();
            return;
        }

        EvacuationRequest[] sortedRequests = requests.toArray(new EvacuationRequest[0]);

        BubbleSort.sort(sortedRequests);

        for (EvacuationRequest request : sortedRequests) {

            if (request != null) {
                System.out.println();
                System.out.println(request);
                System.out.println("----------------------------------------");
            }
        }

        pause();
    }

    private void createRequest() {

        System.out.println(CYAN + "\nCREATE EVACUATION REQUEST" + RESET);

        System.out.print("Request ID: ");
        String requestId = scanner.nextLine().trim();

        System.out.print("Household ID: ");
        String householdId = scanner.nextLine().trim();

        if (householdService.findById(householdId) == null) {
            System.out.println("\n[ERROR] Household ID does not exist.");
            pause();
            return;
        }

        System.out.print("Barangay: ");
        String barangay = scanner.nextLine().trim();

        DisasterType disasterType = selectDisasterType();

        if (disasterType == null) {
            pause();
            return;
        }

        UrgencyLevel urgency = selectUrgency();

        if (urgency == null) {
            pause();
            return;
        }

        System.out.print("Data Status: ");
        String dataStatus = scanner.nextLine().trim();

        try {

            EvacuationRequest request = new EvacuationRequest(
                    requestId,
                    householdId,
                    barangay,
                    disasterType,
                    urgency,
                    RequestStatus.PENDING,
                    dataStatus);

            if (requestService.addRequest(request)) {

                System.out.println(GREEN
                        + "\nEvacuation request added successfully."
                        + RESET);

                System.out.println(request);

            } else {

                System.out.println(RED
                        + "\nUnable to add request."
                        + "\nCheck the request status or duplicate Request ID."
                        + RESET);
            }

        } catch (IllegalArgumentException e) {

            System.out.println(RED
                    + "\nError: " + e.getMessage()
                    + RESET);
        }

        pause();
    }

    private DisasterType selectDisasterType() {

        DisasterType[] types = DisasterType.values();

        System.out.println("\nSELECT DISASTER TYPE");

        for (int i = 0; i < types.length; i++) {
            System.out.println("[" + (i + 1) + "] " + types[i]);
        }

        System.out.print("Choose disaster type: ");
        int choice = readInt();

        if (choice < 1 || choice > types.length) {
            System.out.println(RED + "Invalid disaster type." + RESET);
            return null;
        }

        return types[choice - 1];
    }

    private UrgencyLevel selectUrgency() {

        UrgencyLevel[] levels = UrgencyLevel.values();

        System.out.println("\nSELECT URGENCY LEVEL");

        for (int i = 0; i < levels.length; i++) {
            System.out.println("[" + (i + 1) + "] " + levels[i]);
        }

        System.out.print("Choose urgency level: ");
        int choice = readInt();

        if (choice < 1 || choice > levels.length) {
            System.out.println(RED + "Invalid urgency level." + RESET);
            return null;
        }

        return levels[choice - 1];
    }

    private void processNextRequest() {

        System.out.println(CYAN + "\nPROCESS NEXT PRIORITY REQUEST" + RESET);

        EvacuationRequest request = requestService.processNextRequest();

        if (request == null) {

            System.out.println(RED
                    + "\nNo pending requests available."
                    + RESET);

        } else {

            request.setRequestStatus(RequestStatus.APPROVED);

            System.out.println(GREEN
                    + "\nPriority request processed successfully."
                    + RESET);

            System.out.println(request);
            System.out.println("\nRemaining Requests: "
                    + requestService.getQueueSize());
        }

        pause();
    }

    private void viewNextRequest() {

        System.out.println(CYAN + "\nNEXT PRIORITY REQUEST" + RESET);

        EvacuationRequest request = requestService.viewNextRequest();

        if (request == null) {
            System.out.println(RED
                    + "\nNo pending requests available."
                    + RESET);
        } else {
            System.out.println(request);
        }

        pause();
    }

    private int readInt() {

        while (!scanner.hasNextInt()) {
            System.out.print(RED
                    + "Invalid input. Enter an integer: "
                    + RESET);
            scanner.next();
        }

        int value = scanner.nextInt();
        scanner.nextLine();

        return value;
    }

    private void pause() {

        System.out.print(WHITE
                + "\nPress Enter to continue..."
                + RESET);
        scanner.nextLine();
    }
}
