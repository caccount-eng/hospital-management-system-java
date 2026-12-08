package hospitalmanagementsystem;

import java.awt.BorderLayout;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class DoctorShifts extends JFrame {
    private static final String FILE_NAME = "doctor_shifts.txt";
    private Doctor loggedInDoctor;
    private DefaultTableModel model;

    public DoctorShifts(Doctor doctor) {
        loggedInDoctor = doctor;
        setTitle("My Shifts");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JLabel title = new JLabel("My Shifts - Dr. " + doctor.getName(), SwingConstants.CENTER);
        title.setFont(new java.awt.Font("Segoe UI", 1, 20));
        title.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        model = new DefaultTableModel(
                new String[]{"Shift ID", "Department", "Date", "Start Time", "End Time"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        loadShifts();

        JButton closeButton = new JButton("Back");
        closeButton.addActionListener(e -> dispose());
        JPanel footer = new JPanel();
        footer.add(closeButton);

        add(title, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
        setSize(700, 350);
        setLocationRelativeTo(null);
    }

    private void loadShifts() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|", -1);
                if (data.length == 6 && data[1].equals(loggedInDoctor.getUserId())) {
                    model.addRow(new Object[]{data[0], data[2], data[3], data[4], data[5]});
                } else if (data.length == 5 && data[1].equals(loggedInDoctor.getUserId())) {
                    model.addRow(new Object[]{data[0], "", data[2], data[3], data[4]});
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading doctor shifts.",
                    "File Error", JOptionPane.PLAIN_MESSAGE);
        }
    }
}
