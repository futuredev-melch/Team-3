package algorithms;

import classes.Location;
import classes.Road;
import enums.LocationType;
import java.util.ArrayList;

public class EvacuationGraph {

    private ArrayList<Location> locations = new ArrayList<>();
    // roads.get(i) holds the roads connected to locations.get(i)
    private ArrayList<ArrayList<Road>> roads = new ArrayList<>();

    public void addLocation(Location location) {
        if (findIndex(location.getLocationId()) != -1) {
            throw new IllegalArgumentException("Duplicate location.");
        }
        locations.add(location);
        roads.add(new ArrayList<>());
    }

    // Roads are two-way, so the same road is listed at both ends
    public void addRoad(Road road) {
        int start = findIndex(road.getStartLocationId());
        int end = findIndex(road.getEndLocationId());
        if (start == -1 || end == -1) {
            throw new IllegalArgumentException("Location not found.");
        }
        roads.get(start).add(road);
        roads.get(end).add(road);
    }

    // Returns -1 if the location is not in the graph
    private int findIndex(String locationId) {
        for (int i = 0; i < locations.size(); i++) {
            if (locations.get(i).getLocationId().equals(locationId)) {
                return i;
            }
        }
        return -1;
    }

    // Temporary test
    public static void main(String[] args) {
        EvacuationGraph graph = new EvacuationGraph();
        graph.addLocation(new Location("Umapad", "Umapad Elementary School",
                "Umapad", LocationType.SHELTER));
        graph.addLocation(new Location("Tipolo", "Tipolo",
                "Tipolo", LocationType.BARANGAY));
        graph.addRoad(new Road("E001", "Umapad", "Tipolo", 2.4, 25, true));
        System.out.println("Graph works!");
    }
}