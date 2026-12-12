
package classes;

public class Household {

    // Household information
    private String householdId;
    private String barangay;
    private int familyMembers;
    private int vulnerableMembers;
    private String fictionalZoneCode;
    private String dataStatus;

    // Constructor
    public Household(
            String householdId,
            String barangay,
            int familyMembers,
            int vulnerableMembers,
            String fictionalZoneCode,
            String dataStatus) {

        if (householdId == null || householdId.trim().isEmpty()) {
            throw new IllegalArgumentException("Household ID is required.");
        }

        if (barangay == null || barangay.trim().isEmpty()) {
            throw new IllegalArgumentException("Barangay is required.");
        }

        if (familyMembers <= 0) {
            throw new IllegalArgumentException(
                    "Family members must be greater than zero.");
        }

        if (vulnerableMembers < 0 ||
                vulnerableMembers > familyMembers) {
            throw new IllegalArgumentException(
                    "Invalid number of vulnerable members.");
        }

        if (fictionalZoneCode == null ||
                fictionalZoneCode.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Fictional zone code is required.");
        }

        if (dataStatus == null || dataStatus.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Data status is required.");
        }

        this.householdId = householdId;
        this.barangay = barangay;
        this.familyMembers = familyMembers;
        this.vulnerableMembers = vulnerableMembers;
        this.fictionalZoneCode = fictionalZoneCode;
        this.dataStatus = dataStatus;
    }

    // Getters
    public String getHouseholdId() {
        return householdId;
    }

    public String getBarangay() {
        return barangay;
    }

    public int getFamilyMembers() {
        return familyMembers;
    }

    public int getVulnerableMembers() {
        return vulnerableMembers;
    }

    public String getFictionalZoneCode() {
        return fictionalZoneCode;
    }

    public String getDataStatus() {
        return dataStatus;
    }

    // Update vulnerable members
    public void setVulnerableMembers(int vulnerableMembers) {

        if (vulnerableMembers < 0 ||
                vulnerableMembers > familyMembers) {
            throw new IllegalArgumentException(
                    "Invalid number of vulnerable members.");
        }

        this.vulnerableMembers = vulnerableMembers;
    }

    // Display household information
    @Override
    public String toString() {
        return "HOUSEHOLD INFORMATION\n" +
                "Household ID       : " + householdId + "\n" +
                "Barangay           : " + barangay + "\n" +
                "Family Members     : " + familyMembers + "\n" +
                "Vulnerable Members : " + vulnerableMembers + "\n" +
                "Fictional Zone     : " + fictionalZoneCode + "\n" +
                "Data Status        : " + dataStatus;
    }
}
