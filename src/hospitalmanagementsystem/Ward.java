/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

/**
 *
 * @author csy12
 */
public class Ward extends HospitalFacility {
    private String wardType;
    private int numberOfBeds;
    private String supervisionLevel;
    private int admittedPatientCount;
    private String lastInspectionDate;

    public Ward(String facilityId, String facilityName, String location,
                int capacity, int occupancy, boolean isAvailable,
                String wardType, int numberOfBeds, String supervisionLevel,
                int admittedPatientCount, String lastInspectionDate) {
        super(facilityId, facilityName, location, capacity, occupancy, isAvailable);
        this.wardType = wardType;
        this.numberOfBeds = numberOfBeds;
        this.supervisionLevel = supervisionLevel;
        this.admittedPatientCount = admittedPatientCount;
        this.lastInspectionDate = lastInspectionDate;
    }

    @Override
    public String getType() {
        return "Ward";
    }

    @Override
    public double getOccupancyPercentage() {
        if (capacity == 0) {
            return 0.0;
        }
        return (occupancy * 100.0) / capacity;
    }

    public String getWardType() {
        return wardType;
    }

    public void setWardType(String wardType) {
        this.wardType = wardType;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public void setNumberOfBeds(int numberOfBeds) {
        if (numberOfBeds > 0) {
            this.numberOfBeds = numberOfBeds;
        }
    }

    public String getSupervisionLevel() {
        return supervisionLevel;
    }

    public void setSupervisionLevel(String supervisionLevel) {
        this.supervisionLevel = supervisionLevel;
    }

    public int getAdmittedPatientCount() {
        return admittedPatientCount;
    }

    public void setAdmittedPatientCount(int admittedPatientCount) {
        if (admittedPatientCount >= 0 && admittedPatientCount <= numberOfBeds) {
            this.admittedPatientCount = admittedPatientCount;
        }
    }

    public String getLastInspectionDate() {
        return lastInspectionDate;
    }

    public void setLastInspectionDate(String lastInspectionDate) {
        this.lastInspectionDate = lastInspectionDate;
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "|" + wardType + "|" + numberOfBeds
                + "|" + supervisionLevel + "|" + admittedPatientCount
                + "|" + lastInspectionDate;
    }

    @Override
    public String toString() {
        return super.toString() + " | Ward Type: " + wardType + " | Number of Beds: " +
               numberOfBeds + " | Supervision Level: " + supervisionLevel +
               " | Admitted Patients: " + admittedPatientCount + " | Last Inspection: " +
               lastInspectionDate;
    }
}
