package hospitalmanagementsystem;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class CreateMedicalRequest extends JFrame {
    private Doctor doctor;
    private JTextField txtPatientId = new JTextField(22);
    private JComboBox<String> cmbRequestType = new JComboBox<>(new String[]{"Laboratory Test", "X-Ray", "Imaging"});
    private JComboBox<String> cmbFacility = new JComboBox<>();
    private JTextField txtDate = new JTextField(LocalDate.now().toString(), 22);
    private JTextField txtTime = new JTextField("09:00", 22);
    private JTextArea txtNotes = new JTextArea(4, 22);
    private ArrayList<HospitalFacility> facilities = new ArrayList<>();

    public CreateMedicalRequest(Doctor doctor) {
        this.doctor = doctor;
        setTitle("Create Medical Request");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        cmbRequestType.addActionListener(e -> loadFacilities());
        loadFacilities();
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 22, 10, 22));
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(5, 5, 5, 5);
        constraints.anchor = GridBagConstraints.NORTHWEST;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        addRow(form, constraints, 0, "Patient ID", txtPatientId);
        addRow(form, constraints, 1, "Request Type", cmbRequestType);
        addRow(form, constraints, 2, "Facility", cmbFacility);
        addRow(form, constraints, 3, "Date (yyyy-MM-dd)", txtDate);
        addRow(form, constraints, 4, "Time (HH:mm)", txtTime);
        addRow(form, constraints, 5, "Request Notes", new JScrollPane(txtNotes));
        add(form, BorderLayout.CENTER);

        JButton submitButton = new JButton("Submit Request");
        submitButton.addActionListener(e -> submitRequest());
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        JPanel actions = new JPanel();
        actions.add(submitButton);
        actions.add(closeButton);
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

    private void loadFacilities() {
        cmbFacility.removeAllItems();
        facilities.clear();
        String requestType = (String) cmbRequestType.getSelectedItem();
        for (HospitalFacility facility : FacilityFileOperations.getAllFacilities()) {
            boolean laboratoryRequest = "Laboratory Test".equals(requestType) && facility instanceof Laboratory;
            boolean imagingRequest = !"Laboratory Test".equals(requestType) && facility instanceof ImagingRoom;
            if ((laboratoryRequest || imagingRequest) && facility.isAvailable()) {
                facilities.add(facility);
                cmbFacility.addItem(facility.getFacilityId() + " - " + facility.getFacilityName());
            }
        }
    }

    private void submitRequest() {
        String patientId = txtPatientId.getText().trim();
        String date = txtDate.getText().trim();
        String time = txtTime.getText().trim();
        int facilityIndex = cmbFacility.getSelectedIndex();
        User patient = UserFileOperations.getUserById(patientId);
        if (!(patient instanceof Patient)) {
            JOptionPane.showMessageDialog(this, "Please enter a valid patient ID.",
                    "Validation Error", JOptionPane.PLAIN_MESSAGE);
            return;
        }
        if (facilityIndex == -1) {
            JOptionPane.showMessageDialog(this, "No suitable available facility was found for this request type.",
                    "Validation Error", JOptionPane.PLAIN_MESSAGE);
            return;
        }
        try {
            LocalDate requestedDate = LocalDate.parse(date);
            if (requestedDate.isBefore(LocalDate.now()) || !time.matches("([01]\\d|2[0-3]):[0-5]\\d")) {
                throw new IllegalArgumentException();
            }
        } catch (DateTimeParseException | IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Enter a current or future date and a valid time in HH:mm format.",
                    "Validation Error", JOptionPane.PLAIN_MESSAGE);
            return;
        }

        HospitalFacility facility = facilities.get(facilityIndex);
        MedicalRequest request = new MedicalRequest(MedicalRequestFileOperations.generateRequestId(),
                doctor.getUserId(), patientId, facility.getFacilityId(),
                (String) cmbRequestType.getSelectedItem(), date, time, "Pending", txtNotes.getText().trim());
        if (MedicalRequestFileOperations.addMedicalRequest(request)) {
            JOptionPane.showMessageDialog(this, "Medical request submitted successfully.",
                    "Message", JOptionPane.PLAIN_MESSAGE);
            dispose();
        }
    }
}
