
package classes;

public class Household {

    // Household information
    private String householdId;
    private String headOfFamily;
    private String barangay;
    private String currentLocationId;
    private int numberOfMembers;
    private String contactNumber;

    // Constructor
    public Household(String householdId,
                     String headOfFamily,
                     String barangay,
                     String currentLocationId,
                     int numberOfMembers,
                     String contactNumber) {

        if (householdId == null || householdId.trim().isEmpty()) {
            throw new IllegalArgumentException("Household ID is required.");
        }

        if (headOfFamily == null || headOfFamily.trim().isEmpty()) {
            throw new IllegalArgumentException("Head of family is required.");
        }

        if (numberOfMembers <= 0) {
            throw new IllegalArgumentException("Number of members must be greater than zero.");
        }

        this.householdId = householdId;
        this.headOfFamily = headOfFamily;
        this.barangay = barangay;
        this.currentLocationId = currentLocationId;
        this.numberOfMembers = numberOfMembers;
        this.contactNumber = contactNumber;
    }

    // Getters
    public String getHouseholdId() {
        return householdId;
    }

    public String getHeadOfFamily() {
        return headOfFamily;
    }

    public String getBarangay() {
        return barangay;
    }

    public String getCurrentLocationId() {
        return currentLocationId;
    }

    public int getNumberOfMembers() {
        return numberOfMembers;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    // Setters
    public void setCurrentLocationId(String currentLocationId) {
        if (currentLocationId == null || currentLocationId.trim().isEmpty()) {
            throw new IllegalArgumentException("Location ID is required.");
        }

        this.currentLocationId = currentLocationId;
    }

    public void setNumberOfMembers(int numberOfMembers) {
        if (numberOfMembers <= 0) {
            throw new IllegalArgumentException("Number of members must be greater than zero.");
        }

        this.numberOfMembers = numberOfMembers;
    }

    // Display household information
    @Override
    public String toString() {
        return "Household ID: " + householdId +
               "\nHead of Family: " + headOfFamily +
               "\nBarangay: " + barangay +
               "\nMembers: " + numberOfMembers +
               "\nContact: " + contactNumber;
    }
}
