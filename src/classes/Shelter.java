
package classes;

public class Shelter {

    // Shelter information
    private String shelterId;
    private String name;
    private String barangay;
    private Integer capacity;
    private Integer currentOccupancy;
    private String dataStatus;
    private String dataNote;
    private boolean available;

    // Constructor
    public Shelter(
            String shelterId,
            String name,
            String barangay,
            Integer capacity,
            Integer currentOccupancy,
            String dataStatus,
            String dataNote) {

        if (shelterId == null || shelterId.trim().isEmpty()) {
            throw new IllegalArgumentException("Shelter ID is required.");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Shelter name is required.");
        }

        if (barangay == null || barangay.trim().isEmpty()) {
            throw new IllegalArgumentException("Barangay is required.");
        }

        if (capacity != null && capacity < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative.");
        }

        if (currentOccupancy != null && currentOccupancy < 0) {
            throw new IllegalArgumentException("Occupancy cannot be negative.");
        }

        if (capacity != null && currentOccupancy != null
                && currentOccupancy > capacity) {
            throw new IllegalArgumentException(
                    "Occupancy cannot exceed capacity.");
        }

        if (dataStatus == null || dataStatus.trim().isEmpty()) {
            throw new IllegalArgumentException("Data status is required.");
        }

        this.shelterId = shelterId;
        this.name = name;
        this.barangay = barangay;
        this.capacity = capacity;
        this.currentOccupancy = currentOccupancy;
        this.dataStatus = dataStatus;
        this.dataNote = dataNote;

        this.available = true;
    }

    // Getters
    public String getShelterId() {
        return shelterId;
    }

    public String getName() {
        return name;
    }

    public String getBarangay() {
        return barangay;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public Integer getCurrentOccupancy() {
        return currentOccupancy;
    }

    public String getDataStatus() {
        return dataStatus;
    }

    public String getDataNote() {
        return dataNote;
    }

    public Integer getAvailableSlots() {
        if (capacity == null || currentOccupancy == null) {
            return null;
        }

        return capacity - currentOccupancy;
    }

    public boolean isAvailable() {
        Integer availableSlots = getAvailableSlots();

        return available && availableSlots != null && availableSlots > 0;
    }

    // Add occupants
    public boolean addOccupants(int members) {

        Integer availableSlots = getAvailableSlots();

        if (members <= 0 || availableSlots == null
                || members > availableSlots || !available) {
            return false;
        }

        currentOccupancy += members;
        return true;
    }

    // Remove occupants
    public boolean removeOccupants(int members) {

        if (members <= 0 || currentOccupancy == null
                || members > currentOccupancy) {
            return false;
        }

        currentOccupancy -= members;
        return true;
    }

    // Update availability
    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "SHELTER INFORMATION\n" +
               "Shelter ID        : " + shelterId + "\n" +
               "Name              : " + name + "\n" +
               "Barangay          : " + barangay + "\n" +
               "Capacity          : " +
                    (capacity == null ? "Unknown" : capacity) + "\n" +
               "Current Occupancy : " +
                    (currentOccupancy == null ? "Unknown" : currentOccupancy) + "\n" +
               "Available Slots   : " +
                    (getAvailableSlots() == null ? "Unknown" : getAvailableSlots()) + "\n" +
               "Data Status       : " + dataStatus + "\n" +
               "Data Note         : " +
                    (dataNote == null || dataNote.trim().isEmpty()
                        ? "None" : dataNote) + "\n" +
               "Available         : " + isAvailable();
    }
}
