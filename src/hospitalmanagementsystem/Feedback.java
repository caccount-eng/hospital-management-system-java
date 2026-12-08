/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

/**
 *
 * @author Admin
 */
public class Feedback {
    // Fields (attributes from class diagram) 
    private String feedbackId;
    private String patientId;
    private String doctorId;
    private String appointmentId; // links this feedback to one specific visit
    private int rating;     // 1 to 5
    private String comment;

    // Constructor 
    public Feedback(String feedbackId, String patientId, String doctorId,
                     String appointmentId, int rating, String comment) {
        this.feedbackId = feedbackId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentId = appointmentId;
        this.rating = rating;
        this.comment = comment;
    }

    // Method (from class diagram)
    // Makes sure the rating is always between 1 and 5 before it gets saved.
    public boolean submitFeedback() {
        if (rating < 1) {
            rating = 1;
        } else if (rating > 5) {
            rating = 5;
        }
        return true;
    }

    // Getters and setters 
    public String getFeedbackId() { return feedbackId; }
    public void setFeedbackId(String feedbackId) { this.feedbackId = feedbackId; }

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }

    public String getAppointmentId() { return appointmentId; }
    public void setAppointmentId(String appointmentId) { this.appointmentId = appointmentId; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    // comment is typed freely by the patient into a text box, so it could
    // contain a "|" symbol or a line break by accident. Since the text file
    // uses "|" to separate fields and one line per record, either of those
    // would corrupt the file. This replaces both with a plain space.
    private String clean(String text) {
        if (text == null) {
            return "";
        }
        return text.replace("|", " ").replace("\r", " ").replace("\n", " ");
    }

    // toString()
    // Format: feedbackId|patientId|doctorId|appointmentId|rating|comment
    @Override
    public String toString() {
        return feedbackId + "|" + patientId + "|" + doctorId + "|" + appointmentId + "|" + rating + "|" + clean(comment);
    } 
}