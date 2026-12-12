
package classes;

import enums.LocationType;

public class Location {

    // Location information
    private String locationId;
    private String locationName;
    private String barangay;
    private LocationType locationType;

    // Constructor
    public Location(
            String locationId,
            String locationName,
            String barangay,
            LocationType locationType) {

        if (locationId == null || locationId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Location ID is required.");
        }

        if (locationName == null || locationName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Location name is required.");
        }

        if (barangay == null || barangay.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Barangay is required.");
        }

        if (locationType == null) {
            throw new IllegalArgumentException(
                    "Location type is required.");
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

    // Update location type
    public void setLocationType(LocationType locationType) {

        if (locationType == null) {
            throw new IllegalArgumentException(
                    "Location type cannot be null.");
        }

        this.locationType = locationType;
    }

    // Display location information
    @Override
    public String toString() {
        return "LOCATION INFORMATION\n" +
               "Location ID   : " + locationId + "\n" +
               "Location Name : " + locationName + "\n" +
               "Barangay      : " + barangay + "\n" +
               "Location Type : " + locationType;
    }
}
