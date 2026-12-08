package hospitalmanagementsystem;

/**
 * A request made by a doctor to use a laboratory or imaging facility.
 */
public class MedicalRequest {
    private String requestId;
    private String doctorId;
    private String patientId;
    private String facilityId;
    private String requestType;
    private String requestedDate;
    private String requestedTime;
    private String status;
    private String notes;

    public MedicalRequest(String requestId, String doctorId, String patientId,
            String facilityId, String requestType, String requestedDate,
            String requestedTime, String status, String notes) {
        this.requestId = requestId;
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.facilityId = facilityId;
        this.requestType = requestType;
        this.requestedDate = requestedDate;
        this.requestedTime = requestedTime;
        this.status = status;
        this.notes = notes;
    }

    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }
    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }
    public String getFacilityId() { return facilityId; }
    public void setFacilityId(String facilityId) { this.facilityId = facilityId; }
    public String getRequestType() { return requestType; }
    public void setRequestType(String requestType) { this.requestType = requestType; }
    public String getRequestedDate() { return requestedDate; }
    public void setRequestedDate(String requestedDate) { this.requestedDate = requestedDate; }
    public String getRequestedTime() { return requestedTime; }
    public void setRequestedTime(String requestedTime) { this.requestedTime = requestedTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    @Override
    public String toString() {
        return requestId + "|" + doctorId + "|" + patientId + "|" + facilityId
                + "|" + requestType + "|" + requestedDate + "|" + requestedTime
                + "|" + status + "|" + notes;
    }
}
