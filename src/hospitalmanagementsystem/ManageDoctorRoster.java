/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package hospitalmanagementsystem;

import java.io.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author CLIVE
 */
public class ManageDoctorRoster extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ManageDoctorRoster.class.getName());
    private DefaultTableModel model = new DefaultTableModel();
    private String columnName[] = {"Shift ID", "Doctor ID", "Department ID", "Date", "Start Time", "End Time"};
    private MedicalManager loggedInManager;
    /**
     * Creates new form ManageDoctorRoster
     */
    public ManageDoctorRoster() {
        model.setColumnIdentifiers(columnName);
        loadShifts();
        initComponents();
        jTable1.setDefaultEditor(Object.class, null);
        loadDepartments();
        shift_idTf.setText(generateShiftID());
    }
    
    public ManageDoctorRoster(MedicalManager manager) {
        this();
        this.loggedInManager = manager;
        
        loadDoctors();
    }
    
    private String generateShiftID() {
        int startNumber = 0;

        for (int i = 0; i < model.getRowCount(); i++) {

            String shiftID = String.valueOf(model.getValueAt(i, 0));

            if (shiftID.startsWith("SHF")) {

                try {
                    int number = Integer.parseInt(shiftID.substring(3));

                    if (number > startNumber) {
                        startNumber = number;
                    }

                } catch (NumberFormatException e) {

                }
            }
        }

        startNumber++;

        return String.format("SHF%03d", startNumber);
    }
    
    private void loadDepartments() {

        try {
            FileReader fr = new FileReader("departments.txt");
            BufferedReader br = new BufferedReader(fr);

            String line = null;

            while ((line = br.readLine()) != null) {

                String data[] = line.split("\\|");

                if (data.length >= 5) {

                    String departmentID = data[0];
                    String status = data[4];

                    if (status.equals("Active")) {
                        department_idCb.addItem(departmentID);
                    }
                }
            }

            br.close();
            fr.close();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error loading departments.");
        }
    }

    private void loadDoctors() {

        if (loggedInManager == null) {
            return;
        }

        try {
            FileReader fr = new FileReader("doctor_assignments.txt");
            BufferedReader br = new BufferedReader(fr);

            String line = null;

            while ((line = br.readLine()) != null) {

                String data[] = line.split("\\|");

                if (data.length >= 2) {

                    String doctorID = data[0];
                    String managerID = data[1];

                    if (managerID.equals(loggedInManager.getManagerId())) {
                        doctor_idCb.addItem(doctorID);
                    }
                }
            }

            br.close();
            fr.close();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error loading doctors.");
        }
    }
    
    private void loadShifts() {

        File file = new File("doctor_shifts.txt");

        if (!file.exists()) {
            return;
        }

        try {
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String line = null;

            while ((line = br.readLine()) != null) {

                String data[] = line.split("\\|");

                if (data.length == 6) {
                    model.addRow(data);
                }
            }

            br.close();
            fr.close();

        } catch (IOException e) {
            
        }
    }
    
    private void saveToFile() {

        try {
            FileWriter fw = new FileWriter("doctor_shifts.txt");
            BufferedWriter bw = new BufferedWriter(fw);

            for (int i = 0; i < model.getRowCount(); i++) {

                bw.write(model.getValueAt(i, 0).toString() + "|" +
                         model.getValueAt(i, 1).toString() + "|" +
                         model.getValueAt(i, 2).toString() + "|" +
                         model.getValueAt(i, 3).toString() + "|" +
                         model.getValueAt(i, 4).toString() + "|" +
                         model.getValueAt(i, 5).toString()+ "\n" );
            }

            bw.close();
            fw.close();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving doctor shifts.");
        }
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSpinner1 = new javax.swing.JSpinner();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        deleteBtn = new javax.swing.JButton();
        backBtn = new javax.swing.JButton();
        addBtn = new javax.swing.JButton();
        updateBtn = new javax.swing.JButton();
        dayCb = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        start_timeCb = new javax.swing.JComboBox<>();
        end_timeCb = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        monthCb = new javax.swing.JComboBox<>();
        yearCb = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        shift_idTf = new javax.swing.JTextField();
        doctor_idCb = new javax.swing.JComboBox<>();
        department_idCb = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setText("Manage Doctor Roster");

        jLabel2.setText("Doctor ID");

        jLabel3.setText("Department");

        jLabel4.setText("Day");

        jLabel5.setText("Start Time");

        deleteBtn.setText("Delete");
        deleteBtn.addActionListener(this::deleteBtnActionPerformed);

        backBtn.setText("Back");
        backBtn.addActionListener(this::backBtnActionPerformed);

        addBtn.setText("Add");
        addBtn.addActionListener(this::addBtnActionPerformed);

        updateBtn.setText("Update");
        updateBtn.addActionListener(this::updateBtnActionPerformed);

        dayCb.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31" }));
        dayCb.addActionListener(this::dayCbActionPerformed);

        jLabel6.setText("End Time");

        start_timeCb.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "00:00", "01:00", "02:00", "03:00", "04:00", "05:00", "06:00", "07:00", "08:00", "09:00", "10:00", "11:00", "12:00", "13:00", "14:00", "15:00", "16:00", "17:00", "18:00", "19:00", "20:00", "21:00", "22:00", "23:00" }));

        end_timeCb.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "00:00", "01:00", "02:00", "03:00", "04:00", "05:00", "06:00", "07:00", "08:00", "09:00", "10:00", "11:00", "12:00", "13:00", "14:00", "15:00", "16:00", "17:00", "18:00", "19:00", "20:00", "21:00", "22:00", "23:00" }));

        jTable1.setModel(model);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        monthCb.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12" }));

        yearCb.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2026", "2027", "2028", "2029", "2030" }));

        jLabel7.setText("Month");

        jLabel8.setText("Year");

        jLabel9.setText("Shift ID");

        shift_idTf.setEditable(false);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(127, 127, 127)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 287, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(dayCb, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(yearCb, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(18, 18, 18)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(monthCb, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(start_timeCb, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(end_timeCb, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(addBtn)
                                    .addGap(18, 18, 18)
                                    .addComponent(updateBtn)
                                    .addGap(18, 18, 18)
                                    .addComponent(deleteBtn)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(department_idCb, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(132, 132, 132)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(doctor_idCb, javax.swing.GroupLayout.Alignment.LEADING, 0, 184, Short.MAX_VALUE)
                            .addComponent(shift_idTf, javax.swing.GroupLayout.Alignment.LEADING)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 474, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(backBtn))))
                .addContainerGap(38, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(shift_idTf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(doctor_idCb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(department_idCb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(dayCb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(9, 9, 9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(monthCb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(yearCb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(start_timeCb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(9, 9, 9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(end_timeCb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(addBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(updateBtn)
                        .addComponent(deleteBtn)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(backBtn)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void dayCbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dayCbActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_dayCbActionPerformed

    private void addBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBtnActionPerformed
        //String shiftID = shift_idTf.getText(); cannot be like this because when select table shiftid will swap to it
        String shiftID = generateShiftID();
        
        if (doctor_idCb.getSelectedItem() == null || department_idCb.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(null, "Please select a doctor and department.");
            return;
        }
        
        String doctorID = doctor_idCb.getSelectedItem().toString();
        String departmentID = department_idCb.getSelectedItem().toString();

        String day = dayCb.getSelectedItem().toString();
        String month = monthCb.getSelectedItem().toString();
        String year = yearCb.getSelectedItem().toString();

        String shiftDate = year + "-" + month + "-" + day;

        String startTime = start_timeCb.getSelectedItem().toString();
        String endTime = end_timeCb.getSelectedItem().toString();

        if (start_timeCb.getSelectedIndex() >= end_timeCb.getSelectedIndex()) {
            JOptionPane.showMessageDialog(null, "End time must be later than start time.");
            return;
        }
        
        DoctorShift shift = new DoctorShift(shiftID, doctorID, departmentID, shiftDate, startTime, endTime);

        try {
            FileWriter fw = new FileWriter("doctor_shifts.txt", true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(shift.getShiftId() + "|" + shift.getDoctorId() + "|" + shift.getDepartmentId() + "|" 
                    + shift.getShiftDate() + "|" + shift.getStartTime() + "|" + shift.getEndTime()+ "\n" );

            bw.close();
            fw.close();

            model.addRow(new Object[]{shift.getShiftId(), shift.getDoctorId(), shift.getDepartmentId(), shift.getShiftDate(), shift.getStartTime(), shift.getEndTime()});

            shift_idTf.setText(generateShiftID());

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving doctor shift.");
        }
    }//GEN-LAST:event_addBtnActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        int row = jTable1.getSelectedRow();

        if (row != -1) {

            shift_idTf.setText(model.getValueAt(row, 0).toString());

            doctor_idCb.setSelectedItem(model.getValueAt(row, 1).toString());

            department_idCb.setSelectedItem(model.getValueAt(row, 2).toString());

            String date = model.getValueAt(row, 3).toString();
            String dateParts[] = date.split("-");

            if (dateParts.length == 3) {
                yearCb.setSelectedItem(dateParts[0]);
                monthCb.setSelectedItem(dateParts[1]);
                dayCb.setSelectedItem(dateParts[2]);
            }

            start_timeCb.setSelectedItem(model.getValueAt(row, 4).toString());

            end_timeCb.setSelectedItem(model.getValueAt(row, 5).toString());
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        int row = jTable1.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Please select a shift to update.");
            return;
        }

        if (doctor_idCb.getSelectedItem() == null || department_idCb.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(null, "Please select a doctor and department.");
            return;
        }
        
        String shiftID = shift_idTf.getText();
        String doctorID = doctor_idCb.getSelectedItem().toString();
        String departmentID = department_idCb.getSelectedItem().toString();

        String day = dayCb.getSelectedItem().toString();
        String month = monthCb.getSelectedItem().toString();
        String year = yearCb.getSelectedItem().toString();

        String shiftDate = year + "-" + month + "-" + day;

        String startTime = start_timeCb.getSelectedItem().toString();
        String endTime = end_timeCb.getSelectedItem().toString();

        if (start_timeCb.getSelectedIndex() >= end_timeCb.getSelectedIndex()) {
            JOptionPane.showMessageDialog(null, "End time must be later than start time.");
            return;
        }

        DoctorShift shift = new DoctorShift(shiftID, doctorID, departmentID, shiftDate, startTime, endTime);

        model.setValueAt(shift.getShiftId(), row, 0);
        model.setValueAt(shift.getDoctorId(), row, 1);
        model.setValueAt(shift.getDepartmentId(), row, 2);
        model.setValueAt(shift.getShiftDate(), row, 3);
        model.setValueAt(shift.getStartTime(), row, 4);
        model.setValueAt(shift.getEndTime(), row, 5);

        saveToFile();

        JOptionPane.showMessageDialog(null, "Doctor shift updated successfully.");

        jTable1.clearSelection();
        shift_idTf.setText(generateShiftID());
    }//GEN-LAST:event_updateBtnActionPerformed

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        int row = jTable1.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Please select a shift to delete.");
            return;
        }

        model.removeRow(row);
        saveToFile();

        JOptionPane.showMessageDialog(null, "Doctor shift deleted successfully.");

        jTable1.clearSelection();
        shift_idTf.setText(generateShiftID());
    }//GEN-LAST:event_deleteBtnActionPerformed

    private void backBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backBtnActionPerformed
        MedicalManagerDashboard dashboard = new MedicalManagerDashboard(loggedInManager);

        dashboard.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_backBtnActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new ManageDoctorRoster().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addBtn;
    private javax.swing.JButton backBtn;
    private javax.swing.JComboBox<String> dayCb;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JComboBox<String> department_idCb;
    private javax.swing.JComboBox<String> doctor_idCb;
    private javax.swing.JComboBox<String> end_timeCb;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSpinner jSpinner1;
    private javax.swing.JTable jTable1;
    private javax.swing.JComboBox<String> monthCb;
    private javax.swing.JTextField shift_idTf;
    private javax.swing.JComboBox<String> start_timeCb;
    private javax.swing.JButton updateBtn;
    private javax.swing.JComboBox<String> yearCb;
    // End of variables declaration//GEN-END:variables
}
