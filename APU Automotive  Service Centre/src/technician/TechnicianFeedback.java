
package technician;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.io.FileNotFoundException;

public class TechnicianFeedback extends javax.swing.JFrame {
    
    private final String APPOINTMENT_FILE =
            "src/TextFiles/appointments.txt";

    private final String FEEDBACK_FILE =
            "src/TextFiles/StaffTechnicianFeedback.txt";

    private final String USERS_FILE =
            "src/TextFiles/users.txt";

    private final String REPLY_FILE =
            "src/TextFiles/feedback_reply.txt";

    private String userEmail;
    private String technicianId;

    public TechnicianFeedback(String email) {

        this.userEmail = email;

        initComponents();

        technicianId = getTechnicianIdByEmail(userEmail);

        loadFeedbackTable();
    }

    // LOAD TABLE

    private void loadFeedbackTable() {

        String[] columns = {
            "Feedback ID",
            "Appointment ID",
            "Rating",
            "Comment",
            "Reply"
        };

        DefaultTableModel model =
                new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        List<String> technicianAppointments =
                getTechnicianAppointmentIds();

        try (BufferedReader reader =
                new BufferedReader(
                        new FileReader(FEEDBACK_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length < 4) {
                    continue;
                }

                String feedbackId = parts[0];
                String appointmentId = parts[1];
                String rating = parts[2];
                
                String comment = "";

                for (int i = 3; i < parts.length; i++) {

                    comment += parts[i];

                    if (i != parts.length - 1) {
                        comment += ",";
                    }
                }

                if (technicianAppointments.contains(appointmentId)) {

                    String reply =
                            getReplyByFeedbackId(feedbackId);

                    Object[] row = {
                        feedbackId,
                        appointmentId,
                        rating,
                        comment,
                        reply
                    };
                    model.addRow(row);
                }
            }

        }  catch (Exception e) {

            System.out.println("Error loading feedback: "
                    + e.getMessage());

        }
        
        feedbackTable.setModel(model);
    }

    // GET TECHNICIAN APPOINTMENTS

    private List<String> getTechnicianAppointmentIds() {

        List<String> list = new ArrayList<>();

        try (BufferedReader reader =
                new BufferedReader(
                        new FileReader(APPOINTMENT_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length < 6) {
                    continue;
                }

                String appointmentId = parts[0];
                String assignedTechnician = parts[3];

                if (assignedTechnician.equals(technicianId)) {

                    list.add(appointmentId);
                }
            }
        } catch (Exception e) {

            System.out.println("Error reading appointments.");
        }
        return list;
    }

    // GET TECHNICIAN ID

    private String getTechnicianIdByEmail(String email) {

        try (BufferedReader reader =
                new BufferedReader(
                        new FileReader(USERS_FILE))) {

            String line = reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts[3].equalsIgnoreCase(email)) {

                    return parts[0];
                }
            }

        } catch (Exception e) {

            System.out.println("Error finding technician ID.");
        }
        return null;
    }

    // GET REPLY

    private String getReplyByFeedbackId(String feedbackId) {

    try (BufferedReader reader =
            new BufferedReader(
                    new FileReader(REPLY_FILE))) {

        String line;

        while ((line = reader.readLine()) != null) {

            String[] parts = line.split(",");

            if (parts.length < 3) {
                continue;
            }

            if (parts[1].equals(feedbackId)) {

                return parts[2];
            }
        }

    } catch (FileNotFoundException e) {

        return "-";

    } catch (Exception e) {

        System.out.println("Error reading replies.");
    }

    return "-";
}

    private String getAppointmentIdByFeedbackId(String feedbackId) {

    try (BufferedReader reader =
            new BufferedReader(
                    new FileReader(FEEDBACK_FILE))) {

        String line;

        while ((line = reader.readLine()) != null) {

            String[] parts = line.split(",");

            if (parts[0].equals(feedbackId)) {

                return parts[1];
            }
        }

    } catch (Exception e) {

        System.out.println("Error finding appointment.");
    }

    return null;
}
    
    private String getCustomerIdByAppointmentId(String appointmentId) {

    try (BufferedReader reader =
            new BufferedReader(
                    new FileReader(APPOINTMENT_FILE))) {

        String line;

        while ((line = reader.readLine()) != null) {

            String[] parts = line.split(",");

            if (parts[0].equals(appointmentId)) {

                return parts[1];
            }
        }

    } catch (Exception e) {

        System.out.println("Error finding customer.");
    }

    return null;
}
    
    private String getEmailByUserId(String userId) {

    try (BufferedReader reader =
            new BufferedReader(
                    new FileReader(USERS_FILE))) {

        String line = reader.readLine();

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
    // GENERATE REPLY ID

    private String generateReplyId() {

        int max = 0;

        try (BufferedReader reader =
                new BufferedReader(
                        new FileReader(REPLY_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                String id = parts[0];

                int num =
                        Integer.parseInt(id.substring(1));

                if (num > max) {
                    max = num;
                }
            }

        } catch (Exception e) {

        }

        return String.format("R%03d", max + 1);
    }

    // SAVE REPLY

    private void saveReply(String feedbackId,
                           String replyMessage) {

        try (BufferedWriter writer =
                new BufferedWriter(
                        new FileWriter(REPLY_FILE, true))) {

            replyMessage = replyMessage.replace(",", ";");
            
            String replyId = generateReplyId();

            writer.write(replyId + ","
                    + feedbackId + ","
                    + replyMessage);

            writer.newLine();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error saving reply.");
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

        jScrollPane1 = new javax.swing.JScrollPane();
        feedbackTable = new javax.swing.JTable();
        titleLabel = new javax.swing.JLabel();
        replyButton = new javax.swing.JButton();
        refreshButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        feedbackTable.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(feedbackTable);

        titleLabel.setText("Technician Feedback");

        replyButton.setText("Reply Feedback");
        replyButton.addActionListener(this::replyButtonActionPerformed);

        refreshButton.setText("Refresh");
        refreshButton.addActionListener(this::refreshButtonActionPerformed);

        backButton.setText("Back");
        backButton.addActionListener(this::backButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 666, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(283, 283, 283)
                        .addComponent(titleLabel)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(replyButton)
                .addGap(18, 18, 18)
                .addComponent(refreshButton)
                .addGap(18, 18, 18)
                .addComponent(backButton)
                .addGap(44, 44, 44))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(titleLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 338, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(replyButton)
                    .addComponent(refreshButton)
                    .addComponent(backButton))
                .addGap(54, 54, 54))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
        new TechnicianHomePage(userEmail)
                .setVisible(true);

        this.dispose();
    }//GEN-LAST:event_backButtonActionPerformed

    private void refreshButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshButtonActionPerformed
        loadFeedbackTable();
    }//GEN-LAST:event_refreshButtonActionPerformed

    private void replyButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_replyButtonActionPerformed
        int selectedRow =
                feedbackTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(this,
                    "Please select feedback.");

            return;
        }

        String feedbackId =
                feedbackTable.getValueAt(
                        selectedRow, 0).toString();

        String existingReply =
                feedbackTable.getValueAt(
                        selectedRow, 4).toString();

        if (!existingReply.equals("-")) {

            JOptionPane.showMessageDialog(this,
                    "Feedback already replied.");

            return;
        }

        String reply =
                JOptionPane.showInputDialog(
                        this,
                        "Enter your reply:");

        if (reply == null || reply.trim().isEmpty()) {

            return;
        }

        saveReply(feedbackId, reply);

                String appointmentId =
                getAppointmentIdByFeedbackId(feedbackId);

        String customerId =
                getCustomerIdByAppointmentId(appointmentId);

        String customerEmail =
                getEmailByUserId(customerId);

        Notification.NotificationService service =
                new Notification.NotificationService();

        service.sendToUser(
                customerEmail,
                "CUSTOMER",
                appointmentId,
                "Technician replied to your feedback for appointment "
                        + appointmentId,
                "FEEDBACK_REPLY"
        );

        JOptionPane.showMessageDialog(this,
                "Reply saved successfully.");

        loadFeedbackTable();
    }//GEN-LAST:event_replyButtonActionPerformed

   public static void main(String args[]) {

    java.awt.EventQueue.invokeLater(
        new Runnable() {

            public void run() {

                new TechnicianFeedback(
                        "test1@gmail.com")
                        .setVisible(true);
            }
        }
    );
}
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backButton;
    private javax.swing.JTable feedbackTable;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton refreshButton;
    private javax.swing.JButton replyButton;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
