/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package hospitalmanagementsystem;

import java.io.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author csy12
 */
public class AssignDoctors extends javax.swing.JFrame {

    private static final String FILE_NAME = "doctor_assignments.txt";
    private static final String TEMP_FILE_NAME = "doctor_assignments_temp.txt";
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AssignDoctors.class.getName());

    /**
     * Creates new form AssignDoctors
     */
    public AssignDoctors() {
        initComponents();
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        // Load data into the form
        setupTables();
        loadDoctors("");
        loadManagers();
        loadAssignments();

    }

    // Create the tables and set their column names
    private void setupTables() {
        String[] doctorColumns = {"Doctor ID", "Doctor Name", "Specialization", "Department", "Availability"};

        DefaultTableModel doctorModel = new DefaultTableModel(doctorColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblDoctors.setModel(doctorModel);
        tblDoctors.setRowHeight(25);
        tblDoctors.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        String[] assignmentColumns = {"Doctor ID", "Doctor Name", "Manager ID", "Manager Name", "Department"};

        DefaultTableModel assignmentModel = new DefaultTableModel(assignmentColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblAssignments.setModel(assignmentModel);
        tblAssignments.setRowHeight(25);
        tblAssignments.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    }
// Load all doctors into the doctor table

    private void loadDoctors(String searchText) {
        DefaultTableModel model = (DefaultTableModel) tblDoctors.getModel();
        // Clear existing rows
        model.setRowCount(0);
// Get all users from the file
        ArrayList<User> users = UserFileOperations.getAllUsers();
        String search = searchText.toLowerCase();

        for (User user : users) {
            if (user instanceof Doctor) {
                Doctor doctor = (Doctor) user;

                boolean match = doctor.getUserId().toLowerCase().contains(search)
                        || doctor.getName().toLowerCase().contains(search);

                if (match) {
                    String availability;

                    if (doctor.isAvailable()) {
                        availability = "Available";
                    } else {
                        availability = "Not Available";
                    }

                    Object[] row = {
                        doctor.getUserId(),
                        doctor.getName(),
                        doctor.getSpecialization(),
                        doctor.getDepartmentId(),
                        availability
                    };
// Add the doctor into the table
                    model.addRow(row);
                }
            }
        }
    }
// Load all medical managers into the combo box

    private void loadManagers() {
        // Remove old items first
        cmbManagers.removeAllItems();

        ArrayList<User> users = UserFileOperations.getAllUsers();

        for (User user : users) {
            // Only display medical managers
            if (user instanceof MedicalManager) {
                MedicalManager manager = (MedicalManager) user;

                String managerDetails = manager.getUserId() + " - "
                        + manager.getName() + " - "
                        + manager.getDepartmentName();

                cmbManagers.addItem(managerDetails);
            }
        }
    }
// Display all saved doctor assignments

    private void loadAssignments() {
        DefaultTableModel model = (DefaultTableModel) tblAssignments.getModel();
        model.setRowCount(0);
// Read all assignments from the file
        ArrayList<String[]> assignments = getAllAssignments();

        for (String[] assignment : assignments) {
            String doctorId = assignment[0];
            String managerId = assignment[1];

            User doctorUser = UserFileOperations.getUserById(doctorId);
            User managerUser = UserFileOperations.getUserById(managerId);

            if (doctorUser instanceof Doctor && managerUser instanceof MedicalManager) {
                Doctor doctor = (Doctor) doctorUser;
                MedicalManager manager = (MedicalManager) managerUser;

                Object[] row = {
                    doctor.getUserId(),
                    doctor.getName(),
                    manager.getUserId(),
                    manager.getName(),
                    manager.getDepartmentName()
                };
// Display each assignment
                model.addRow(row);
            }
        }
    }
// Save a doctor assignment into the text file

    private boolean addAssignment(String doctorId, String managerId) {
        if (doctorHasAssignment(doctorId)) {
            JOptionPane.showMessageDialog(this,
                    "This doctor is already assigned to a manager.",
                    "Assignment Error",
                    JOptionPane.PLAIN_MESSAGE);
            return false;
        }

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true));

            bw.write(doctorId + "|" + managerId);
            bw.newLine();
            bw.close();

            return true;

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Error saving doctor assignment.",
                    "File Error",
                    JOptionPane.PLAIN_MESSAGE);
            return false;
        }
    }

    private ArrayList<String[]> getAllAssignments() {
        ArrayList<String[]> assignments = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this,
                        "Unable to create assignment file.",
                        "File Error",
                        JOptionPane.PLAIN_MESSAGE);
            }

            return assignments;
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    String[] data = line.split("\\|");

                    if (data.length >= 2) {
                        assignments.add(data);
                    }
                }
            }

            br.close();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Error reading doctor assignments.",
                    "File Error",
                    JOptionPane.PLAIN_MESSAGE);
        }

        return assignments;
    }
// Check whether a doctor is already assigned

    private boolean doctorHasAssignment(String doctorId) {
        ArrayList<String[]> assignments = getAllAssignments();

        for (String[] assignment : assignments) {
            if (assignment[0].equals(doctorId)) {
                return true;
            }
        }

        return false;
    }
// Remove a doctor's assignment from the file

    private boolean removeAssignment(String doctorId) {
        File originalFile = new File(FILE_NAME);
        File tempFile = new File(TEMP_FILE_NAME);

        if (!originalFile.exists()) {
            return false;
        }

        boolean found = false;

        try {
            BufferedReader br = new BufferedReader(new FileReader(originalFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));
            String line;
// Copy all records except the selected doctor
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");

                if (data.length >= 2 && data[0].equals(doctorId)) {
                    found = true;
                } else {
                    bw.write(line);
                    bw.newLine();
                }
            }

            br.close();
            bw.close();
// Replace the old file with the updated file
            if (found) {
                if (originalFile.delete()) {
                    tempFile.renameTo(originalFile);
                    return true;
                }
            } else {
                tempFile.delete();
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Error removing doctor assignment.",
                    "File Error",
                    JOptionPane.PLAIN_MESSAGE);
        }

        return false;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblAssignDoctors = new javax.swing.JLabel();
        lblSearchDoctor = new javax.swing.JLabel();
        txtSearchDoctor = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        btnShowAll = new javax.swing.JButton();
        lblAvailableDoctors = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDoctors = new javax.swing.JTable();
        lblSelectMedicalManager = new javax.swing.JLabel();
        cmbManagers = new javax.swing.JComboBox<>();
        btnAssign = new javax.swing.JButton();
        lblCurrentDoctorAssignments = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblAssignments = new javax.swing.JTable();
        btnRemoveAssignment = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblAssignDoctors.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblAssignDoctors.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAssignDoctors.setText("Assign Doctors");
        lblAssignDoctors.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        lblSearchDoctor.setText("Search Doctor:");

        btnSearch.setText("Search");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        btnShowAll.setText("Show All");
        btnShowAll.addActionListener(this::btnShowAllActionPerformed);

        lblAvailableDoctors.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblAvailableDoctors.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAvailableDoctors.setText("Available Doctors");

        tblDoctors.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblDoctors);

        lblSelectMedicalManager.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblSelectMedicalManager.setText("Select Medical Manager:");

        cmbManagers.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnAssign.setText("Assign Doctor to Manager");
        btnAssign.addActionListener(this::btnAssignActionPerformed);

        lblCurrentDoctorAssignments.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCurrentDoctorAssignments.setText("Current Doctor Assignments");

        tblAssignments.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblAssignments);

        btnRemoveAssignment.setText("Remove Assignment");
        btnRemoveAssignment.addActionListener(this::btnRemoveAssignmentActionPerformed);

        btnBack.setText("Back");
        btnBack.addActionListener(this::btnBackActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(148, 148, 148)
                        .addComponent(lblAssignDoctors, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(184, 184, 184)
                        .addComponent(lblAvailableDoctors))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblSearchDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtSearchDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnSearch)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnShowAll))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(102, 102, 102)
                                .addComponent(lblCurrentDoctorAssignments))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(btnRemoveAssignment)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(lblSelectMedicalManager, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(cmbManagers, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addContainerGap(71, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 401, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(184, 184, 184)
                .addComponent(btnAssign)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblAssignDoctors)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSearchDoctor)
                    .addComponent(txtSearchDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch)
                    .addComponent(btnShowAll))
                .addGap(18, 18, 18)
                .addComponent(lblAvailableDoctors)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblSelectMedicalManager, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbManagers))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnAssign)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblCurrentDoctorAssignments)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRemoveAssignment)
                    .addComponent(btnBack))
                .addContainerGap(51, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
// Search for a doctor
    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        // TODO add your handling code here:
        String searchText = txtSearchDoctor.getText().trim();
// Get the search text
        if (searchText.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a Doctor ID or doctor name.",
                    "Search Doctor",
                    JOptionPane.PLAIN_MESSAGE);
            return;
        }

        loadDoctors(searchText);

        DefaultTableModel model = (DefaultTableModel) tblDoctors.getModel();

        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Doctor not found.",
                    "Search Result",
                    JOptionPane.PLAIN_MESSAGE);
        }
    }//GEN-LAST:event_btnSearchActionPerformed
// Display all doctors
    private void btnShowAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnShowAllActionPerformed
        // TODO add your handling code here:
        txtSearchDoctor.setText("");
        loadDoctors("");
    }//GEN-LAST:event_btnShowAllActionPerformed
// Assign the selected doctor to a medical manager
    private void btnAssignActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAssignActionPerformed
        // TODO add your handling code here:
        int selectedRow = tblDoctors.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a doctor from the table.",
                    "Assign Doctor",
                    JOptionPane.PLAIN_MESSAGE);
            return;
        }

        if (cmbManagers.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this,
                    "No Medical Manager is available.",
                    "Assign Doctor",
                    JOptionPane.PLAIN_MESSAGE);
            return;
        }
// Get doctor and manager details from selected rows
        String doctorId = tblDoctors.getValueAt(selectedRow, 0).toString();
        String doctorName = tblDoctors.getValueAt(selectedRow, 1).toString();
        String managerDetails = cmbManagers.getSelectedItem().toString();

        String[] managerData = managerDetails.split(" - ");
        String managerId = managerData[0];

        User managerUser = UserFileOperations.getUserById(managerId);

        if (!(managerUser instanceof MedicalManager)) {
            JOptionPane.showMessageDialog(this,
                    "Invalid Medical Manager selected.",
                    "Assignment Error",
                    JOptionPane.PLAIN_MESSAGE);
            return;
        }

        MedicalManager manager = (MedicalManager) managerUser;

        int answer = JOptionPane.showConfirmDialog(this,
                "Assign " + doctorName + " to " + manager.getName() + "?",
                "Confirm Assignment",
                JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (answer == JOptionPane.YES_OPTION) {
            if (addAssignment(doctorId, managerId)) {
                JOptionPane.showMessageDialog(this, "Doctor assigned successfully.", "Message", JOptionPane.PLAIN_MESSAGE);
                loadAssignments();
            }
        }
    }//GEN-LAST:event_btnAssignActionPerformed
// Remove the selected assignment
    private void btnRemoveAssignmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoveAssignmentActionPerformed
        // TODO add your handling code here:
        int selectedRow = tblAssignments.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select an assignment.",
                    "Remove Assignment",
                    JOptionPane.PLAIN_MESSAGE);
            return;
        }

        String doctorId = tblAssignments.getValueAt(selectedRow, 0).toString();
        String doctorName = tblAssignments.getValueAt(selectedRow, 1).toString();

        int answer = JOptionPane.showConfirmDialog(this,
                "Remove the assignment for " + doctorName + "?",
                "Confirm Removal",
                JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (answer == JOptionPane.YES_OPTION) {
            if (removeAssignment(doctorId)) {
                JOptionPane.showMessageDialog(this, "Assignment removed successfully.", "Message", JOptionPane.PLAIN_MESSAGE);
                loadAssignments();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Unable to remove assignment.",
                        "Remove Error",
                        JOptionPane.PLAIN_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnRemoveAssignmentActionPerformed


    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new AssignDoctors().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAssign;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnRemoveAssignment;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnShowAll;
    private javax.swing.JComboBox<String> cmbManagers;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblAssignDoctors;
    private javax.swing.JLabel lblAvailableDoctors;
    private javax.swing.JLabel lblCurrentDoctorAssignments;
    private javax.swing.JLabel lblSearchDoctor;
    private javax.swing.JLabel lblSelectMedicalManager;
    private javax.swing.JTable tblAssignments;
    private javax.swing.JTable tblDoctors;
    private javax.swing.JTextField txtSearchDoctor;
    // End of variables declaration//GEN-END:variables
}
