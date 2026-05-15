/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package customer;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import javax.swing.JOptionPane;

/**
 *
 * @author User
 */
public class CustomerComment extends javax.swing.JFrame {

    private String userEmail;
    private String currentUserId;

    public CustomerComment(String email) {
        this.userEmail = email;
        initComponents();
        currentUserId = getUserIdByEmail(email);
        jComboBox2.removeAllItems();
        jComboBox2.addItem("Counter");
        jComboBox2.addItem("Technician");
        loadAppointments();
        loadFeedbackTable();
    }

    private String getUserIdByEmail(String email) {
        try (BufferedReader reader = new BufferedReader(new FileReader("src/TextFiles/users.txt"))) {
            String line;
            reader.readLine();
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[3].equalsIgnoreCase(email)) {
                    return parts[0];
                }
            }
        } catch (Exception e) {
            System.out.println("Error finding user ID.");
        }
        return null;
    }

    private String generateFeedbackId() {
        int count = 1;
        try (BufferedReader reader = new BufferedReader(new FileReader("src/TextFiles/customer_comment.txt"))) {
            while (reader.readLine() != null) {
                count++;
            }
        } catch (Exception e) {
        }
        return String.format("F%03d", count);
    }

    private boolean saveFeedback(String appointmentId, String targetRole,
            String targetId, String rating, String comment) {

        try (PrintWriter out = new PrintWriter(
                new FileWriter("src/TextFiles/customer_comment.txt", true))) {

            String feedbackId = generateFeedbackId();

            // 🔥 加 currentUserId
            out.println(feedbackId + "," + appointmentId + "," + targetRole + ","
                    + targetId + "," + rating + "," + comment);

            return true;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Save failed.");
            return false;
        }
    }

    private void loadAppointments() {

        jComboBox1.removeAllItems();

        try (BufferedReader reader
                = new BufferedReader(new FileReader("src/TextFiles/appointments.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                String appointmentId = parts[0];
                String customerId = parts[1];
                String serviceId = parts[2];
                String status = parts[6];

                if (customerId.equals(currentUserId)
                        && status.equalsIgnoreCase("Completed")) {

                    String serviceName = getServiceNameById(serviceId);

                    jComboBox1.addItem(
                            appointmentId + " - " + serviceName
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Error loading appointments.");
        }
    }

    private void loadFeedbackTable() {

        String[] columns = {
            "Feedback ID",
            "Appointment",
            "Role",
            "Target",
            "Rating",
            "Comment"
        };

        javax.swing.table.DefaultTableModel model
                = new javax.swing.table.DefaultTableModel(columns, 0);

        try (BufferedReader reader =
                new BufferedReader(
                        new FileReader("src/TextFiles/customer_comment.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                // skip empty lines
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",", 6);

                // prevent crash
                if (parts.length < 6) {
                    System.out.println("Invalid line: " + line);
                    continue;
                }

                String feedbackId = parts[0].trim();
                String appointmentId = parts[1].trim();
                String role = parts[2].trim();
                String targetId = parts[3].trim();
                String rating = parts[4].trim();
                String comment = parts[5].trim();

                String appointmentCustomerId =
                        getCustomerIdByAppointment(appointmentId);

                // null safety
                if (appointmentCustomerId == null
                        || !appointmentCustomerId.equals(currentUserId)) {
                    continue;
                }

                String serviceName =
                        getServiceNameFromAppointment(appointmentId);

                String username =
                        getUsernameByUserId(targetId);

                model.addRow(new Object[]{
                    feedbackId,
                    appointmentId + " - " + serviceName,
                    role,
                    username,
                    rating,
                    comment
                });
            }

            jTable1.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private String getEmailByUserId(String userId) {
        try (BufferedReader reader = new BufferedReader(new FileReader("src/TextFiles/users.txt"))) {
            String line;
            reader.readLine();
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(userId)) {
                    return parts[3];
                }
            }
        } catch (Exception e) {
            System.out.println("Error getting email");
        }
        return null;
    }
    
    private String getServiceNameById(String serviceId) {

        try (BufferedReader reader
                = new BufferedReader(new FileReader("src/TextFiles/services.txt"))) {

            String line;
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts[0].equals(serviceId)) {
                    return parts[1]; // service name
                }
            }

        } catch (Exception e) {
            System.out.println("Error loading service name");
        }

        return "Unknown";
    }
    
    private String getUsernameByUserId(String userId) {

    try (BufferedReader reader =
         new BufferedReader(new FileReader("src/TextFiles/users.txt"))) {

        String line;
        reader.readLine();

        while ((line = reader.readLine()) != null) {

            String[] parts = line.split(",");

            if (parts[0].equals(userId)) {
                return parts[2]; // assume username column
            }
        }

    } catch (Exception e) {
        System.out.println("Error getting username");
    }

    return "Unknown";
}
    
    private String getServiceNameFromAppointment(String appointmentId) {

        try (BufferedReader reader
                = new BufferedReader(new FileReader("src/TextFiles/appointments.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts[0].equals(appointmentId)) {

                    String serviceId = parts[2];
                    return getServiceNameById(serviceId);
                }
            }

        } catch (Exception e) {
            System.out.println("Error getting service from appointment");
        }

        return "Unknown";
    }
    
    private boolean alreadyCommented(String appointmentId, String targetRole, String targetId) {

        try (BufferedReader reader
                = new BufferedReader(new FileReader("src/TextFiles/customer_comment.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                String aId = parts[1];
                String role = parts[2];
                String tId = parts[3];

                if (aId.equals(appointmentId)
                        && role.equalsIgnoreCase(targetRole)
                        && tId.equals(targetId)) {
                    return true;
                }
            }

        } catch (Exception e) {
            System.out.println("Error checking duplicate feedback");
        }

        return false;
    }
    
    private String getCustomerIdByAppointment(String appointmentId) {

        try (BufferedReader reader
                = new BufferedReader(
                        new FileReader("src/TextFiles/appointments.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",", -1);

                if (parts.length < 2) {
                    continue;
                }

                if (parts[0].trim().equals(appointmentId.trim())) {
                    return parts[1].trim();
                }
            }

        } catch (Exception e) {
            System.out.println("Error finding customer ID.");
        }

        return null;
    }    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        backButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        addButton1 = new javax.swing.JButton();
        clearButton2 = new javax.swing.JButton();
        jComboBox1 = new javax.swing.JComboBox<>();
        jComboBox2 = new javax.swing.JComboBox<>();
        jTextField1 = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        backButton.setText("Back");
        backButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backButtonActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(jTable1);

        addButton1.setText("Add");
        addButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addButton1ActionPerformed(evt);
            }
        });

        clearButton2.setText("Clear");
        clearButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButton2ActionPerformed(evt);
            }
        });

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        jLabel1.setText("Appointment:");

        jLabel2.setText("Target:");

        jLabel3.setText("Rating:");

        jLabel4.setText("Comments:");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setText("COMMENT");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(backButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel9)
                .addGap(274, 274, 274))
            .addGroup(layout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 59, Short.MAX_VALUE)
                        .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 85, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(addButton1)
                            .addGap(48, 48, 48)
                            .addComponent(clearButton2))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(7, 7, 7)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(1, 1, 1))))
                        .addComponent(jComboBox1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jComboBox2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(94, 94, 94)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 576, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(58, 58, 58))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(backButton))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 45, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(42, 42, 42)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addGap(42, 42, 42)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addGap(47, 47, 47)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(addButton1)
                            .addComponent(clearButton2))
                        .addGap(175, 175, 175))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 473, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
        new CustomerHomePage(userEmail).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_backButtonActionPerformed

    private void addButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addButton1ActionPerformed
        
        // 1️⃣ Appointment validation
        Object selectedItem = jComboBox1.getSelectedItem();

        if (selectedItem == null) {
            JOptionPane.showMessageDialog(this, "Please select an appointment.");
            return;
        }

        String appointmentDisplay = selectedItem.toString();

        if (!appointmentDisplay.contains(" - ")) {
            JOptionPane.showMessageDialog(this, "Invalid appointment format.");
            return;
        }

        String appointmentId = appointmentDisplay.split(" - ")[0];

// 2️⃣ Target role validation
        Object roleItem = jComboBox2.getSelectedItem();

        if (roleItem == null) {
            JOptionPane.showMessageDialog(this, "Please select target role.");
            return;
        }

        String targetRole = roleItem.toString();

// 3️⃣ Empty field validation
        String rating = jTextField1.getText().trim();
        String comment = jTextArea1.getText().trim();

        if (rating.isEmpty() || comment.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

// 4️⃣ Rating validation
        int ratingValue;

        try {
            ratingValue = Integer.parseInt(rating);

            if (ratingValue < 1 || ratingValue > 10) {
                JOptionPane.showMessageDialog(this,
                        "Rating must be between 1 and 10.");
                return;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Rating must be a number (1–10).");
            return;
        }

// 5️⃣ 再去读 appointment（⚠️放后面）
        String technicianId = null;
        String counterId = null;

        try (BufferedReader reader
                = new BufferedReader(new FileReader("src/TextFiles/appointments.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts[0].equals(appointmentId)) {
                    technicianId = parts[3];
                    counterId = parts[4];
                    break;
                }
            }

        } catch (Exception e) {
            System.out.println("Error reading appointment");
        }

// 6️⃣ resolve targetId
        String targetId;

        if (targetRole.equalsIgnoreCase("Technician")) {
            targetId = technicianId;
        } else {
            targetId = counterId;
        }
        
        if (technicianId == null || counterId == null) {
            JOptionPane.showMessageDialog(this, "Invalid appointment data.");
            return;
        }

// 7️⃣ duplicate validation（你写得对 👍）
        if (alreadyCommented(appointmentId, targetRole, targetId)) {

            JOptionPane.showMessageDialog(this,
                    "You already submitted feedback for this " + targetRole + ".");

            return;
        }

// 8️⃣ save
        boolean success = saveFeedback(
                appointmentId,
                targetRole,
                targetId,
                rating,
                comment
        );

// 9️⃣ notify
        if (success) {

            String targetEmail = getEmailByUserId(targetId);

            Notification.NotificationService service = new Notification.NotificationService();

            service.sendToUser(
                    targetEmail,
                    targetRole.toUpperCase(),
                    appointmentId,
                    "You received new customer feedback.",
                    "FEEDBACK"
            );

            JOptionPane.showMessageDialog(this, "Feedback added successfully.");
            loadFeedbackTable();
        }
        
    }//GEN-LAST:event_addButton1ActionPerformed

    private void clearButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButton2ActionPerformed
        jTextField1.setText("");
        jTextArea1.setText("");
    }//GEN-LAST:event_clearButton2ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        jTextField1.setText("");
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    public static void main(String args[]) {

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addButton1;
    private javax.swing.JButton backButton;
    private javax.swing.JButton clearButton2;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
