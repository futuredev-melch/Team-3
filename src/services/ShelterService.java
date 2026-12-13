
package services;

import java.util.ArrayList;
import java.util.List;

import classes.Shelter;
import algorithms.SelectionSort;
import algorithms.MergeSort;

public class ShelterService {

    private final List<Shelter> shelters;

    public ShelterService() {
        shelters = new ArrayList<>();
    }

    // Add a new shelter
    public boolean addShelter(Shelter shelter) {

        if (shelter == null || findShelter(shelter.getShelterId()) != null) {
            return false;
        }

        shelters.add(shelter);
        return true;
    }

    // Find shelter using its ID
    public Shelter findShelter(String shelterId) {

        if (shelterId == null || shelterId.trim().isEmpty()) {
            return null;
        }

        for (Shelter shelter : shelters) {

            if (shelter.getShelterId()
                    .equalsIgnoreCase(shelterId.trim())) {
                return shelter;
            }
        }

        return null;
    }

    // Get shelters sorted by current occupancy (lowest to highest)
    public List<Shelter> getSheltersSortedByOccupancy() {

        Shelter[] sorted = shelters.toArray(new Shelter[0]);

        SelectionSort.sort(sorted);

        List<Shelter> result = new ArrayList<>();

        for (Shelter shelter : sorted) {
            result.add(shelter);
        }

        return result;
    }

    // Get shelters sorted by available capacity (highest to lowest)
    public List<Shelter> getSheltersSortedByCapacity() {

        Shelter[] sorted = shelters.toArray(new Shelter[0]);

        MergeSort.sort(sorted);

        List<Shelter> result = new ArrayList<>();

        for (Shelter shelter : sorted) {
            result.add(shelter);
        }

        return result;
    }

    // Display all shelters
    public void displayAllShelters() {

        if (shelters.isEmpty()) {
            System.out.println("No shelter records found.");
            return;
        }

        for (Shelter shelter : shelters) {
            System.out.println();
            System.out.println(shelter);
            System.out.println("--------------------------------");
        }
    }

    // Update shelter availability
    public boolean updateAvailability(
            String shelterId,
            boolean available) {

        Shelter shelter = findShelter(shelterId);

        if (shelter == null) {
            return false;
        }

        shelter.setAvailable(available);
        return true;
    }

    // Remove a shelter
    public boolean removeShelter(String shelterId) {

        Shelter shelter = findShelter(shelterId);

        if (shelter == null) {
            return false;
        }

        shelters.remove(shelter);
        return true;
    }

    // Get all shelters
    public List<Shelter> getAllShelters() {
        return new ArrayList<>(shelters);
    }

    // Get total number of shelters
    public int getTotalShelters() {
        return shelters.size();
    }

    // Check if there are no shelter records
    public boolean isEmpty() {
        return shelters.isEmpty();
    }
}
