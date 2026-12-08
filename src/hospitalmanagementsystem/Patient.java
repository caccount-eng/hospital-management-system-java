/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

/**
 *
 * @author csy12
 */
public class Patient extends User {
    private String bloodType;
    private String medicalHistory;
    private String allergies;
    private String insuranceProvider;
    private String insuranceId;
    private String emergencyContact;
    private String emergencyContactPhone;

    public Patient(String userId, String password, String name, String gender,
                   String dateOfBirth, String phoneNumber, String email, String address,
                   String bloodType, String medicalHistory, String allergies,
                   String insuranceProvider, String insuranceId, String emergencyContact,
                   String emergencyContactPhone) {
        super(userId, password, name, gender, dateOfBirth, phoneNumber, email, address);
        this.bloodType = bloodType;
        this.medicalHistory = medicalHistory;
        this.allergies = allergies;
        this.insuranceProvider = insuranceProvider;
        this.insuranceId = insuranceId;
        this.emergencyContact = emergencyContact;
        this.emergencyContactPhone = emergencyContactPhone;
    }

    @Override
    public String getRole() {
        return "Patient";
    }

    public String getBloodType() {
        return bloodType;
    }

    public void setBloodType(String bloodType) {
        this.bloodType = bloodType;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    public String getAllergies() {
        return allergies;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    public String getInsuranceProvider() {
        return insuranceProvider;
    }

    public void setInsuranceProvider(String insuranceProvider) {
        this.insuranceProvider = insuranceProvider;
    }

    public String getInsuranceId() {
        return insuranceId;
    }

    public void setInsuranceId(String insuranceId) {
        this.insuranceId = insuranceId;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }

    public String getEmergencyContactPhone() {
        return emergencyContactPhone;
    }

    public void setEmergencyContactPhone(String emergencyContactPhone) {
        this.emergencyContactPhone = emergencyContactPhone;
    }

    @Override
    public String toString() {
        return userId + "|" + password + "|" + name + "|" + gender + "|" +
               dateOfBirth + "|" + phoneNumber + "|" + email + "|" + address + "|" + bloodType + "|" + medicalHistory + "|" +
               allergies + "|" + insuranceProvider + "|" + insuranceId + "|" +
               emergencyContact + "|" + emergencyContactPhone;
    }
}
