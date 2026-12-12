//testing java files in this temporary main

import java.util.ArrayList;

import classes.Household;
import classes.EvacuationRequest;
import classes.Shelter;
import classes.Location;
import classes.Road;

import enums.DisasterType;
import enums.UrgencyLevel;
import enums.LocationType;
import enums.RequestStatus;

public class Main {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println(" DISASTER EVACUATION SYSTEM");
        System.out.println("==================================");

        // Create households
        ArrayList<Household> households = new ArrayList<>();

        households.add(new Household(
                "HH001",
                "Umapad",
                4,
                0,
                "SIM-UMAPAD-01",
                "SIMULATED"));

        households.add(new Household(
                "HH002",
                "Paknaan",
                5,
                1,
                "SIM-PAKNAAN-01",
                "SIMULATED"));

        // Create evacuation requests
        ArrayList<EvacuationRequest> requests = new ArrayList<>();

        requests.add(new EvacuationRequest(
                "REQ001",
                "HH001",
                "Umapad",
                DisasterType.FLOOD,
                UrgencyLevel.HIGH,
                RequestStatus.PENDING,
                "SIMULATED"));

        // Create shelters
        ArrayList<Shelter> shelters = new ArrayList<>();

shelters.add(new Shelter(
        "SH001",
        "Community Shelter A",
        "Subangdaku",
        100,
        0,
        "SIMULATED",
        "Temporary test record. Capacity and occupancy are not verified."
));

        // Create locations
        ArrayList<Location> locations = new ArrayList<>();

        locations.add(new Location(
                "LOC001", "Subangdaku Area",
                "Subangdaku", LocationType.BARANGAY));

        locations.add(new Location(
                "LOC004", "Community Shelter A",
                "Subangdaku", LocationType.SHELTER));

        // Create roads
        ArrayList<Road> roads = new ArrayList<>();

roads.add(new Road(
        "E001",
        "Umapad",
        "Tipolo",
        2.4,
        "LOW",
        true,
        "SIMULATED"));

        // Display households
        System.out.println("\n--- HOUSEHOLDS ---");

        for (Household h : households) {
            System.out.println(h);
            System.out.println();
        }

        // Display requests
        System.out.println("--- EVACUATION REQUESTS ---");

        for (EvacuationRequest r : requests) {
            System.out.println(r);
            System.out.println();
        }
        System.out.println("--- REQUEST VALIDATION TEST ---");

for (EvacuationRequest request : requests) {

    boolean householdExists = false;

    for (Household household : households) {
        if (household.getHouseholdId()
                .equals(request.getHouseholdId())) {
            householdExists = true;
            break;
        }
    }

    System.out.println(
            request.getRequestId()
            + " household exists: "
            + householdExists
    );
}
        // Display shelters
        System.out.println("--- SHELTERS ---");

        for (Shelter s : shelters) {
            System.out.println(s);
            System.out.println();
        }

        // Display locations
        System.out.println("--- LOCATIONS ---");

        for (Location l : locations) {
            System.out.println(l);
            System.out.println();
        }

        // Display roads
        System.out.println("--- ROADS ---");

        for (Road r : roads) {
            System.out.println(r);
            System.out.println();
        }

        // Test shelter capacity
        System.out.println("--- SHELTER CAPACITY TEST ---");

        Shelter shelter = shelters.get(0);

        boolean assigned = shelter.addOccupants(5);

        System.out.println("Assignment successful: " + assigned);
System.out.println("Occupied slots: "
        + shelter.getCurrentOccupancy());
        System.out.println("Available slots: "
                + shelter.getAvailableSlots());

        System.out.println("\nSYSTEM FOUNDATION TEST COMPLETE!");
    }
}
