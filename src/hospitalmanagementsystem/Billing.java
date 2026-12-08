/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

/**
 *
 * @author Admin
 */
public class Billing {
    private String billingId;
    private String appointmentId;
    private String patientId;
    private double totalAmount;
    private String paymentStatus; // "Unpaid" or "Paid"
 
    // Constructor 
    public Billing(String billingId, String appointmentId, String patientId,
                    double totalAmount, String paymentStatus) {
        this.billingId = billingId;
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
    }
 
    // Method
 
    // Works out the total amount to charge. Kept simple for now —
    // it just uses the doctor's consultation rate. You can expand this
    // later to add lab fees or apply an insurance discount.
    public double calculateTotal(double consultationRate) {
        this.totalAmount = consultationRate;
        return this.totalAmount;
    }
 
    // Marks this bill as paid.
    public boolean makePayment() {
        this.paymentStatus = "Paid";
        return true;
    }
 
    //  Getters and setters 
    public String getBillingId() { return billingId; }
    public void setBillingId(String billingId) { this.billingId = billingId; }
 
    public String getAppointmentId() { return appointmentId; }
    public void setAppointmentId(String appointmentId) { this.appointmentId = appointmentId; }
 
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }
 
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
 
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
 
    //  toString() 
    // Format: billingId|appointmentId|patientId|totalAmount|paymentStatus
    @Override
    public String toString() {
        return billingId + "|" + appointmentId + "|" + patientId + "|" +
               totalAmount + "|" + paymentStatus;
    }
}
