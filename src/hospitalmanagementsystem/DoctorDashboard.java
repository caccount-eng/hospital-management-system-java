package hospitalmanagementsystem;

import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class DoctorDashboard extends JFrame {
    private Doctor loggedInDoctor;

    public DoctorDashboard(Doctor doctor) {
        loggedInDoctor = doctor;
        setTitle("Doctor Dashboard");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JLabel title = new JLabel("<html>Doctor Dashboard - Dr. " + doctor.getName()
                + "<br>ID: " + doctor.getUserId() + " | Specialization: "
                + doctor.getSpecialization() + "</html>", SwingConstants.CENTER);
        title.setFont(new java.awt.Font("Segoe UI", 1, 20));
        title.setBorder(BorderFactory.createEmptyBorder(20, 20, 15, 20));

        JPanel buttons = new JPanel(new GridLayout(8, 1, 12, 12));
        buttons.setBorder(BorderFactory.createEmptyBorder(10, 70, 25, 70));
        addButton(buttons, "View Upcoming Appointments", e -> new DoctorUpcomingAppointments(loggedInDoctor).setVisible(true));
        addButton(buttons, "Record Patient Consultation", e -> new DoctorAppointments(loggedInDoctor).setVisible(true));
        addButton(buttons, "Create Medical Request", e -> new CreateMedicalRequest(loggedInDoctor).setVisible(true));
        addButton(buttons, "View Feedback", e -> new DoctorFeedback(loggedInDoctor).setVisible(true));
        addButton(buttons, "View Payments", e -> new DoctorPayments(loggedInDoctor).setVisible(true));
        addButton(buttons, "View My Shifts", e -> new DoctorShifts(loggedInDoctor).setVisible(true));
        addButton(buttons, "Edit Profile", e -> new DoctorProfile(loggedInDoctor).setVisible(true));
        addButton(buttons, "Logout", e -> {
            dispose();
            new LoginForm().setVisible(true);
        });

        add(title, java.awt.BorderLayout.NORTH);
        add(buttons, java.awt.BorderLayout.CENTER);
        pack();
        setSize(620, 620);
        setLocationRelativeTo(null);
    }

    private void addButton(JPanel panel, String text, java.awt.event.ActionListener listener) {
        JButton button = new JButton(text);
        button.addActionListener(listener);
        panel.add(button);
    }
}
