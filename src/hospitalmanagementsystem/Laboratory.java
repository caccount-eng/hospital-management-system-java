/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

/**
 *
 * @author csy12
 */
public class Laboratory extends HospitalFacility {
    private String laboratoryType;
    private int numberOfMachines;
    private String technicianAssigned;
    private String equipmentStatus;
    private String lastMaintenanceDate;

    public Laboratory(String facilityId, String facilityName, String location,
                      int capacity, int occupancy, boolean isAvailable,
                      String laboratoryType, int numberOfMachines,
                      String technicianAssigned, String equipmentStatus,
                      String lastMaintenanceDate) {
        super(facilityId, facilityName, location, capacity, occupancy, isAvailable);

        this.laboratoryType = laboratoryType;
        this.numberOfMachines = numberOfMachines;
        this.technicianAssigned = technicianAssigned;
        this.equipmentStatus = equipmentStatus;
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

    @Override
    public String getType() {
        return "Laboratory";
    }

    @Override
    public double getOccupancyPercentage() {
        if (capacity == 0) {
            return 0.0;
        }

        return (occupancy * 100.0) / capacity;
    }

    public String getLaboratoryType() {
        return laboratoryType;
    }

    public void setLaboratoryType(String laboratoryType) {
        this.laboratoryType = laboratoryType;
    }

    public int getNumberOfMachines() {
        return numberOfMachines;
    }

    public void setNumberOfMachines(int numberOfMachines) {
        if (numberOfMachines > 0) {
            this.numberOfMachines = numberOfMachines;
        }
    }

    public String getTechnicianAssigned() {
        return technicianAssigned;
    }

    public void setTechnicianAssigned(String technicianAssigned) {
        this.technicianAssigned = technicianAssigned;
    }

    public String getEquipmentStatus() {
        return equipmentStatus;
    }

    public void setEquipmentStatus(String equipmentStatus) {
        this.equipmentStatus = equipmentStatus;
    }

    public String getLastMaintenanceDate() {
        return lastMaintenanceDate;
    }

    public void setLastMaintenanceDate(String lastMaintenanceDate) {
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "|" + laboratoryType + "|" + numberOfMachines
                + "|" + technicianAssigned + "|" + equipmentStatus
                + "|" + lastMaintenanceDate;
    }

    @Override
    public String toString() {
        return super.toString() +
               " | Laboratory Type: " + laboratoryType +
               " | Number of Machines: " + numberOfMachines +
               " | Technician Assigned: " + technicianAssigned +
               " | Equipment Status: " + equipmentStatus +
               " | Last Maintenance: " + lastMaintenanceDate;
    }
}
