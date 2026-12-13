
package services;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

import classes.Household;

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

    // Find household by ID
    public Household findById(String householdId) {

        for (Household household : households) {

            if (household.getHouseholdId().equalsIgnoreCase(householdId)) {
                return household;
            }
        }

        return null;
    }

    // Get all households
public List<Household> getAllHouseholds() {
    return new ArrayList<>(households);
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
