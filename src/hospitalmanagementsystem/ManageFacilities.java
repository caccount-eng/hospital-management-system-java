/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package hospitalmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author csy12
 */
public class ManageFacilities extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ManageFacilities.class.getName());
    private String facilityType;

    // Used when running this form directly public ManageFacilities() 
    public ManageFacilities() {
        this("Consultation Room");//default constructor
        /**
         * Creates new form ManageFacilities
         */
    }

    public ManageFacilities(String facilityType) {
        initComponents();
        this.facilityType = facilityType;
        lblSelectedType.setText(facilityType);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setupTable();
        loadFacilities("");
    }

// Set table columns 
    private void setupTable() {
        String[] columns = {"Facility ID", "Facility Name", "Location", "Capacity", "Occupancy", "Availability"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblFacilities.setModel(model);
        tblFacilities.setRowHeight(25);
        tblFacilities.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    }

// Load facilities based on selected type
    private void loadFacilities(String searchText) {
        DefaultTableModel model = (DefaultTableModel) tblFacilities.getModel();
        model.setRowCount(0);
        ArrayList<HospitalFacility> facilities = FacilityFileOperations.getAllFacilities();
        String search = searchText.toLowerCase();

        for (HospitalFacility facility : facilities) {
            boolean correctType = facility.getType().equalsIgnoreCase(facilityType);
            boolean match = facility.getFacilityId().toLowerCase().contains(search)
                    || facility.getFacilityName().toLowerCase().contains(search)
                    || facility.getLocation().toLowerCase().contains(search);

            if (correctType && match) {
                String status = facility.isAvailable() ? "Available" : "Not Available";
                Object[] row = {facility.getFacilityId(), facility.getFacilityName(),
                    facility.getLocation(), facility.getCapacity(),
                    facility.getOccupancy(), status};
                model.addRow(row);
            }
        }
    }

// Ask for the common facility information
    private String[] getCommonDetails(HospitalFacility facility) {
        String oldId = "";
        String oldName = "";
        String oldLocation = "";
        String oldCapacity = "";
        String oldOccupancy = "";
        String oldAvailable = "true";

        if (facility != null) {
            oldId = facility.getFacilityId();
            oldName = facility.getFacilityName();
            oldLocation = facility.getLocation();
            oldCapacity = String.valueOf(facility.getCapacity());
            oldOccupancy = String.valueOf(facility.getOccupancy());
            oldAvailable = String.valueOf(facility.isAvailable());
        }

        String id = oldId;
        // Keep the ID unchanged when editing an existing facility.
        if (facility == null) {
            id = (String) JOptionPane.showInputDialog(this, "Enter Facility ID (CR for consultation rooms, W for wards, L for laboratories, IR for imaging rooms):", "Input", JOptionPane.PLAIN_MESSAGE, null, null, oldId);
            if (id == null) {
                return null;
            }
        }

        String name = (String) JOptionPane.showInputDialog(this, "Enter Facility Name:", "Input", JOptionPane.PLAIN_MESSAGE, null, null, oldName);
        if (name == null) {
            return null;
        }

        String location = (String) JOptionPane.showInputDialog(this, "Enter Location:", "Input", JOptionPane.PLAIN_MESSAGE, null, null, oldLocation);
        if (location == null) {
            return null;
        }

        String capacity = (String) JOptionPane.showInputDialog(this, "Enter Capacity:", "Input", JOptionPane.PLAIN_MESSAGE, null, null, oldCapacity);
        if (capacity == null) {
            return null;
        }

        String occupancy = (String) JOptionPane.showInputDialog(this, "Enter Occupancy:", "Input", JOptionPane.PLAIN_MESSAGE, null, null, oldOccupancy);
        if (occupancy == null) {
            return null;
        }

        // Let the user select true or false from a dropdown.
        String[] availabilityOptions = {"true", "false"};
        String available = (String) JOptionPane.showInputDialog(this,
                "Is Available?", "Facility Availability",
                JOptionPane.PLAIN_MESSAGE, null, availabilityOptions, oldAvailable);
        if (available == null) {
            return null;
        }

        String[] details = {id.trim(), name.trim(), location.trim(), capacity.trim(), occupancy.trim(), available.trim()};
        if (!validateDetails(details)) {
            return null;
        }
        return details;
    }

    // Validate the input before creating an object or changing its fields.
    private boolean validateDetails(String[] details) {
        for (String value : details) {
            if (value.isEmpty() || value.contains("|") || value.contains("\n") || value.contains("\r")) {
                JOptionPane.showMessageDialog(this, "Fill in all fields. Do not use | or line breaks.", "Message", JOptionPane.PLAIN_MESSAGE);
                return false;
            }
        }
        String prefix = "CR";
        if (facilityType.equals("Ward")) {
            prefix = "W";
        } else if (facilityType.equals("Laboratory")) {
            prefix = "L";
        } else if (facilityType.equals("Imaging Room")) {
            prefix = "IR";
        }
        if (!details[0].matches(prefix + "[0-9]+")) {
            JOptionPane.showMessageDialog(this, "Facility ID must start with " + prefix + " followed by numbers.", "Message", JOptionPane.PLAIN_MESSAGE);
            return false;
        }
        try {
            int capacity = Integer.parseInt(details[3]);
            int occupancy = Integer.parseInt(details[4]);
            if (capacity <= 0 || occupancy < 0 || occupancy > capacity) {
                JOptionPane.showMessageDialog(this, "Capacity must be greater than zero. Occupancy must be between zero and capacity.", "Message", JOptionPane.PLAIN_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Capacity and occupancy must be whole numbers.", "Message", JOptionPane.PLAIN_MESSAGE);
            return false;
        }
        if (!details[5].equalsIgnoreCase("true") && !details[5].equalsIgnoreCase("false")) {
            JOptionPane.showMessageDialog(this, "Availability must be true or false.", "Message", JOptionPane.PLAIN_MESSAGE);
            return false;
        }
        return true;
    }

    private HospitalFacility createFacility(String[] details) {
        String id = details[0];
        String name = details[1];
        String location = details[2];
        int capacity = Integer.parseInt(details[3]);
        int occupancy = Integer.parseInt(details[4]);
        boolean available = Boolean.parseBoolean(details[5]);

        if (facilityType.equals("Consultation Room")) {
            return new ConsultationRoom(id, name, location, capacity, occupancy, available,
                    "Unassigned", "General", "None", "01-01-2026");
        } else if (facilityType.equals("Ward")) {
            return new Ward(id, name, location, capacity, occupancy, available,
                    "General", capacity, "Normal", occupancy, "01-01-2026");
        } else if (facilityType.equals("Laboratory")) {
            return new Laboratory(id, name, location, capacity, occupancy, available,
                    "General", 1, "Unassigned", "Good", "01-01-2026");
        } else if (facilityType.equals("Imaging Room")) {
            return new ImagingRoom(id, name, location, capacity, occupancy, available,
                    "General", "Model X", "Unassigned", "Good", "01-01-2026");
        }
        return null;
    }

    // Create the correct facility subclass
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        lblTitle = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        lblSearchFacility = new javax.swing.JLabel();
        btnSearch = new javax.swing.JButton();
        btnShowAll = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblFacilities = new javax.swing.JTable();
        btnAdd = new javax.swing.JButton();
        lblSelectedType = new javax.swing.JLabel();
        lblFacilityType = new javax.swing.JLabel();
        txtSearchFacility = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnUpdate.setText("Update Facility");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);

        btnDelete.setText("Delete Facility");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("Manage Facilities");
        lblTitle.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        btnBack.setText("Back");
        btnBack.addActionListener(this::btnBackActionPerformed);

        lblSearchFacility.setText("Search Facility:");

        btnSearch.setText("Search");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        btnShowAll.setText("Show All");
        btnShowAll.addActionListener(this::btnShowAllActionPerformed);

        tblFacilities.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblFacilities);

        btnAdd.setText("Add Facility");
        btnAdd.addActionListener(this::btnAddActionPerformed);

        lblSelectedType.setText("Consultation Room");

        lblFacilityType.setText("Facility Type:");

        txtSearchFacility.addActionListener(this::txtSearchFacilityActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(168, 168, 168)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFacilityType, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSearchFacility, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtSearchFacility, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(40, 40, 40)
                        .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(78, 78, 78)
                        .addComponent(btnShowAll, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblSelectedType, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(251, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(370, 370, 370))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addComponent(btnAdd)
                        .addGap(136, 136, 136)
                        .addComponent(btnUpdate)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnDelete)
                        .addGap(144, 144, 144)
                        .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 846, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(lblTitle)
                .addGap(43, 43, 43)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSelectedType)
                    .addComponent(lblFacilityType))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSearchFacility)
                    .addComponent(btnSearch)
                    .addComponent(btnShowAll)
                    .addComponent(txtSearchFacility, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnBack))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnAdd)
                        .addComponent(btnUpdate)))
                .addContainerGap(87, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        // TODO add your handling code here:
        String searchText = txtSearchFacility.getText().trim();

        if (searchText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a search term.",
                    "Empty Search", JOptionPane.PLAIN_MESSAGE);
            return;
        }

        loadFacilities(searchText);
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnShowAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnShowAllActionPerformed
        // TODO add your handling code here:
        txtSearchFacility.setText("");
        loadFacilities("");
    }//GEN-LAST:event_btnShowAllActionPerformed

    private void txtSearchFacilityActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchFacilityActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchFacilityActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        // TODO add your handling code here:
        String[] details = getCommonDetails(null);

        if (details == null) {
            return;
        }

        try {
            String facilityId = details[0];

            if (facilityId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Facility ID cannot be empty.",
                        "Validation Error", JOptionPane.PLAIN_MESSAGE);
                return;
            }

            if (FacilityFileOperations.facilityExists(facilityId)) {
                JOptionPane.showMessageDialog(this, "Facility ID already exists.",
                        "Duplicate ID", JOptionPane.PLAIN_MESSAGE);
                return;
            }

            HospitalFacility newFacility = createFacility(details);

            if (newFacility != null) {
                boolean success = FacilityFileOperations.addFacility(newFacility);

                if (success) {
                    JOptionPane.showMessageDialog(this, "Facility added successfully.",
                            "Success", JOptionPane.PLAIN_MESSAGE);
                    loadFacilities("");
                } else {
                    JOptionPane.showMessageDialog(this, "Error adding facility.",
                            "Error", JOptionPane.PLAIN_MESSAGE);
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Capacity and Occupancy must be numbers.",
                    "Invalid Input", JOptionPane.PLAIN_MESSAGE);
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        // TODO add your handling code here:
        int selectedRow = tblFacilities.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a facility to update.",
                    "No Selection", JOptionPane.PLAIN_MESSAGE);
            return;
        }

        String facilityId = (String) tblFacilities.getValueAt(selectedRow, 0);
        HospitalFacility facility = FacilityFileOperations.getFacilityById(facilityId);

        if (facility == null) {
            JOptionPane.showMessageDialog(this, "Facility not found.",
                    "Error", JOptionPane.PLAIN_MESSAGE);
            return;
        }

        String[] details = getCommonDetails(facility);

        if (details == null) {
            return;
        }

        try {
            facility.setFacilityName(details[1]);
            facility.setLocation(details[2]);
            facility.setCapacity(Integer.parseInt(details[3]));
            facility.setOccupancy(Integer.parseInt(details[4]));
            facility.setAvailable(Boolean.parseBoolean(details[5]));

            boolean success = FacilityFileOperations.updateFacility(facilityId, facility);

            if (success) {
                JOptionPane.showMessageDialog(this, "Facility updated successfully.",
                        "Success", JOptionPane.PLAIN_MESSAGE);
                loadFacilities("");
            } else {
                JOptionPane.showMessageDialog(this, "Error updating facility.",
                        "Error", JOptionPane.PLAIN_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Capacity and Occupancy must be numbers.",
                    "Invalid Input", JOptionPane.PLAIN_MESSAGE);
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        // TODO add your handling code here:
        int selectedRow = tblFacilities.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a facility to delete.",
                    "No Selection", JOptionPane.PLAIN_MESSAGE);
            return;
        }

        String facilityId = (String) tblFacilities.getValueAt(selectedRow, 0);

        int response = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete facility " + facilityId + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (response == JOptionPane.YES_OPTION) {
            boolean success = FacilityFileOperations.deleteFacility(facilityId);

            if (success) {
                JOptionPane.showMessageDialog(this, "Facility deleted successfully.",
                        "Success", JOptionPane.PLAIN_MESSAGE);
                loadFacilities("");
            } else {
                JOptionPane.showMessageDialog(this, "Error deleting facility.",
                        "Error", JOptionPane.PLAIN_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new ManageFacilities().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnShowAll;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblFacilityType;
    private javax.swing.JLabel lblSearchFacility;
    private javax.swing.JLabel lblSelectedType;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTable tblFacilities;
    private javax.swing.JTextField txtSearchFacility;
    // End of variables declaration//GEN-END:variables
}
