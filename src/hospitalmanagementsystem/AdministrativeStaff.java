/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

/**
 *
 * @author csy12
 */
public class AdministrativeStaff extends User{
    private String staffId;
    private String department;
    private String jobTitle;
    private String employmentStatus;
    private String hireDate;
    private double salary;

    public AdministrativeStaff(String userId, String password, String name, String gender,
                               String dateOfBirth, String phoneNumber, String email, String address,
                               String staffId, String department, String jobTitle,
                               String employmentStatus, String hireDate, double salary) {
        super(userId, password, name, gender, dateOfBirth, phoneNumber, email, address);
        this.staffId = staffId;
        this.department = department;
        this.jobTitle = jobTitle;
        this.employmentStatus = employmentStatus;
        this.hireDate = hireDate;
        this.salary = salary;
    }

    @Override
    public String getRole() {
        return "AdministrativeStaff";
    }

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getEmploymentStatus() {
        return employmentStatus;
    }

    public void setEmploymentStatus(String employmentStatus) {
        this.employmentStatus = employmentStatus;
    }

    public String getHireDate() {
        return hireDate;
    }

    public void setHireDate(String hireDate) {
        this.hireDate = hireDate;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        }
    }

    @Override
    public String toString() {
        return userId + "|" + password + "|" + name + "|" + gender + "|" +
               dateOfBirth + "|" + phoneNumber + "|" + email + "|" + address + "|" + staffId + "|" + department + "|" +
               jobTitle + "|" + employmentStatus + "|" + hireDate + "|" + salary;
    }
}
