/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

/**
 *
 * @author csy12
 */

public class ConsultationRoom extends HospitalFacility {
    private String doctorAssigned;
    private String roomType;
    private String equipmentAvailable;
    private String lastMaintenanceDate;

    public ConsultationRoom(String facilityId, String facilityName, String location,
                            int capacity, int occupancy, boolean isAvailable,
                            String doctorAssigned, String roomType, String equipmentAvailable,
                            String lastMaintenanceDate) {
        super(facilityId, facilityName, location, capacity, occupancy, isAvailable);
        this.doctorAssigned = doctorAssigned;
        this.roomType = roomType;
        this.equipmentAvailable = equipmentAvailable;
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

    @Override
    public String getType() {
        return "Consultation Room";
    }

    @Override
    public double getOccupancyPercentage() {
        if (capacity == 0) {
            return 0.0;
        }
        return (occupancy * 100.0) / capacity;
    }

    public String getDoctorAssigned() {
        return doctorAssigned;
    }

    public void setDoctorAssigned(String doctorAssigned) {
        this.doctorAssigned = doctorAssigned;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public String getEquipmentAvailable() {
        return equipmentAvailable;
    }

    public void setEquipmentAvailable(String equipmentAvailable) {
        this.equipmentAvailable = equipmentAvailable;
    }

    public String getLastMaintenanceDate() {
        return lastMaintenanceDate;
    }

    public void setLastMaintenanceDate(String lastMaintenanceDate) {
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "|" + doctorAssigned + "|" + roomType
                + "|" + equipmentAvailable + "|" + lastMaintenanceDate;
    }

    @Override
    public String toString() {
        return super.toString() + " | Doctor: " + doctorAssigned + " | Room Type: " +
               roomType + " | Equipment: " + equipmentAvailable + " | Last Maintenance: " +
               lastMaintenanceDate;
    }
}
