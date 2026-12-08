package hospitalmanagementsystem;

import java.awt.BorderLayout;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class DoctorUpcomingAppointments extends JFrame {
    private Doctor loggedInDoctor;
    private JTable appointmentTable = new JTable();

    public DoctorUpcomingAppointments(Doctor doctor) {
        loggedInDoctor = doctor;
        setTitle("Upcoming Appointments");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        add(new javax.swing.JLabel("Upcoming Appointments - Dr. " + doctor.getName(),
                javax.swing.SwingConstants.CENTER), BorderLayout.NORTH);
        add(new JScrollPane(appointmentTable), BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadUpcomingAppointments());
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        javax.swing.JPanel actions = new javax.swing.JPanel();
        actions.add(refreshButton);
        actions.add(closeButton);
        add(actions, BorderLayout.SOUTH);

        loadUpcomingAppointments();
        setSize(720, 350);
        setLocationRelativeTo(null);
    }

    private void loadUpcomingAppointments() {
        String[] columns = {"Appointment ID", "Patient ID", "Patient Name", "Date", "Time", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        ArrayList<Appointment> upcomingAppointments = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (Appointment appointment : AppointmentFileOperations.getAllAppointments()) {
            if (loggedInDoctor.getUserId().equals(appointment.getDoctorId())
                    && appointment.getStatus() == Appointment.AppointmentStatus.CONFIRMED
                    && !appointment.getDate().isBefore(today)) {
                upcomingAppointments.add(appointment);
            }
        }

        upcomingAppointments.sort(Comparator.comparing(Appointment::getDate)
                .thenComparing(Appointment::getTime));
        for (Appointment appointment : upcomingAppointments) {
            User patient = UserFileOperations.getUserById(appointment.getPatientId());
            String patientName = patient == null ? "Unknown" : patient.getName();
            model.addRow(new Object[]{appointment.getAppointmentId(), appointment.getPatientId(),
                patientName, appointment.getDate(), appointment.getTime(), appointment.getStatus()});
        }
        appointmentTable.setModel(model);
    }
}
