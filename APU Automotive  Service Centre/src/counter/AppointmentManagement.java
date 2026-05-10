/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package counter;

/**
 *
 * @author User
 */
public class AppointmentManagement extends javax.swing.JFrame {
    private final String FILE_PATH = "src/TextFiles/appointments.txt";
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AppointmentManagement.class.getName());
    private String userEmail;
    private String currentCounterUserId;
    public AppointmentManagement(String email) {
        this.userEmail = email;
        initComponents();
        loadTable();
        loadTechnicians();
        currentCounterUserId = getTechnicianIdByEmail(email);
    }

   private void loadTable() {

        String[] columnNames = {
            "ID", "Customer", "Service", "Technician","Counter", "Date", "Status"
        };

        javax.swing.table.DefaultTableModel model =
            new javax.swing.table.DefaultTableModel(columnNames, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; // 🔥 disable editing
                }
            };

        try (java.io.BufferedReader reader =
                new java.io.BufferedReader(new java.io.FileReader(FILE_PATH))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                Object[] row = {
                    parts[0], // ID
                    parts[1], // Customer
                    parts[2], // Service
                    parts[3].equals("EMPTY") ? "-" : parts[3], // nicer display
                    parts[4].equals("EMPTY") ? "-" : parts[4],
                    parts[5], // Date
                    parts[6]  // Status
                };

                model.addRow(row);
            }

        } catch (Exception e) {
            System.out.println("Error loading appointments.");
        }

        appointmentTable.setModel(model);
    }
    private int getSelectedRow() {

        int row = appointmentTable.getSelectedRow();

        if (row == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Select an appointment first.");
        }

        return row;
    }
    
    private String getTechnicianIdByEmail(String email) {

        try (java.io.BufferedReader reader =
                new java.io.BufferedReader(new java.io.FileReader("src/TextFiles/users.txt"))) {

            String line;

            reader.readLine(); // skip header

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts[3].equals(email)) {
                    return parts[0]; // return user ID
                }
            }

        } catch (Exception e) {
            System.out.println("Error finding technician ID.");
        }

        return "null";
    }
    
    private void loadTechnicians() {

        technicianComboBox.removeAllItems();

        try (java.io.BufferedReader reader =
                new java.io.BufferedReader(new java.io.FileReader("src/TextFiles/users.txt"))) {

            String line;
            reader.readLine(); // skip header

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts[7].equals("TECHNICIAN")) {
                    technicianComboBox.addItem(parts[3]); // email
                }
            }

        } catch (Exception e) {
            System.out.println("Error loading technicians.");
        }
    }
    
    private String getEmailByUserId(String userId) {

        try (java.io.BufferedReader reader
                = new java.io.BufferedReader(
                        new java.io.FileReader("src/TextFiles/users.txt"))) {

            String line;

            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts[0].equals(userId)) {

                    return parts[3];
                }
            }

        } catch (Exception e) {

            System.out.println("Error finding email.");
        }

        return null;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        appointmentTable = new javax.swing.JTable();
        technicianComboBox = new javax.swing.JComboBox<>();
        assignButton = new javax.swing.JButton();
        refreshButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        jLabel2.setText("jLabel2");

        jLabel1.setText("jLabel1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        appointmentTable.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(appointmentTable);

        technicianComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        technicianComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                technicianComboBoxActionPerformed(evt);
            }
        });

        assignButton.setText("Assign Technician");
        assignButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                assignButtonActionPerformed(evt);
            }
        });

        refreshButton.setText("Refresh");
        refreshButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                refreshButtonActionPerformed(evt);
            }
        });

        backButton.setText("Back");
        backButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backButtonActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Appoinment Management");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
            .addGroup(layout.createSequentialGroup()
                .addGap(237, 237, 237)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(208, Short.MAX_VALUE)
                .addComponent(technicianComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(79, 79, 79)
                .addComponent(assignButton)
                .addGap(18, 18, 18)
                .addComponent(refreshButton)
                .addGap(18, 18, 18)
                .addComponent(backButton)
                .addGap(106, 106, 106))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(technicianComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(assignButton)
                    .addComponent(refreshButton)
                    .addComponent(backButton))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void technicianComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_technicianComboBoxActionPerformed
    
    }//GEN-LAST:event_technicianComboBoxActionPerformed

    private void assignButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_assignButtonActionPerformed
    int row = getSelectedRow();
    if (row == -1) return;

        String appointmentId = appointmentTable.getValueAt(row, 0).toString();

        String customerId = appointmentTable.getValueAt(row, 1).toString();

        String currentStatus = appointmentTable.getValueAt(row, 5).toString();

        String currentTechnician = appointmentTable.getValueAt(row, 3).toString();

        String technicianEmail = technicianComboBox.getSelectedItem().toString();

    // Cannot assign completed
    if (currentStatus.equalsIgnoreCase("Completed")) {
        javax.swing.JOptionPane.showMessageDialog(this,
                "Cannot assign. Appointment is already completed.");
        return;
    }

    // Already assigned to confirm change
    if (currentStatus.equalsIgnoreCase("Assigned")) {

        int confirm = javax.swing.JOptionPane.showConfirmDialog(
                this,
                "This appointment is already assigned.\nDo you want to change technician?",
                "Confirm Reassign",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (confirm != javax.swing.JOptionPane.YES_OPTION) {
            return;
        }
    }

    java.util.List<String> lines = new java.util.ArrayList<>();

    try (java.io.BufferedReader reader =
            new java.io.BufferedReader(new java.io.FileReader(FILE_PATH))) {

        String line;

        while ((line = reader.readLine()) != null) {

            String[] parts = line.split(",");

            if (parts[0].equals(appointmentId)) {

                parts[3] = getTechnicianIdByEmail(technicianEmail);
                parts[4] = currentCounterUserId; 
                parts[6] = "Assigned";
                parts[8] = java.time.LocalDateTime.now().toString();

                line = String.join(",", parts);
            }

            lines.add(line);
        }

    } catch (Exception e) {
        System.out.println("Error updating appointment.");
    }

    // rewrite file
    try (java.io.BufferedWriter writer =
            new java.io.BufferedWriter(new java.io.FileWriter(FILE_PATH))) {

        for (String l : lines) {
            writer.write(l);
            writer.newLine();
        }

    } catch (Exception e) {
        System.out.println("Error saving appointment.");
    }


    Notification.NotificationService service = new Notification.NotificationService();

    service.sendToUser(
            technicianEmail,
            "TECHNICIAN",
            appointmentId,
            "You have been assigned to appointment " + appointmentId,
            "ASSIGNMENT" // 
    );
    
    String customerEmail = getEmailByUserId(customerId);

    service.sendToUser(
            customerEmail,
            "CUSTOMER",
            appointmentId,
            "Your appointment " + appointmentId + " has been assigned to a technician.",
            "APPOINTMENT"
        );

    javax.swing.JOptionPane.showMessageDialog(this, "Technician assigned.");

    loadTable();
    }//GEN-LAST:event_assignButtonActionPerformed

    private void refreshButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshButtonActionPerformed
        loadTable();
    }//GEN-LAST:event_refreshButtonActionPerformed

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
    new CounterHomePage(userEmail).setVisible(true);
    this.dispose();
    }//GEN-LAST:event_backButtonActionPerformed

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
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable appointmentTable;
    private javax.swing.JButton assignButton;
    private javax.swing.JButton backButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton refreshButton;
    private javax.swing.JComboBox<String> technicianComboBox;
    // End of variables declaration//GEN-END:variables
}
