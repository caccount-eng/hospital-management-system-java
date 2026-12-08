package hospitalmanagementsystem;

import java.awt.BorderLayout;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class DoctorAppointments extends JFrame {
    private Doctor loggedInDoctor;
    private JTable appointmentTable = new JTable();

    public DoctorAppointments(Doctor doctor) {
        loggedInDoctor = doctor;
        setTitle("My Appointments");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        add(new javax.swing.JLabel("Appointments for Dr. " + doctor.getName(), javax.swing.SwingConstants.CENTER), BorderLayout.NORTH);
        add(new JScrollPane(appointmentTable), BorderLayout.CENTER);

        JButton consultationButton = new JButton("Record Consultation");
        consultationButton.addActionListener(e -> recordConsultation());
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadAppointments());
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        javax.swing.JPanel actions = new javax.swing.JPanel();
        actions.add(consultationButton);
        actions.add(refreshButton);
        actions.add(closeButton);
        add(actions, BorderLayout.SOUTH);

        loadAppointments();
        setSize(720, 350);
        setLocationRelativeTo(null);
    }

    private void loadAppointments() {
        String[] columns = {"Appointment ID", "Patient ID", "Patient Name", "Date", "Time", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        ArrayList<Appointment> appointments = AppointmentFileOperations.getAllAppointments();
        for (Appointment appointment : appointments) {
            if (loggedInDoctor.getUserId().equals(appointment.getDoctorId())) {
                User patient = UserFileOperations.getUserById(appointment.getPatientId());
                String patientName = patient == null ? "Unknown" : patient.getName();
                model.addRow(new Object[]{appointment.getAppointmentId(), appointment.getPatientId(),
                    patientName, appointment.getDate(), appointment.getTime(), appointment.getStatus()});
            }
        }
        appointmentTable.setModel(model);
        appointmentTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    }

    private void recordConsultation() {
        int selectedRow = appointmentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an appointment.",
                    "Record Consultation", JOptionPane.PLAIN_MESSAGE);
            return;
        }
        String appointmentId = appointmentTable.getValueAt(selectedRow, 0).toString();
        Appointment appointment = AppointmentFileOperations.getAppointmentById(appointmentId);
        if (appointment == null || appointment.getStatus() != Appointment.AppointmentStatus.CONFIRMED) {
            JOptionPane.showMessageDialog(this, "Only confirmed appointments can be completed.",
                    "Record Consultation", JOptionPane.PLAIN_MESSAGE);
            return;
        }
        new RecordPatientConsultation(loggedInDoctor, appointment).setVisible(true);
    }
}
