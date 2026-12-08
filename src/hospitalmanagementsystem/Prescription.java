/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

/**
 *
 * @author Admin
 */
public class Prescription {
     // Fields (attributes from class diagram + link fields)
    private String prescriptionId;
    private String recordId;    // links back to the MedicalRecord it belongs to
    private String patientId;   // stored directly too, so we can search by patient easily
    private String doctorId;
    private String medicineName;
    private String dosage;
    private String instruction;

    //  Constructor 
    public Prescription(String prescriptionId, String recordId, String patientId,
                         String doctorId, String medicineName, String dosage, String instruction) {
        this.prescriptionId = prescriptionId;
        this.recordId = recordId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.medicineName = medicineName;
        this.dosage = dosage;
        this.instruction = instruction;
    }

    //  Method (from class diagram) 
    // A simple check the DOCTOR side would call before saving a new
    // prescription - makes sure the important fields are not empty.
    public boolean issuePrescription() {
        return medicineName != null && !medicineName.isEmpty()
                && dosage != null && !dosage.isEmpty();
    }

    //  Getters and setters 
    public String getPrescriptionId() { return prescriptionId; }
    public void setPrescriptionId(String prescriptionId) { this.prescriptionId = prescriptionId; }

    public String getRecordId() { return recordId; }
    public void setRecordId(String recordId) { this.recordId = recordId; }

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }

    public String getMedicineName() { return medicineName; }
    public void setMedicineName(String medicineName) { this.medicineName = medicineName; }

    public String getDosage() { return dosage; }
    public void setDosage(String dosage) { this.dosage = dosage; }

    public String getInstruction() { return instruction; }
    public void setInstruction(String instruction) { this.instruction = instruction; }

    // medicineName, dosage and instruction are typed freely into a text
    // box, so they could contain a "|" symbol or a line break by accident,
    // which would corrupt our pipe-separated, one-record-per-line file.
    // This method replaces both with a plain space before saving.
    private String clean(String text) {
        if (text == null) {
            return "";
        }
        return text.replace("|", " ").replace("\r", " ").replace("\n", " ");
    }

    //  toString() 
    // Format: prescriptionId|recordId|patientId|doctorId|medicineName|dosage|instruction
    @Override
    public String toString() {
        return prescriptionId + "|" + recordId + "|" + patientId + "|" + doctorId + "|" +
               clean(medicineName) + "|" + clean(dosage) + "|" + clean(instruction);
    }
}