
package classes;

import enums.LocationType;

public class Location {

    // Location information
    private String locationId;
    private String locationName;
    private String barangay;
    private LocationType locationType;

    // Constructor
    public Location(String locationId,
                    String locationName,
                    String barangay,
                    LocationType locationType) {

        if (locationId == null || locationId.trim().isEmpty()) {
            throw new IllegalArgumentException("Location ID is required.");
        }

        if (locationName == null || locationName.trim().isEmpty()) {
            throw new IllegalArgumentException("Location name is required.");
        }

        if (locationType == null) {
            throw new IllegalArgumentException("Location type is required.");
        }

        this.locationId = locationId;
        this.locationName = locationName;
        this.barangay = barangay;
        this.locationType = locationType;
    }

    // Getters
    public String getLocationId() {
        return locationId;
    }

    public String getLocationName() {
        return locationName;
    }

    public String getBarangay() {
        return barangay;
    }

    public LocationType getLocationType() {
        return locationType;
    }

    // Display location information
    @Override
    public String toString() {
        return "Location ID: " + locationId +
               "\nLocation Name: " + locationName +
               "\nBarangay: " + barangay +
               "\nLocation Type: " + locationType;
    }
}
