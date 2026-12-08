package hospitalmanagementsystem;

import java.awt.BorderLayout;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableModel;

public class DoctorFeedback extends JFrame {
    private Doctor loggedInDoctor;
    private JTable feedbackTable = new JTable();
    private ArrayList<Feedback> feedbackList = new ArrayList<>();

    public DoctorFeedback(Doctor doctor) {
        loggedInDoctor = doctor;
        setTitle("Doctor Feedback");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        add(new javax.swing.JLabel("Patient Feedback - Dr. " + doctor.getName(),
                javax.swing.SwingConstants.CENTER), BorderLayout.NORTH);
        add(new JScrollPane(feedbackTable), BorderLayout.CENTER);

        JButton viewDetailsButton = new JButton("View Details");
        viewDetailsButton.addActionListener(e -> viewFeedbackDetails());
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadFeedback());
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        javax.swing.JPanel actions = new javax.swing.JPanel();
        actions.add(viewDetailsButton);
        actions.add(refreshButton);
        actions.add(closeButton);
        add(actions, BorderLayout.SOUTH);

        feedbackTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    viewFeedbackDetails();
                }
            }
        });
        loadFeedback();
        setSize(720, 350);
        setLocationRelativeTo(null);
    }

    private void loadFeedback() {
        String[] columns = {"Feedback ID", "Patient ID", "Patient Name", "Rating", "Comment"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        feedbackList = FeedbackFileOperations.getFeedbackByDoctorId(loggedInDoctor.getUserId());
        for (Feedback feedback : feedbackList) {
            User patient = UserFileOperations.getUserById(feedback.getPatientId());
            String patientName = patient == null ? "Unknown" : patient.getName();
            model.addRow(new Object[]{feedback.getFeedbackId(), feedback.getPatientId(),
                patientName, feedback.getRating(), feedback.getComment()});
        }
        feedbackTable.setModel(model);
    }

    private void viewFeedbackDetails() {
        int selectedRow = feedbackTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select feedback first.",
                    "View Feedback", JOptionPane.PLAIN_MESSAGE);
            return;
        }

        Feedback feedback = feedbackList.get(selectedRow);
        User patient = UserFileOperations.getUserById(feedback.getPatientId());
        String patientName = patient == null ? "Unknown" : patient.getName();
        JTextArea details = new JTextArea("Feedback ID: " + feedback.getFeedbackId()
                + "\nPatient: " + patientName + " (" + feedback.getPatientId() + ")"
                + "\nRating: " + feedback.getRating() + " / 5"
                + "\n\nComment:\n" + feedback.getComment());
        details.setEditable(false);
        details.setLineWrap(true);
        details.setWrapStyleWord(true);
        details.setCaretPosition(0);
        JOptionPane.showMessageDialog(this, new JScrollPane(details),
                "Feedback Details", JOptionPane.PLAIN_MESSAGE);
    }
}
