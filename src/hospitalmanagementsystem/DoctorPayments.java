package hospitalmanagementsystem;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class DoctorPayments extends JFrame {
    private Doctor loggedInDoctor;
    private JTable paymentTable = new JTable();

    public DoctorPayments(Doctor doctor) {
        loggedInDoctor = doctor;
        setTitle("Appointment Payments");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        add(new javax.swing.JLabel("Appointment Payments - Dr. " + doctor.getName(),
                javax.swing.SwingConstants.CENTER), BorderLayout.NORTH);
        add(new JScrollPane(paymentTable), BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadPayments());
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        javax.swing.JPanel actions = new javax.swing.JPanel();
        actions.add(refreshButton);
        actions.add(closeButton);
        add(actions, BorderLayout.SOUTH);

        loadPayments();
        setSize(780, 350);
        setLocationRelativeTo(null);
    }

    private void loadPayments() {
        String[] columns = {"Billing ID", "Appointment ID", "Patient ID", "Patient Name",
            "Amount", "Payment Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Billing billing : BillingFileOperations.getAllBilling()) {
            Appointment appointment = AppointmentFileOperations.getAppointmentById(
                    billing.getAppointmentId());
            if (appointment == null
                    || !loggedInDoctor.getUserId().equals(appointment.getDoctorId())) {
                continue;
            }

            User patient = UserFileOperations.getUserById(billing.getPatientId());
            String patientName = patient == null ? "Unknown" : patient.getName();
            model.addRow(new Object[]{billing.getBillingId(), billing.getAppointmentId(),
                billing.getPatientId(), patientName,
                String.format("%.2f", billing.getTotalAmount()), billing.getPaymentStatus()});
        }
        paymentTable.setModel(model);
    }
}
