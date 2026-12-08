/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

/**
 *
 * @author csy12
 */
public class Doctor extends User {
    private String specialization;
    private String licenseNumber;
    private String qualifications;
    private String departmentId;
    private int yearsOfExperience;
    private double consultationRate;
    private boolean isAvailable;

    public Doctor(String userId, String password, String name, String gender,
                  String dateOfBirth, String phoneNumber, String email, String address,
                  String specialization, String licenseNumber, String qualifications,
                  String departmentId, int yearsOfExperience, double consultationRate,
                  boolean isAvailable) {
        super(userId, password, name, gender, dateOfBirth, phoneNumber, email, address);
        this.specialization = specialization;
        this.licenseNumber = licenseNumber;
        this.qualifications = qualifications;
        this.departmentId = departmentId;
        this.yearsOfExperience = yearsOfExperience;
        validateConsultationRate(consultationRate);
        this.consultationRate = consultationRate;
        this.isAvailable = isAvailable;
    }

    @Override
    public String getRole() {
        return "Doctor";
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getQualifications() {
        return qualifications;
    }

    public void setQualifications(String qualifications) {
        this.qualifications = qualifications;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public double getConsultationRate() {
        return consultationRate;
    }

    public void setConsultationRate(double consultationRate) {
        validateConsultationRate(consultationRate);
        this.consultationRate = consultationRate;
    }

    // Apply the same rule when creating a doctor and changing the rate.
    private void validateConsultationRate(double consultationRate) {
        if (consultationRate <= 0) {
            throw new IllegalArgumentException("Consultation rate must be greater than zero.");
        }
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public String toString() {
        return userId + "|" + password + "|" + name + "|" + gender + "|" +
               dateOfBirth + "|" + phoneNumber + "|" + email + "|" + address + "|" + specialization + "|" + licenseNumber + "|" +
               qualifications + "|" + departmentId + "|" + yearsOfExperience + "|" +
               consultationRate + "|" + isAvailable;
    }
}
