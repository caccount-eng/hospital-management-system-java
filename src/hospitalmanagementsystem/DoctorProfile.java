package hospitalmanagementsystem;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class DoctorProfile extends JFrame {
    private Doctor doctor;
    private JTextField txtName = new JTextField(24);
    private JTextField txtPhone = new JTextField(24);
    private JTextField txtEmail = new JTextField(24);
    private JTextField txtAddress = new JTextField(24);

    public DoctorProfile(Doctor doctor) {
        this.doctor = doctor;
        setTitle("Edit Doctor Profile");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
        txtName.setText(doctor.getName());
        txtPhone.setText(doctor.getPhoneNumber());
        txtEmail.setText(doctor.getEmail());
        txtAddress.setText(doctor.getAddress());

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 25, 20, 25));
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(6, 6, 6, 6);
        constraints.anchor = GridBagConstraints.WEST;
        addRow(form, constraints, 0, "Name", txtName);
        addRow(form, constraints, 1, "Phone Number", txtPhone);
        addRow(form, constraints, 2, "Email", txtEmail);
        addRow(form, constraints, 3, "Address", txtAddress);

        JButton saveButton = new JButton("Save Changes");
        saveButton.addActionListener(e -> saveChanges());
        JButton passwordButton = new JButton("Change Password");
        passwordButton.addActionListener(e -> changePassword());
        JPanel actions = new JPanel();
        actions.add(saveButton);
        actions.add(passwordButton);
        add(form, BorderLayout.CENTER);
        add(actions, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(null);
    }

    private void addRow(JPanel form, GridBagConstraints constraints, int row, String label, JTextField field) {
        constraints.gridx = 0;
        constraints.gridy = row;
        form.add(new JLabel(label + ":"), constraints);
        constraints.gridx = 1;
        form.add(field, constraints);
    }

    private void saveChanges() {
        String name = txtName.getText().trim();
        String phone = txtPhone.getText().trim();
        String email = txtEmail.getText().trim();
        String address = txtAddress.getText().trim();
        if (name.isEmpty() || phone.isEmpty() || email.isEmpty() || address.isEmpty() || !email.contains("@")) {
            JOptionPane.showMessageDialog(this, "Enter complete profile details and a valid email address.",
                    "Validation Error", JOptionPane.PLAIN_MESSAGE);
            return;
        }
        doctor.setName(name);
        doctor.setPhoneNumber(phone);
        doctor.setEmail(email);
        doctor.setAddress(address);
        if (UserFileOperations.updateUser(doctor.getUserId(), doctor)) {
            JOptionPane.showMessageDialog(this, "Profile updated successfully.", "Message", JOptionPane.PLAIN_MESSAGE);
        }
    }

    private void changePassword() {
        String password = JOptionPane.showInputDialog(this, "Enter new password:", "Change Password", JOptionPane.PLAIN_MESSAGE);
        if (password != null && !password.trim().isEmpty()) {
            doctor.setPassword(password.trim());
            UserFileOperations.updateUser(doctor.getUserId(), doctor);
            JOptionPane.showMessageDialog(this, "Password updated successfully.", "Message", JOptionPane.PLAIN_MESSAGE);
        }
    }
}
