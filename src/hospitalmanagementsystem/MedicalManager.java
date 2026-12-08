/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

/**
 *
 * @author csy12
 */
public class MedicalManager extends User {
    private String managerId;
    private String departmentId;
    private String departmentName;
    private String qualifications;
    private int yearsOfExperience;
    private String specialization;

    public MedicalManager(String userId, String password, String name, String gender,
                          String dateOfBirth, String phoneNumber, String email, String address,
                          String managerId, String departmentId, String departmentName,
                          String qualifications, int yearsOfExperience, String specialization) {
        super(userId, password, name, gender, dateOfBirth, phoneNumber, email, address);
        this.managerId = managerId;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.qualifications = qualifications;
        this.yearsOfExperience = yearsOfExperience;
        this.specialization = specialization;
    }

    @Override
    public String getRole() {
        return "MedicalManager";
    }

    public String getManagerId() {
        return managerId;
    }

    public void setManagerId(String managerId) {
        this.managerId = managerId;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getQualifications() {
        return qualifications;
    }

    public void setQualifications(String qualifications) {
        this.qualifications = qualifications;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience >= 0) {
            this.yearsOfExperience = yearsOfExperience;
        }
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public String toString() {
        return userId + "|" + password + "|" + name + "|" + gender + "|" +
               dateOfBirth + "|" + phoneNumber + "|" + email + "|" + address + 
                "|" + managerId + "|" + departmentId + "|" +departmentName + "|" 
                + qualifications + "|" + yearsOfExperience + "|" + specialization;
    }
}
