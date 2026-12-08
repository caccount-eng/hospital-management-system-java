/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

/**
 *
 * @author csy12
 */
public abstract class HospitalFacility {
    private String facilityId;
    private String facilityName;
    private String location;
    protected int capacity;
    protected int occupancy;
    private boolean isAvailable;

    public HospitalFacility(String facilityId, String facilityName, String location,
                            int capacity, int occupancy, boolean isAvailable) {
        this.facilityId = facilityId;
        this.facilityName = facilityName;
        this.location = location;
        this.capacity = capacity;
        this.occupancy = occupancy;
        this.isAvailable = isAvailable;
    }

    public abstract String getType();

    public abstract double getOccupancyPercentage();

    public int getAvailableCapacity() {
        return capacity - occupancy;
    }

    public String getFacilityId() {
        return facilityId;
    }

    public void setFacilityId(String facilityId) {
        this.facilityId = facilityId;
    }

    public String getFacilityName() {
        return facilityName;
    }

    public void setFacilityName(String facilityName) {
        this.facilityName = facilityName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity > 0) {
            this.capacity = capacity;
        }
    }

    public int getOccupancy() {
        return occupancy;
    }

    public void setOccupancy(int occupancy) {
        if (occupancy >= 0 && occupancy <= capacity) {
            this.occupancy = occupancy;
        }
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    // Store only field values, in the order used by FacilityFileOperations.
    public String toFileString() {
        return facilityId + "|" + facilityName + "|" + location + "|"
                + capacity + "|" + occupancy + "|" + isAvailable;
    }

    @Override
    public String toString() {
        return "Facility ID: " + facilityId + " | Name: " + facilityName +
               " | Location: " + location + " | Type: " + getType() +
               " | Capacity: " + capacity + " | Occupancy: " + occupancy +
               " | Available Capacity: " + getAvailableCapacity() +
               " | Occupancy %: " + String.format("%.2f", getOccupancyPercentage()) +
               " | Status: " + (isAvailable ? "Available" : "Not Available");
    }
}
