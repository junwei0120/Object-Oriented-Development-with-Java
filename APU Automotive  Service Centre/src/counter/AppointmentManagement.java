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
        dateSpinner.setModel(            
                               new javax.swing.SpinnerDateModel()
            );

            javax.swing.JSpinner.DateEditor editor =
                    new javax.swing.JSpinner.DateEditor(
                            dateSpinner,
                            "yyyy-MM-dd HH:mm"
                    );
        dateSpinner.setEditor(editor);
        ((javax.swing.JSpinner.DefaultEditor) dateSpinner.getEditor())
            .getTextField()
            .setEditable(false);
        dateSpinner.setPreferredSize(
                    new java.awt.Dimension(160, 30)
            );
        loadTable();
        loadTechnicians();
        loadCustomers();
        loadServices();
        currentCounterUserId = getTechnicianIdByEmail(email);
        
    }

   private void loadTable() {

        String[] columnNames = {
            "ID",
            "Customer",
            "Service",
            "Technician",
            "Counter",
            "Date",
            "Status"
        };

        javax.swing.table.DefaultTableModel model =
            new javax.swing.table.DefaultTableModel(columnNames, 0) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false; // lock table
                }
            };

        try (java.io.BufferedReader reader =
                new java.io.BufferedReader(
                        new java.io.FileReader(FILE_PATH))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length < 9) {
                    continue;
                }

                String appointmentId = parts[0];
                String customerId = parts[1];
                String serviceId = parts[2];
                String technicianId = parts[3];
                String counterId = parts[4];
                String appointmentDate = parts[5];
                String status = parts[6];

                // Convert IDs into readable names
                String customerName = getNameByUserId(customerId);
                String technicianName =
                        technicianId.equals("EMPTY")
                        ? "-"
                        : getNameByUserId(technicianId);

                String counterName =
                        counterId.equals("EMPTY")
                        ? "-"
                        : getNameByUserId(counterId);

                String serviceName = getServiceNameById(serviceId);

                Object[] row = {
                    appointmentId,
                    customerName,
                    serviceName,
                    technicianName,
                    counterName,
                    appointmentDate,
                    status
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
    private String getNameByUserId(String userId) {
        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader("src/TextFiles/users.txt"))) {
                String line;

                reader.readLine(); // skip header

                while ((line = reader.readLine()) != null) {

                    String[] parts = line.split(",");

                    if (parts.length < 8) {
                        continue;
                    }

                    if (parts[0].equals(userId)) {
                        return parts[1];
                    }
                }

            } catch (Exception e) {

                System.out.println("Error finding user name.");
            }

            return userId;
        }

        private String getServiceNameById(String serviceId) {

        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader("src/TextFiles/services.txt"))) {
            String line;

            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length < 2) {
                    continue;
                }

                if (parts[0].equals(serviceId)) {
                    return parts[1];
                }
            }

        } catch (Exception e) {

            System.out.println("Error finding service.");
        }

        return serviceId;
    }
        private String getUserIdByName(String name) {

        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader("src/TextFiles/users.txt"))) {
            String line;

            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length < 8) {
                    continue;
                }

                if (parts[1].equals(name)) {
                    return parts[0];
                }
            }

        } catch (Exception e) {

            System.out.println("Error finding user ID.");
        }

        return "";
    }
        private void loadCustomers() {

        customerComboBox.removeAllItems();

        try (java.io.BufferedReader reader =
                new java.io.BufferedReader(
                        new java.io.FileReader("src/TextFiles/users.txt"))) {

            String line;

            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length < 8) {
                    continue;
                }

                if (parts[7].equals("CUSTOMER")) {

                    customerComboBox.addItem(
                            parts[1] + " (" + parts[0] + ")"
                    );
                }
            }

        } catch (Exception e) {

            System.out.println("Error loading customers.");
        }
    }
        private void loadServices() {

        serviceComboBox.removeAllItems();

        try (java.io.BufferedReader reader =
                new java.io.BufferedReader(
                        new java.io.FileReader("src/TextFiles/services.txt"))) {

            String line;

            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length < 2) {
                    continue;
                }

                serviceComboBox.addItem(
                        parts[1] + " (" + parts[0] + ")"
                );
            }

        } catch (Exception e) {

            System.out.println("Error loading services.");
        }
    }
        
        private String generateAppointmentId() {

        int max = 0;

        try (java.io.BufferedReader reader =
                new java.io.BufferedReader(
                        new java.io.FileReader(FILE_PATH))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length < 1) {
                    continue;
                }

                try {

                    int id =
                            Integer.parseInt(
                                    parts[0].substring(1)
                            );

                    if (id > max) {
                        max = id;
                    }

                } catch (Exception e) {
                }
            }

        } catch (Exception e) {

            System.out.println("Error generating ID.");
        }

        return String.format("A%03d", max + 1);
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
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        customerComboBox = new javax.swing.JComboBox<>();
        serviceComboBox = new javax.swing.JComboBox<>();
        createButton = new javax.swing.JButton();
        dateSpinner = new javax.swing.JSpinner();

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

        jLabel4.setForeground(new java.awt.Color(51, 51, 255));
        jLabel4.setText("Create New Appointment");

        jLabel5.setText("Customer:");

        jLabel6.setText("Service:");

        jLabel7.setText("Date & Time:");

        customerComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        serviceComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        createButton.setText("Create Appoinment");
        createButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                createButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(customerComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(120, 120, 120)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(serviceComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(94, 94, 94)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(39, 39, 39)
                                .addComponent(dateSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(84, 84, 84))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(technicianComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(125, 125, 125)
                        .addComponent(assignButton)
                        .addGap(55, 55, 55)
                        .addComponent(refreshButton)
                        .addGap(50, 50, 50)
                        .addComponent(backButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 230, Short.MAX_VALUE)))
                .addComponent(createButton)
                .addGap(105, 105, 105))
            .addGroup(layout.createSequentialGroup()
                .addGap(545, 545, 545)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(12, 12, 12)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel7)
                    .addComponent(customerComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(serviceComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(createButton)
                    .addComponent(dateSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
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

        if (row == -1) {
            return;
        }

        // =========================
        // Get selected appointment
        // =========================

        String appointmentId =
                appointmentTable.getValueAt(row, 0).toString();

        String currentStatus =
                appointmentTable.getValueAt(row, 6).toString();

        String displayedTechnician =
                appointmentTable.getValueAt(row, 3).toString();

        // =========================
        // Get selected technician
        // =========================

        if (technicianComboBox.getSelectedItem() == null) {

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Please select a technician."
            );

            return;
        }

        String technicianEmail =
                technicianComboBox.getSelectedItem().toString();

        String newTechnicianId =
                getTechnicianIdByEmail(technicianEmail);

        // =========================
        // Status Protection
        // =========================

        if (currentStatus.equalsIgnoreCase("Completed")
                || currentStatus.equalsIgnoreCase("Paid")
                || currentStatus.equalsIgnoreCase("Payment Pending")) {

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Cannot assign technician.\nAppointment already completed/payment stage."
            );

            return;
        }

        // =========================
        // Prevent same reassignment
        // =========================

        String currentTechnicianId =
                getUserIdByName(displayedTechnician);

        if (currentTechnicianId.equals(newTechnicianId)) {

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "This technician is already assigned."
            );

            return;
        }

        // =========================
        // Reassignment confirmation
        // =========================

        if (currentStatus.equalsIgnoreCase("Assigned")) {

            int confirm =
                    javax.swing.JOptionPane.showConfirmDialog(
                            this,
                            "Appointment already assigned.\nChange technician?",
                            "Confirm Reassignment",
                            javax.swing.JOptionPane.YES_NO_OPTION
                    );

            if (confirm != javax.swing.JOptionPane.YES_OPTION) {
                return;
            }
        }

        java.util.List<String> lines =
                new java.util.ArrayList<>();

        String customerId = "";

        // =========================
        // Read + Update File
        // =========================

        try (java.io.BufferedReader reader =
                new java.io.BufferedReader(
                        new java.io.FileReader(FILE_PATH))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                // prevent malformed row crash
                if (parts.length < 9) {
                    lines.add(line);
                    continue;
                }

                if (parts[0].equals(appointmentId)) {

                    customerId = parts[1];

                    parts[3] = newTechnicianId;
                    parts[4] = currentCounterUserId;
                    parts[6] = "Assigned";
                    parts[8] =
                            java.time.LocalDateTime.now().toString();

                    line = String.join(",", parts);
                }

                lines.add(line);
            }

        } catch (Exception e) {

            System.out.println("Error updating appointment.");
        }

        // =========================
        // Rewrite file
        // =========================

        try (java.io.BufferedWriter writer =
                new java.io.BufferedWriter(
                        new java.io.FileWriter(FILE_PATH))) {

            for (String l : lines) {

                writer.write(l);
                writer.newLine();
            }

        } catch (Exception e) {

            System.out.println("Error saving appointment.");
        }

        // =========================
        // Notifications
        // =========================

        Notification.NotificationService service =
                new Notification.NotificationService();

        // Technician notification
        service.sendToUser(
                technicianEmail,
                "TECHNICIAN",
                appointmentId,
                "You have been assigned to appointment "
                        + appointmentId,
                "ASSIGNMENT"
        );

        // Customer notification
        String customerEmail =
                getEmailByUserId(customerId);

        service.sendToUser(
                customerEmail,
                "CUSTOMER",
                appointmentId,
                "Your appointment "
                        + appointmentId
                        + " has been assigned to a technician.",
                "APPOINTMENT"
        );

        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Technician assigned successfully."
        );

        loadTable();
    
    }//GEN-LAST:event_assignButtonActionPerformed

    private void refreshButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshButtonActionPerformed
        loadTable();
    }//GEN-LAST:event_refreshButtonActionPerformed

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
    new CounterHomePage(userEmail).setVisible(true);
    this.dispose();
    }//GEN-LAST:event_backButtonActionPerformed

    private void createButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_createButtonActionPerformed
        if (customerComboBox.getSelectedItem() == null
            || serviceComboBox.getSelectedItem() == null) {

            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields."
            );

            return;
        }

        String customerData =
                customerComboBox.getSelectedItem().toString();

        String serviceData =
                serviceComboBox.getSelectedItem().toString();

        java.util.Date selectedDate = (java.util.Date) dateSpinner.getValue();

        java.text.SimpleDateFormat sdf =
                new java.text.SimpleDateFormat(
                        "yyyy-MM-dd HH:mm"
                );

        String dateTime =
                sdf.format(selectedDate);

        // Extract IDs
        String customerId =
                customerData.substring(
                        customerData.indexOf("(") + 1,
                        customerData.indexOf(")")
                );

        String serviceId =
                serviceData.substring(
                        serviceData.indexOf("(") + 1,
                        serviceData.indexOf(")")
                );

        String appointmentId =
                generateAppointmentId();

        String now =
                java.time.LocalDateTime.now().toString();

        String newAppointment =
                appointmentId + ","
                + customerId + ","
                + serviceId + ","
                + "EMPTY,"
                + currentCounterUserId + ","
                + dateTime + ","
                + "Pending,"
                + now + ","
                + now;

        try (java.io.BufferedWriter writer =
                new java.io.BufferedWriter(
                        new java.io.FileWriter(FILE_PATH, true))) {

            writer.write(newAppointment);
            writer.newLine();

        } catch (Exception e) {

            System.out.println("Error creating appointment.");
        }

        // Notification
        String customerEmail =
                getEmailByUserId(customerId);

        Notification.NotificationService service =
                new Notification.NotificationService();

        service.sendToUser(
                customerEmail,
                "CUSTOMER",
                appointmentId,
                "A new appointment "
                        + appointmentId
                        + " has been created.",
                "APPOINTMENT"
        );

        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Appointment created successfully."
        );

        loadTable();

    }//GEN-LAST:event_createButtonActionPerformed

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
    private javax.swing.JButton createButton;
    private javax.swing.JComboBox<String> customerComboBox;
    private javax.swing.JSpinner dateSpinner;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton refreshButton;
    private javax.swing.JComboBox<String> serviceComboBox;
    private javax.swing.JComboBox<String> technicianComboBox;
    // End of variables declaration//GEN-END:variables
}
