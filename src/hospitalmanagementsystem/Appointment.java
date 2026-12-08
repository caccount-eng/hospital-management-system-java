/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

import java.time.LocalDate;

/**
 *
 * @author Admin
 */
public class Appointment {
    public enum AppointmentStatus {
        PENDING, CONFIRMED, COMPLETED, CANCELLED
    }

    private String appointmentId;
    private String patientId;
    private String doctorId;
    private LocalDate date;
    private String time;   // format: HH:mm (example 14:30)
    private AppointmentStatus status;

    public Appointment(String appointmentId, String patientId, String doctorId,
                        LocalDate date, String time, AppointmentStatus status) {
        // Allow past dates when loading old appointments.
        if (date == null || status == null) {
            throw new IllegalArgumentException("Date and status are required.");
        }
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.time = time;
        this.status = status;
    }

 
    // Called when the appointment is first created/booked.
    public void book() {
        if (status != AppointmentStatus.PENDING) {
            throw new IllegalArgumentException("Only pending appointments can be confirmed.");
        }
        validateBookingDate(date);
        this.status = AppointmentStatus.CONFIRMED;
    }
 
    // Changes the date/time of an existing appointment.
    public void reschedule(LocalDate newDate, String newTime) {
        if (status == AppointmentStatus.COMPLETED || status == AppointmentStatus.CANCELLED) {
            throw new IllegalArgumentException("Completed or cancelled appointments cannot be rescheduled.");
        }
        validateBookingDate(newDate);
        this.date = newDate;
        this.time = newTime;
        this.status = AppointmentStatus.CONFIRMED;
    }
 
    // We do not delete a cancelled appointment — we just change its
    // status, so there is still a history of it.
    public void cancel() {
        if (status == AppointmentStatus.COMPLETED || status == AppointmentStatus.CANCELLED) {
            throw new IllegalArgumentException("This appointment cannot be cancelled.");
        }
        this.status = AppointmentStatus.CANCELLED;
    }

    public void complete() {
        if (status != AppointmentStatus.CONFIRMED) {
            throw new IllegalArgumentException("Only confirmed appointments can be completed.");
        }
        status = AppointmentStatus.COMPLETED;
    }

    private void validateBookingDate(LocalDate bookingDate) {
        if (bookingDate == null || bookingDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Please select today or a future date.");
        }
    }

    public String getAppointmentId() { return appointmentId; }
    public void setAppointmentId(String appointmentId) { this.appointmentId = appointmentId; }
 
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }
 
    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }
 
    public LocalDate getDate() { return date; }
 
    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }
 
    public AppointmentStatus getStatus() { return status; }

    // Turns this object into ONE line of text to save in appointments.txt
    // Format: appointmentId|patientId|doctorId|date|time|status
    @Override
    public String toString() {
        return appointmentId + "|" + patientId + "|" + doctorId + "|" +
               date + "|" + time + "|" + status.name();
    }

}
