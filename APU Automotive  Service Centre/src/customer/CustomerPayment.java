/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package customer;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author User
 */
public class CustomerPayment extends javax.swing.JFrame {
    private String userEmail;

    /**
     * Creates new form CustomerPayment
     */
    public CustomerPayment(String email) {
        this.userEmail = email;
        initComponents();
        loadCompletedAppointments();
    }
    
    private List<String[]> getCustomerCompletedAppointments(String email) {

    List<String[]> list = new ArrayList<>();
    String userId = getUserIdByEmail(email);

    try (BufferedReader reader =
            new BufferedReader(new FileReader("src/TextFiles/appointments.txt"))) {

        reader.readLine(); // skip header

        String line;

        while ((line = reader.readLine()) != null) {

            String[] parts = line.split(",", -1);

            if (parts.length < 9) {
                continue;
            }

            String appointmentId = parts[0];
            String customerId = parts[1];
            String serviceId = parts[2];
            String appointmentStatus = parts[6]; // ✅ 正确

            // 🔥 only completed appointment
            if (!"Completed".equalsIgnoreCase(appointmentStatus.trim())) {
                continue;
            }

            // 🔥 only current user
            if (!customerId.equals(userId.trim())) {
                continue;
            }

            String serviceName = getServiceNameById(serviceId);

            list.add(new String[]{
                appointmentId,
                serviceId, // ✅ 加这个
                serviceName,
                appointmentStatus
            });
        }

    } catch (Exception e) {
        System.out.println("Error loading appointments.");
    }

    return list;
}
    
    private String getServiceNameById(String serviceId) {

    try (BufferedReader reader =
            new BufferedReader(new FileReader("src/TextFiles/services.txt"))) {

        String line;
        reader.readLine();

        while ((line = reader.readLine()) != null) {

            String[] parts = line.split(",");

            if (parts[0].trim().equals(serviceId)) {
                return parts[1];
            }
        }

    } catch (Exception e) {
        System.out.println("Error finding service.");
    }

    return "Unknown Service";
}
    
    private void loadCompletedAppointments() {

        String[] columns = {
            "Appointment ID",
            "Service",
            "Price",
            "Status"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        List<String[]> data = getCustomerCompletedAppointments(userEmail);

        for (String[] row : data) {

            String appointmentId = row[0];
            String serviceId = row[1];   // ✅ 正确
            String serviceName = row[2];
            String status = row[3];

            double price = getServicePriceById(serviceId);

            model.addRow(new Object[]{
                appointmentId,
                serviceName,
                price,
                status
            });
        }

        jTable1.setModel(model);
    }
    
    
    private String getUserIdByEmail(String email) {

    try (BufferedReader reader =
            new BufferedReader(new FileReader("src/TextFiles/users.txt"))) {

        String line;
        reader.readLine();

        while ((line = reader.readLine()) != null) {

            String[] parts = line.split(",");

            if (parts[3].equalsIgnoreCase(email.trim())) {
                return parts[0];
            }
        }

    } catch (Exception e) {
        System.out.println("Error finding user ID.");
    }

    return null;
}
    
    private double getServicePriceById(String serviceId) {

        try (BufferedReader reader
                = new BufferedReader(new FileReader("src/TextFiles/services.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",", -1);

                if (parts.length < 5) {
                    continue;
                }

                if (parts[0].equals(serviceId)) {

                    return Double.parseDouble(parts[4]); // 🔥
                }
            }

        } catch (Exception e) {
            System.out.println("Error finding service price.");
        }

        return 0.0;
    }
    
    private void updateAppointmentStatus(String appointmentId) {

        String filePath = "src/TextFiles/appointments.txt";
        List<String> lines = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",", -1);

                if (parts.length >= 9 && parts[0].equals(appointmentId)) {

                    // 🔥 改 status
                    parts[6] = "Payment Pending";

                    // 🔥 更新 updatedAt（可选）
                    parts[8] = java.time.LocalDateTime.now()
                            .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

                    line = String.join(",", parts);
                }

                lines.add(line);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Read error.");
            return;
        }

        // 🔥 覆盖写回
        try (java.io.BufferedWriter writer
                = new java.io.BufferedWriter(new java.io.FileWriter(filePath))) {

            for (String l : lines) {
                writer.write(l);
                writer.newLine();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Write error.");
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

        jLabel1 = new javax.swing.JLabel();
        payButton1 = new javax.swing.JButton();
        titleLabel = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        backButton = new javax.swing.JButton();

        jLabel1.setText("jLabel1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        payButton1.setText("Make Payment");
        payButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payButton1ActionPerformed(evt);
            }
        });

        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        titleLabel.setText("Payment");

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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(56, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 646, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(54, 54, 54))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(84, 84, 84)
                .addComponent(backButton)
                .addGap(184, 184, 184)
                .addComponent(titleLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(payButton1)
                .addGap(67, 67, 67))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(payButton1)
                    .addComponent(titleLabel)
                    .addComponent(backButton))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 379, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(31, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
        new CustomerHomePage(userEmail).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_backButtonActionPerformed

    private void payButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payButton1ActionPerformed
        
        int selectedRow = jTable1.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an appointment.");
            return;
        }

        String appointmentId = jTable1.getValueAt(selectedRow, 0).toString();
        String status = jTable1.getValueAt(selectedRow, 3).toString();

        // 🔥 防重复
        if (!"Completed".equalsIgnoreCase(status)) {
            JOptionPane.showMessageDialog(this, "Already paid or pending.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Confirm payment?",
                "Payment",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // 🔥 记录 payment
        double price = Double.parseDouble(jTable1.getValueAt(selectedRow, 2).toString());
        savePayment(appointmentId, price);

        // 🔥 更新 status
        updateAppointmentStatus(appointmentId);

        JOptionPane.showMessageDialog(this, "Payment submitted!");

        loadCompletedAppointments();
    }
    
    private String generatePaymentId() {

        int max = 0;

        try (BufferedReader reader = new BufferedReader(
                new FileReader("src/TextFiles/payments.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");

                if (parts.length < 1) {
                    continue;
                }

                String id = parts[0].trim();

                if (id.startsWith("P")) {

                    try {
                        int num = Integer.parseInt(id.substring(1));

                        if (num > max) {
                            max = num;
                        }

                    } catch (NumberFormatException e) {
                        // skip invalid ID，例如 PABC
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Payment ID generation error");
        }

        return String.format("P%03d", max + 1);
    }
    
    private void savePayment(String appointmentId, double amount) {

        String paymentFile = "src/TextFiles/payments.txt";
        String customerId = getUserIdByEmail(userEmail);

        try (java.io.BufferedWriter writer
                = new java.io.BufferedWriter(new java.io.FileWriter(paymentFile, true))) {

            String paymentId = generatePaymentId();

            String paymentDate = java.time.LocalDateTime.now()
                    .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

            writer.write(
                    paymentId + ","
                    + appointmentId + ","
                    + customerId + ","
                    + "Pending,"
                    + // 🔥 初始状态
                    amount + ","
                    + paymentDate
            );

            writer.newLine();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error saving payment.");
        }
        
    
        
    }//GEN-LAST:event_payButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton payButton1;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
