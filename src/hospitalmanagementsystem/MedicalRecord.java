/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;

/**
 *
 * @author Admin
 */
public class MedicalRecord {
    private String recordId;
    private String patientId;
    private String doctorId;
    private String recordDate;         // yyyy-MM-dd
    private String vitalSigns;         // exp: "BP 120/80, Temp 36.8C"
    private String consultationNotes;  // free-text notes from the doctor

    // Constructor 
    public MedicalRecord(String recordId, String patientId, String doctorId,
                          String recordDate, String vitalSigns, String consultationNotes) {
        this.recordId = recordId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.recordDate = recordDate;
        this.vitalSigns = vitalSigns;
        this.consultationNotes = consultationNotes;
    }

    // Method
    // "addRecord()" in the diagram = creating a new MedicalRecord object
    // (via the constructor above) then saving it with
    // MedicalRecordFileOperations.addRecord(record).
    //
    // "updateRecord()" = changing the details on an existing object,
    // which is what this method does:
    public void updateRecord(String newVitalSigns, String newConsultationNotes) {
        this.vitalSigns = newVitalSigns;
        this.consultationNotes = newConsultationNotes;
    }

    // Getters and setters
    public String getRecordId() { return recordId; }
    public void setRecordId(String recordId) { this.recordId = recordId; }

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }

    public String getRecordDate() { return recordDate; }
    public void setRecordDate(String recordDate) { this.recordDate = recordDate; }

    public String getVitalSigns() { return vitalSigns; }
    public void setVitalSigns(String vitalSigns) { this.vitalSigns = vitalSigns; }

    public String getConsultationNotes() { return consultationNotes; }
    public void setConsultationNotes(String consultationNotes) { this.consultationNotes = consultationNotes; }

    // vitalSigns and consultationNotes are typed freely by a doctor into a
    // text box, so they could contain a "|" symbol or a line break by
    // accident. Since our text file uses "|" to separate fields and one
    // line per record, either of those would corrupt the file. This method
    // replaces both with a plain space before saving.
    private String clean(String text) {
        if (text == null) {
            return "";
        }
        return text.replace("|", " ").replace("\r", " ").replace("\n", " ");
    }

    // toString()
    // Format: recordId|patientId|doctorId|recordDate|vitalSigns|consultationNotes
    @Override
    public String toString() {
        return recordId + "|" + patientId + "|" + doctorId + "|" +
               recordDate + "|" + clean(vitalSigns) + "|" + clean(consultationNotes);
    }
}