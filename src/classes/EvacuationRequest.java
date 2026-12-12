
package classes;

import enums.DisasterType;
import enums.UrgencyLevel;
import enums.RequestStatus;

public class EvacuationRequest {

    private String requestId;
    private String householdId;
    private String barangay;
    private DisasterType disasterType;
    private UrgencyLevel urgency;
    private RequestStatus requestStatus;
    private String dataStatus;

    public EvacuationRequest(
            String requestId,
            String householdId,
            String barangay,
            DisasterType disasterType,
            UrgencyLevel urgency,
            RequestStatus requestStatus,
            String dataStatus) {

        if (requestId == null || requestId.trim().isEmpty()) {
            throw new IllegalArgumentException("Request ID cannot be empty.");
        }

        if (householdId == null || householdId.trim().isEmpty()) {
            throw new IllegalArgumentException("Household ID cannot be empty.");
        }

        if (barangay == null || barangay.trim().isEmpty()) {
            throw new IllegalArgumentException("Barangay cannot be empty.");
        }

        if (disasterType == null || urgency == null || requestStatus == null) {
            throw new IllegalArgumentException("Disaster type, urgency, and status are required.");
        }

        if (dataStatus == null || dataStatus.trim().isEmpty()) {
            throw new IllegalArgumentException("Data status cannot be empty.");
        }

        this.requestId = requestId;
        this.householdId = householdId;
        this.barangay = barangay;
        this.disasterType = disasterType;
        this.urgency = urgency;
        this.requestStatus = requestStatus;
        this.dataStatus = dataStatus;
    }

    public String getRequestId() {
        return requestId;
    }

    public String getHouseholdId() {
        return householdId;
    }

    public String getBarangay() {
        return barangay;
    }

    public DisasterType getDisasterType() {
        return disasterType;
    }

    public UrgencyLevel getUrgency() {
        return urgency;
    }

    public RequestStatus getRequestStatus() {
        return requestStatus;
    }

    public String getDataStatus() {
        return dataStatus;
    }

    public void setRequestStatus(RequestStatus requestStatus) {
        if (requestStatus == null) {
            throw new IllegalArgumentException("Request status cannot be null.");
        }

        this.requestStatus = requestStatus;
    }

    @Override
    public String toString() {
        return "EVACUATION REQUEST INFORMATION\n" +
                "Request ID     : " + requestId + "\n" +
                "Household ID   : " + householdId + "\n" +
                "Barangay       : " + barangay + "\n" +
                "Disaster Type  : " + disasterType + "\n" +
                "Urgency        : " + urgency + "\n" +
                "Request Status : " + requestStatus + "\n" +
                "Data Status    : " + dataStatus;
    }
}
