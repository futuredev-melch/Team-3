
package services;

import java.util.ArrayList;
import java.util.List;

import classes.Household;
import algorithms.BubbleSort;
import algorithms.QuickSort;

public class HouseholdService {

    private final List<Household> households;

    public HouseholdService() {
        households = new ArrayList<>();
    }

    // Add household
    public boolean addHousehold(Household household) {

        if (household == null ||
                findById(household.getHouseholdId()) != null) {
            return false;
        }

        households.add(household);
        return true;
    }

    // Get households sorted by family size using Bubble Sort
    public List<Household> getHouseholdsSortedByFamilySize() {

        Household[] sorted = households.toArray(new Household[0]);

        BubbleSort.sort(sorted);

        List<Household> result = new ArrayList<>();

        for (Household household : sorted) {
            result.add(household);
        }

        return result;
    }

    // Get households sorted by vulnerable members using Quick Sort
    public List<Household> getHouseholdsSortedByVulnerableMembers() {

        Household[] sorted = households.toArray(new Household[0]);

        QuickSort.sort(sorted);

        List<Household> result = new ArrayList<>();

        for (Household household : sorted) {
            result.add(household);
        }

        return result;
    }

    // Find household by ID
    public Household findById(String householdId) {

        for (Household household : households) {

            if (household.getHouseholdId().equalsIgnoreCase(householdId)) {
                return household;
            }
        }

        return null;
    }

    // Display all households
    public void displayAll() {

        if (households.isEmpty()) {
            System.out.println("No household records found.");
            return;
        }

        for (Household household : households) {
            System.out.println();
            System.out.println(household);
            System.out.println("------------------------------------------");
        }
    }

    // Remove household
    public boolean removeHousehold(String householdId) {

        Household household = findById(householdId);

        if (household == null) {
            return false;
        }

        households.remove(household);
        return true;
    }

    // Update vulnerable members
    public boolean updateVulnerableMembers(
            String householdId,
            int vulnerableMembers) {

        Household household = findById(householdId);

        if (household == null) {
            return false;
        }

        household.setVulnerableMembers(vulnerableMembers);
        return true;
    }

    // Get total households
    public int getTotalHouseholds() {
        return households.size();
    }
}
