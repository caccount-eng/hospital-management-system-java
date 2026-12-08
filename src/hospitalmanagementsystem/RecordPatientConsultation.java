package hospitalmanagementsystem;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class RecordPatientConsultation extends JFrame {
    private Doctor doctor;
    private Appointment appointment;
    private JTextField txtVitalSigns = new JTextField(30);
    private JTextField txtDiagnosis = new JTextField(30);
    private JTextField txtMedicine = new JTextField(30);
    private JTextField txtDosage = new JTextField(30);
    private JTextArea txtInstructions = new JTextArea(3, 30);
    private JTextArea txtNotes = new JTextArea(5, 30);

    public RecordPatientConsultation(Doctor doctor, Appointment appointment) {
        this.doctor = doctor;
        this.appointment = appointment;
        setTitle("Record Patient Consultation");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        User patient = UserFileOperations.getUserById(appointment.getPatientId());
        String patientName = patient == null ? appointment.getPatientId() : patient.getName();
        JLabel heading = new JLabel("Consultation: " + patientName + " (" + appointment.getPatientId() + ")",
                javax.swing.SwingConstants.CENTER);
        heading.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 5, 12));
        add(heading, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 18, 8, 18));
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(5, 5, 5, 5);
        constraints.anchor = GridBagConstraints.NORTHWEST;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        addRow(form, constraints, 0, "Vital Signs", txtVitalSigns);
        addRow(form, constraints, 1, "Diagnosis", txtDiagnosis);
        addRow(form, constraints, 2, "Medicine", txtMedicine);
        addRow(form, constraints, 3, "Dosage", txtDosage);
        addRow(form, constraints, 4, "Instructions", new JScrollPane(txtInstructions));
        addRow(form, constraints, 5, "Consultation Notes", new JScrollPane(txtNotes));
        add(form, BorderLayout.CENTER);

        JButton saveButton = new JButton("Save Consultation");
        saveButton.addActionListener(e -> saveConsultation());
        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dispose());
        JPanel actions = new JPanel();
        actions.add(saveButton);
        actions.add(cancelButton);
        add(actions, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(null);
    }

    private void addRow(JPanel form, GridBagConstraints constraints, int row, String label, java.awt.Component component) {
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.weightx = 0;
        form.add(new JLabel(label + ":"), constraints);
        constraints.gridx = 1;
        constraints.weightx = 1;
        form.add(component, constraints);
    }

    private void saveConsultation() {
        String vitalSigns = txtVitalSigns.getText().trim();
        String diagnosis = txtDiagnosis.getText().trim();
        String notes = txtNotes.getText().trim();
        String medicine = txtMedicine.getText().trim();
        String dosage = txtDosage.getText().trim();
        String instructions = txtInstructions.getText().trim();
        if (vitalSigns.isEmpty() || diagnosis.isEmpty() || notes.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vital signs, diagnosis, and consultation notes are required.",
                    "Validation Error", JOptionPane.PLAIN_MESSAGE);
            return;
        }
        if (medicine.isEmpty() != dosage.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter both medicine and dosage, or leave both blank.",
                    "Validation Error", JOptionPane.PLAIN_MESSAGE);
            return;
        }

        String consultationNotes = "Diagnosis: " + diagnosis + ". " + notes;
        MedicalRecord record = new MedicalRecord(MedicalRecordFileOperations.generateRecordId(),
                appointment.getPatientId(), doctor.getUserId(), LocalDate.now().toString(), vitalSigns, consultationNotes);
        if (!MedicalRecordFileOperations.addRecord(record)) {
            return;
        }

        if (!medicine.isEmpty()) {
            Prescription prescription = new Prescription(PrescriptionFileOperations.generatePrescriptionId(),
                    record.getRecordId(), appointment.getPatientId(), doctor.getUserId(), medicine, dosage, instructions);
            if (!PrescriptionFileOperations.addPrescription(prescription)) {
                return;
            }
        }

        if (!hasBillingForAppointment()) {
            Billing billing = new Billing(BillingFileOperations.generateBillingId(), appointment.getAppointmentId(),
                    appointment.getPatientId(), 0, "Unpaid");
            billing.calculateTotal(doctor.getConsultationRate());
            if (!BillingFileOperations.addBilling(billing)) {
                return;
            }
        }

        try {
            appointment.complete();
            if (!AppointmentFileOperations.updateAppointment(appointment.getAppointmentId(), appointment)) {
                return;
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Consultation Error", JOptionPane.PLAIN_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this, "Consultation, billing record, and appointment status saved successfully.",
                "Message", JOptionPane.PLAIN_MESSAGE);
        dispose();
    }

    private boolean hasBillingForAppointment() {
        for (Billing billing : BillingFileOperations.getAllBilling()) {
            if (appointment.getAppointmentId().equals(billing.getAppointmentId())) {
                return true;
            }
        }
        return false;
    }
}
