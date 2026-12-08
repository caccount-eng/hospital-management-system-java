/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

/**
 *
 * @author CLIVE
 */
public class DoctorShift {
    private final String shiftId;
    private String doctorId;
    private String departmentId;
    private String shiftDate;
    private String startTime;
    private String endTime;


    public DoctorShift(String shiftId, String doctorId, String departmentId, String shiftDate, String startTime, String endTime){
        this.shiftId = shiftId;
        this.doctorId = doctorId;
        this.departmentId = departmentId;
        this.shiftDate = shiftDate;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public String getShiftId() {
        return shiftId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public String getShiftDate() {
        return shiftDate;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }
}
