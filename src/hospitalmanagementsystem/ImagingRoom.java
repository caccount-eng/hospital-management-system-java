/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

/**
 *
 * @author csy12
 */
public class ImagingRoom extends HospitalFacility {
    private String imagingType;
    private String equipmentModel;
    private String radiologistAssigned;
    private String equipmentStatus;
    private String lastCalibrationDate;

    public ImagingRoom(String facilityId, String facilityName, String location,
                       int capacity, int occupancy, boolean isAvailable,
                       String imagingType, String equipmentModel,
                       String radiologistAssigned, String equipmentStatus,
                       String lastCalibrationDate) {
        super(facilityId, facilityName, location, capacity, occupancy, isAvailable);
        this.imagingType = imagingType;
        this.equipmentModel = equipmentModel;
        this.radiologistAssigned = radiologistAssigned;
        this.equipmentStatus = equipmentStatus;
        this.lastCalibrationDate = lastCalibrationDate;
    }

    @Override
    public String getType() {
        return "Imaging Room";
    }

    @Override
    public double getOccupancyPercentage() {
        if (capacity == 0) {
            return 0.0;
        }
        return (occupancy * 100.0) / capacity;
    }

    public String getImagingType() {
        return imagingType;
    }

    public void setImagingType(String imagingType) {
        this.imagingType = imagingType;
    }

    public String getEquipmentModel() {
        return equipmentModel;
    }

    public void setEquipmentModel(String equipmentModel) {
        this.equipmentModel = equipmentModel;
    }

    public String getRadiologistAssigned() {
        return radiologistAssigned;
    }

    public void setRadiologistAssigned(String radiologistAssigned) {
        this.radiologistAssigned = radiologistAssigned;
    }

    public String getEquipmentStatus() {
        return equipmentStatus;
    }

    public void setEquipmentStatus(String equipmentStatus) {
        this.equipmentStatus = equipmentStatus;
    }

    public String getLastCalibrationDate() {
        return lastCalibrationDate;
    }

    public void setLastCalibrationDate(String lastCalibrationDate) {
        this.lastCalibrationDate = lastCalibrationDate;
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "|" + imagingType + "|" + equipmentModel
                + "|" + radiologistAssigned + "|" + equipmentStatus
                + "|" + lastCalibrationDate;
    }

    @Override
    public String toString() {
        return super.toString() + " | Imaging Type: " + imagingType +
               " | Equipment Model: " + equipmentModel + " | Radiologist: " +
               radiologistAssigned + " | Equipment Status: " + equipmentStatus +
               " | Last Calibration: " + lastCalibrationDate;
    }
}
