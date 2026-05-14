/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package counter;

/**
 *
 * @author User
 */
public class PaymentManagement extends javax.swing.JFrame {
    private final String FILE_PATH = "src/TextFiles/payments.txt";
    private String userEmail;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PaymentManagement.class.getName());

    /**
     * Creates new form PaymentManagement
     */
    public PaymentManagement(String email) {
        this.userEmail = email;
        initComponents();
        loadTable();
    }
    
    private void loadTable() {
        String[] columnNames = {
            "Payment ID",
            "Appointment ID",
            "Customer ID",
            "Status",
            "Amount",
            "Payment Date"
        };

        javax.swing.table.DefaultTableModel model =
            new javax.swing.table.DefaultTableModel(columnNames, 0) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

        try (java.io.BufferedReader reader =
                new java.io.BufferedReader(
                        new java.io.FileReader(FILE_PATH))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");

                if (parts.length < 6) {
                    continue;
                }

                Object[] row = {
                    parts[0], // Payment ID
                    parts[1], // Appointment ID
                    parts[2], // Customer ID
                    parts[3], // Status
                    parts[4], // Amount
                    parts[5]  // Payment Date
                };

                model.addRow(row);
            }

        } catch (Exception e) {
            System.out.println("Error loading payments.");
        }

        paymentTable.setModel(model);
    }
        
    
    private int getSelectedRow() {

            int row = paymentTable.getSelectedRow();

            if (row == -1) {
                javax.swing.JOptionPane.showMessageDialog(this, "Select a payment first.");
            }

            return row;
        }
    
    private String generateReceiptId() {

        java.io.File folder =
                new java.io.File("src/Receipts");

        int max = 0;

        java.io.File[] files = folder.listFiles();

        if (files != null) {

            for (java.io.File file : files) {

                String name = file.getName();

                if (name.startsWith("R")
                        && name.endsWith(".txt")) {

                    try {

                        int num =
                                Integer.parseInt(
                                        name.substring(1, 4)
                                );

                        if (num > max) {
                            max = num;
                        }

                    } catch (Exception e) {
                    }
                }
            }
        }

        return String.format("R%03d", max + 1);
    }
    
    private String getCustomerName(String customerId) {

        try (java.io.BufferedReader reader =
                new java.io.BufferedReader(
                        new java.io.FileReader(
                                "src/TextFiles/users.txt"))) {

            String line;

            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length < 8) {
                    continue;
                }

                if (parts[0].equals(customerId)) {

                    return parts[1];
                }
            }

        } catch (Exception e) {

            System.out.println("Error finding customer.");
        }

        return customerId;
    }
    
    private String getServiceNameByAppointment(String appointmentId) {

        String serviceId = "";

        // Get service ID from appointment
        try (java.io.BufferedReader reader =
                new java.io.BufferedReader(
                        new java.io.FileReader(
                                "src/TextFiles/appointments.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length < 9) {
                    continue;
                }

                if (parts[0].equals(appointmentId)) {

                    serviceId = parts[2];
                    break;
                }
            }

        } catch (Exception e) {

            System.out.println("Error finding service ID.");
        }

        // Convert service ID into service name
        try (java.io.BufferedReader reader =
                new java.io.BufferedReader(
                        new java.io.FileReader(
                                "src/TextFiles/services.txt"))) {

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
    
    private void generateReceipt(
            String paymentId,
            String appointmentId,
            String customerId,
            String amount,
            String paymentDate) {

        String receiptId = generateReceiptId();

        String customerName =
                getCustomerName(customerId);

        String serviceName =
                getServiceNameByAppointment(
                        appointmentId
                );

        String filePath =
                "src/Receipts/"
                + receiptId
                + ".txt";

        try (java.io.BufferedWriter writer =
                new java.io.BufferedWriter(
                        new java.io.FileWriter(filePath))) {

            writer.write(
                    "========== RECEIPT =========="
            );
            writer.newLine();
            writer.newLine();

            writer.write("Receipt ID: " + receiptId);
            writer.newLine();

            writer.write("Payment ID: " + paymentId);
            writer.newLine();

            writer.write(
                    "Appointment ID: " + appointmentId
            );
            writer.newLine();
            writer.newLine();

            writer.write(
                    "Customer ID: " + customerId
            );
            writer.newLine();

            writer.write(
                    "Customer Name: " + customerName
            );
            writer.newLine();

            writer.write(
                    "Service: " + serviceName
            );
            writer.newLine();

            writer.write(
                    "Amount Paid: RM" + amount
            );
            writer.newLine();
            writer.newLine();

            writer.write(
                    "Processed By: " + userEmail
            );
            writer.newLine();

            writer.write(
                    "Payment Date: " + paymentDate
            );
            writer.newLine();

            writer.write(
                    "Status: Completed"
            );
            writer.newLine();
            writer.newLine();

            writer.write(
                    "============================="
            );

        } catch (Exception e) {

            System.out.println(
                    "Error generating receipt."
            );
        }
    }
    
    private String getCustomerEmailByAppointment(String appointmentId) {

        try (java.io.BufferedReader reader =
                new java.io.BufferedReader(new java.io.FileReader("src/TextFiles/appointments.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts[0].equals(appointmentId)) {

                    String customerId = parts[1];

                    return getEmailByUserId(customerId);
                }
            }

        } catch (Exception e) {
            System.out.println("Error finding customer.");
        }

        return null;
    }
    
    
    private String getEmailByUserId(String userId) {

        try (java.io.BufferedReader reader =
                new java.io.BufferedReader(new java.io.FileReader("src/TextFiles/users.txt"))) {

            String line;
            reader.readLine(); // skip header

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

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        paymentTable = new javax.swing.JTable();
        processButton = new javax.swing.JButton();
        refreshButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Payment Management");

        paymentTable.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(paymentTable);

        processButton.setText("Process Payment");
        processButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                processButtonActionPerformed(evt);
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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(201, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(processButton)
                        .addGap(18, 18, 18)
                        .addComponent(refreshButton)
                        .addGap(18, 18, 18)
                        .addComponent(backButton)
                        .addGap(201, 201, 201))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(249, 249, 249))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(processButton)
                    .addComponent(refreshButton)
                    .addComponent(backButton)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void processButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_processButtonActionPerformed
     int row = getSelectedRow();
    if (row == -1) return;

    String paymentId = paymentTable.getValueAt(row, 0).toString();
    String appointmentId = paymentTable.getValueAt(row, 1).toString();
    String customerId = paymentTable.getValueAt(row, 2).toString();
    String status = paymentTable.getValueAt(row, 3).toString();
    String amount = paymentTable.getValueAt(row, 4).toString();

    // ❌ already completed
    if (status.equalsIgnoreCase("Completed")) {
        javax.swing.JOptionPane.showMessageDialog(this,
                "Payment already completed.");
        return;
    }

    java.util.List<String> lines = new java.util.ArrayList<>();

    try (java.io.BufferedReader reader =
            new java.io.BufferedReader(new java.io.FileReader(FILE_PATH))) {

        String line;

        while ((line = reader.readLine()) != null) {

            String[] parts = line.split(",");

            if (parts[0].equals(paymentId)) {

                parts[3] = "Completed";

                parts[5] = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

                line = String.join(",", parts);
            }

            lines.add(line);
        }

    } catch (Exception e) {
        System.out.println("Error updating payment.");
    }

    // rewrite file
    try (java.io.BufferedWriter writer =
            new java.io.BufferedWriter(new java.io.FileWriter(FILE_PATH))) {

        for (String l : lines) {
            writer.write(l);
            writer.newLine();
        }

    } catch (Exception e) {
        System.out.println("Error saving payment.");
    }

    //  GET CUSTOMER EMAIL FROM APPOINTMENT
    String customerEmail = getCustomerEmailByAppointment(appointmentId);

    //  SEND PAYMENT NOTIFICATION
    Notification.NotificationService service = new Notification.NotificationService();

    service.sendToUser(
            customerEmail,
            "CUSTOMER",
            appointmentId,
            "Your payment for appointment " + appointmentId + " has been completed.",
            "PAYMENT"
    );
    
    generateReceipt(
            paymentId,
            appointmentId,
            customerId,
            amount,
            java.time.LocalDateTime.now()
            .format(
                java.time.format.DateTimeFormatter
                .ofPattern("yyyy-MM-dd HH:mm")
            )
    );

    javax.swing.JOptionPane.showMessageDialog(this, "Payment processed.");

    loadTable();
    }//GEN-LAST:event_processButtonActionPerformed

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
    private javax.swing.JButton backButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable paymentTable;
    private javax.swing.JButton processButton;
    private javax.swing.JButton refreshButton;
    // End of variables declaration//GEN-END:variables
}
