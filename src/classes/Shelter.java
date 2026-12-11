
package classes;

public class Shelter {

    // Shelter information
    private String shelterId;
    private String shelterName;
    private String locationId;
    private int capacity;
    private int occupiedSlots;
    private boolean available;

    // Constructor
    public Shelter(String shelterId,
                   String shelterName,
                   String locationId,
                   int capacity) {

        if (shelterId == null || shelterId.trim().isEmpty()) {
            throw new IllegalArgumentException("Shelter ID is required.");
        }

        if (shelterName == null || shelterName.trim().isEmpty()) {
            throw new IllegalArgumentException("Shelter name is required.");
        }

        if (locationId == null || locationId.trim().isEmpty()) {
            throw new IllegalArgumentException("Location ID is required.");
        }

        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero.");
        }

        this.shelterId = shelterId;
        this.shelterName = shelterName;
        this.locationId = locationId;
        this.capacity = capacity;
        this.occupiedSlots = 0;
        this.available = true;
    }

    // Getters
    public String getShelterId() {
        return shelterId;
    }

    public String getShelterName() {
        return shelterName;
    }

    public String getLocationId() {
        return locationId;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getOccupiedSlots() {
        return occupiedSlots;
    }

    public int getAvailableSlots() {
        return capacity - occupiedSlots;
    }

    public boolean isAvailable() {
        return available && getAvailableSlots() > 0;
    }

    // Add occupants
    public boolean addOccupants(int members) {

        if (members <= 0 || members > getAvailableSlots() || !available) {
            return false;
        }

        occupiedSlots += members;
        return true;
    }

    // Remove occupants
    public boolean removeOccupants(int members) {

        if (members <= 0 || members > occupiedSlots) {
            return false;
        }

        occupiedSlots -= members;
        return true;
    }

    // Update shelter availability
    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Display shelter information
    @Override
    public String toString() {
        return "Shelter ID: " + shelterId +
               "\nShelter Name: " + shelterName +
               "\nLocation ID: " + locationId +
               "\nCapacity: " + capacity +
               "\nOccupied Slots: " + occupiedSlots +
               "\nAvailable Slots: " + getAvailableSlots() +
               "\nAvailable: " + isAvailable();
    }
}
