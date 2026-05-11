/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package customer;

import Notification.NotificationService;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDate;
import javax.swing.JOptionPane;

/**
 *
 * @author User
 */
public class CustomerBookAppointment extends javax.swing.JFrame {
    
    private String userEmail;
    private String currentUserId;

    /**
     * Creates new form CustomerBookAppointment
     */
    public CustomerBookAppointment(String email) {

        this.userEmail = email;
        initComponents();
        currentUserId = getUserIdByEmail(email);
        loadServices();
        loadDates();
        loadTimes();
        loadAppointments();
    }
    
    private void loadServices() {

        jComboBox3.removeAllItems();

        try (BufferedReader reader
                = new BufferedReader(
                        new FileReader("src/TextFiles/services.txt"))) {

            String line;

            reader.readLine(); // skip header

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                String serviceId = parts[0].trim();
                String serviceName = parts[1].trim();
                String status = parts[5].trim();

                if (status.equalsIgnoreCase("ACTIVE")) {

                    jComboBox3.addItem(
                            serviceId + " - " + serviceName);
                }
            }

        } catch (Exception e) {

            System.out.println("Error loading services.");
        }
    }
    
    private String getUserIdByEmail(String email) {

        try (BufferedReader reader
                = new BufferedReader(
                        new FileReader("src/TextFiles/users.txt"))) {

            String line;

            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts[3].equalsIgnoreCase(email)) {

                    return parts[0];
                }
            }

        } catch (Exception e) {

            System.out.println("Error finding user.");
        }

        return null;
    }
    
    private String getServiceNameById(String serviceId) {

        try (BufferedReader reader = new BufferedReader(
                new FileReader("src/TextFiles/services.txt"))) {

            String line;
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts[0].equals(serviceId)) {
                    return parts[1];
                }
            }

        } catch (Exception e) {
            System.out.println("Error loading service name.");
        }

        return "Unknown";
    }
    
    private String getUsernameByUserId(String userId) {

        if (userId == null || userId.equals("EMPTY")) {
            return "-";
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader("src/TextFiles/users.txt"))) {

            String line;
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts[0].equals(userId)) {
                    return parts[2]; // username
                }
            }

        } catch (Exception e) {
            System.out.println("Error getting username.");
        }

        return "Unknown";
    }
    
    private String generateAppointmentId() {

        int max = 0;

        try (BufferedReader reader = new BufferedReader(
                new FileReader("src/TextFiles/appointments.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length < 1) {
                    continue;
                }

                if (parts[0].startsWith("A")) {

                    int num = Integer.parseInt(parts[0].substring(1));

                    if (num > max) {
                        max = num;
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("ID generation error");
        }

        return String.format("A%03d", max + 1);
    }
    
    private String saveAppointment(String serviceId, String dateTime) {

        String appointmentId = generateAppointmentId();

        try (PrintWriter out = new PrintWriter(
                new FileWriter("src/TextFiles/appointments.txt", true))) {

            out.println(
                    appointmentId + ","
                    + currentUserId + ","
                    + serviceId + ","
                    + "EMPTY" + ","
                    + "EMPTY" + ","
                    + dateTime + ","
                    + "Pending" + ","
                    + java.time.LocalDateTime.now() + ","
                    + java.time.LocalDateTime.now()
            );

            return appointmentId;

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, "Save failed.");
            return null;
        }
    }
    
    private void loadAppointments() {

        String[] columns = {
            "ID",
            "Service",
            "Technician",
            "DateTime",
            "Status"
        };

        javax.swing.table.DefaultTableModel model
                = new javax.swing.table.DefaultTableModel(columns, 0);

        try (BufferedReader reader = new BufferedReader(
                new FileReader("src/TextFiles/appointments.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length < 6) {
                    continue;
                }

                if (!parts[1].equals(currentUserId)) {
                    continue;
                }

                String serviceId = parts[2];
                String technicianId = parts[3];

                String serviceDisplay
                        = serviceId + " - " + getServiceNameById(serviceId);

                String technicianDisplay
                        = getUsernameByUserId(technicianId);

                model.addRow(new Object[]{
                    parts[0], // ID
                    serviceDisplay, // Service (ID + Name)
                    technicianDisplay, // Technician (username)
                    parts[5], // DateTime
                    parts[6] // Status
                });
            }

        } catch (Exception e) {
            System.out.println("Error loading appointments.");
        }

        jTable2.setModel(model);
    }
    
    private void loadDates() {

        jComboBox4.removeAllItems();

        LocalDate today = LocalDate.now();

        for (int i = 0; i < 7; i++) {

            LocalDate date = today.plusDays(i);

            jComboBox4.addItem(date.toString());
        }
    }
    
    private void loadTimes() {

        jComboBox5.removeAllItems();

        for (int hour = 10; hour < 18; hour++) {

            jComboBox5.addItem(String.format("%02d:00", hour));
            jComboBox5.addItem(String.format("%02d:30", hour));
        }
    }
    
    private boolean isDuplicateBooking(String customerId, String serviceId, String dateTime) {

        try (BufferedReader reader = new BufferedReader(
                new FileReader("src/TextFiles/appointments.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length < 5) {
                    continue;
                }

                String existingCustomer = parts[1];
                String existingService = parts[2];
                String existingDateTime = parts[5];

                if (existingCustomer.equals(customerId)
                        && existingService.equals(serviceId)
                        && existingDateTime.equals(dateTime)) {

                    return true;
                }
            }

        } catch (Exception e) {
            System.out.println("This slot is already taken.");
        }

        return false;
    }
    

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        backButton = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        addButton1 = new javax.swing.JButton();
        clearButton2 = new javax.swing.JButton();
        jComboBox1 = new javax.swing.JComboBox<>();
        jComboBox2 = new javax.swing.JComboBox<>();
        jTextField1 = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();
        backButton1 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        addButton2 = new javax.swing.JButton();
        jComboBox3 = new javax.swing.JComboBox<>();
        jComboBox4 = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jComboBox5 = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        backButton.setText("Back");
        backButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backButtonActionPerformed(evt);
            }
        });

        jLabel2.setText("Target:");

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

        jLabel3.setText("Rating:");

        jLabel4.setText("Comments:");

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

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jTextField1.setText("jTextField1");

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        jLabel1.setText("Appointment:");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        backButton1.setText("Back");
        backButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backButton1ActionPerformed(evt);
            }
        });

        jLabel5.setText("Date");

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane3.setViewportView(jTable2);

        jLabel6.setText("Time");

        addButton2.setText("Add");
        addButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addButton2ActionPerformed(evt);
            }
        });

        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jComboBox4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel8.setText("Service");

        jComboBox5.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setText("Appoinment");

        jButton1.setText("Refresh");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(backButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel9)
                .addGap(310, 310, 310))
            .addGroup(layout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 59, Short.MAX_VALUE)
                                .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 171, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jComboBox4, javax.swing.GroupLayout.Alignment.TRAILING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jComboBox3, javax.swing.GroupLayout.Alignment.TRAILING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jComboBox5, javax.swing.GroupLayout.Alignment.TRAILING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 158, Short.MAX_VALUE)
                        .addComponent(addButton2)))
                .addGap(85, 85, 85)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 576, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(67, 67, 67))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(backButton1)
                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(65, 65, 65)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jComboBox5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(57, 57, 57)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1)
                            .addComponent(addButton2)))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 473, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(54, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
        new CustomerHomePage(userEmail).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_backButtonActionPerformed

    private void addButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addButton1ActionPerformed

    }//GEN-LAST:event_addButton1ActionPerformed

    private void clearButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButton2ActionPerformed

    }//GEN-LAST:event_clearButton2ActionPerformed

    private void backButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButton1ActionPerformed
        new CustomerHomePage(userEmail).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_backButton1ActionPerformed

    private void addButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addButton2ActionPerformed

        String serviceId = jComboBox3.getSelectedItem().toString().split(" - ")[0];
        String date = jComboBox4.getSelectedItem().toString();
        String time = jComboBox5.getSelectedItem().toString();
        String dateTime = date + " " + time;

        // duplicate checking
        if (isDuplicateBooking(
                currentUserId,
                serviceId,
                dateTime)) {

            JOptionPane.showMessageDialog(this,
                    "Duplicate booking detected!");

            return;
        }

        // save appointment
        String appointmentId = saveAppointment(serviceId, dateTime);

        if (appointmentId != null) {
            // =========================
            // Send notification
            // =========================
            NotificationService notificationService = new NotificationService();

            notificationService.sendToRole(
                    "COUNTER",
                    "New appointment booking request created: "
                    + appointmentId
            );
            JOptionPane.showMessageDialog(this,
                    "Appointment booked successfully!");
            loadAppointments();
        }       
        
    }//GEN-LAST:event_addButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        loadAppointments();
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addButton1;
    private javax.swing.JButton addButton2;
    private javax.swing.JButton backButton;
    private javax.swing.JButton backButton1;
    private javax.swing.JButton clearButton2;
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JComboBox<String> jComboBox4;
    private javax.swing.JComboBox<String> jComboBox5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
