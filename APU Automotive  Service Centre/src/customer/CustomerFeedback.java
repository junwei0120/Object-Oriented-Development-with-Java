/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package customer;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class CustomerFeedback extends javax.swing.JFrame {
    
    private String userEmail;

    public CustomerFeedback(String email) {
        this.userEmail = email;
        initComponents();
        loadCustomerFeedback(email);
    }
    
    private List<String[]> getCustomerFeedback(String email) {

        List<String[]> list = new ArrayList<>();
        String userId = getUserIdByEmail(email);

        try (BufferedReader reader
                = new BufferedReader(new FileReader("src/TextFiles/appointments.txt"))) {

            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length < 9) {
                    continue;
                }

                String appointmentId = parts[0];
                String customerId = parts[1];
                String serviceId = parts[2];
                String status = parts[6];

                // 🔥 ONLY COMPLETED
                if (!status.equalsIgnoreCase("Completed")) {
                    continue;
                }

                // 🔥 only current user
                if (!customerId.equals(userId)) {
                    continue;
                }

                String[] feedback = getFeedbackByAppointment(appointmentId);
                String serviceName = getServiceNameById(serviceId);

                list.add(new String[]{
                    appointmentId,
                    serviceName,
                    status,
                    feedback[0] // comment
                });
            }

        } catch (Exception e) {
            System.out.println("Error loading feedback.");
        }

        return list;
    }
    
    private String getUserIdByEmail(String email) {

        try (BufferedReader reader
                = new BufferedReader(new FileReader("src/TextFiles/users.txt"))) {

            String line;
            reader.readLine(); // skip header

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
    
    private void loadCustomerFeedback(String email) {

        String[] columns = {"Appointment ID", "Service", "Status", "Comment"};

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        List<String[]> data = getCustomerFeedback(email);

        for (String[] row : data) {
            model.addRow(row);
        }

        jTable1.setModel(model);
        
    }

    private String[] getFeedbackByAppointment(String appointmentId) {

        try (BufferedReader reader
                = new BufferedReader(new FileReader("src/TextFiles/appointment_feedback.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",",4);

                if (parts.length < 3) {
                    continue;
                }

                // ✅ 正确：用 index 0
                if (parts[0].equals(appointmentId)) {

                    return new String[]{
                        parts[2] // ✅ comment = "good"
                    };
                }
            }

        } catch (Exception e) {
            System.out.println("Error reading feedback.");
        }

        return new String[]{"No feedback"};
    }
    
    private String getServiceNameById(String serviceId) {

        try (BufferedReader reader
                = new BufferedReader(new FileReader("src/TextFiles/services.txt"))) {

            String line;
            reader.readLine(); // skip header

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts[0].trim().equals(serviceId)) {
                    return parts[1]; // service name
                }
            }

        } catch (Exception e) {
            System.out.println("Error finding service.");
        }

        return "Unknown Service";
    }

    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        backButton = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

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

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setText("SERVICE FEEDBACK");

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
                .addGap(37, 37, 37)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 769, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(41, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(backButton)
                .addGap(258, 258, 258)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addGap(63, 63, 63))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(backButton)
                            .addComponent(jLabel9)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButton1)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 473, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(45, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
       new CustomerHomePage(userEmail).setVisible(true);
       this.dispose();
    }//GEN-LAST:event_backButtonActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        loadCustomerFeedback(userEmail);
    }//GEN-LAST:event_jButton1ActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(CustomerHistory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CustomerHistory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CustomerHistory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CustomerHistory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backButton;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables

}
