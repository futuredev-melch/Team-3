
package classes;

import enums.DisasterType;
import enums.UrgencyLevel;
import enums.RequestStatus;
import java.time.LocalDateTime;

public class EvacuationRequest {

    // Request information
    private String requestId;
    private String householdId;
    private DisasterType disasterType;
    private UrgencyLevel urgencyLevel;
    private RequestStatus status;
    private LocalDateTime requestTime;

    // Constructor
    public EvacuationRequest(
            String requestId,
            String householdId,
            DisasterType disasterType,
            UrgencyLevel urgencyLevel) {

        if (requestId == null || requestId.trim().isEmpty()) {
            throw new IllegalArgumentException("Request ID is required.");
        }

        if (householdId == null || householdId.trim().isEmpty()) {
            throw new IllegalArgumentException("Household ID is required.");
        }

        if (disasterType == null || urgencyLevel == null) {
            throw new IllegalArgumentException("Disaster type and urgency are required.");
        }

        this.requestId = requestId;
        this.householdId = householdId;
        this.disasterType = disasterType;
        this.urgencyLevel = urgencyLevel;
        this.status = RequestStatus.PENDING;
        this.requestTime = LocalDateTime.now();
    }

    // Getters
    public String getRequestId() {
        return requestId;
    }

    public String getHouseholdId() {
        return householdId;
    }

    public DisasterType getDisasterType() {
        return disasterType;
    }

    public UrgencyLevel getUrgencyLevel() {
        return urgencyLevel;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public LocalDateTime getRequestTime() {
        return requestTime;
    }

    // Setter
    public void setStatus(RequestStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null.");
        }

        this.status = status;
    }

    // Display request information
    @Override
    public String toString() {
        return "Request ID: " + requestId +
               "\nHousehold ID: " + householdId +
               "\nDisaster Type: " + disasterType +
               "\nUrgency Level: " + urgencyLevel +
               "\nStatus: " + status +
               "\nRequest Time: " + requestTime;
    }
}
