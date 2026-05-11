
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

public class TechnicianViewComments extends javax.swing.JFrame {
    
    private final String APPOINTMENT_FILE =
            "src/TextFiles/appointments.txt";

    private final String COMMENT_FILE =
            "src/TextFiles/StaffTechnicianFeedback.txt";

    private final String USERS_FILE =
            "src/TextFiles/users.txt";


    private String userEmail;
    private String technicianId;

    public TechnicianViewComments(String email) {

        this.userEmail = email;

        initComponents();

        technicianId = getTechnicianIdByEmail(userEmail);

        loadCommentTable();
    }

    // LOAD TABLE

    private void loadCommentTable() {

    String[] columns = {
        "Comment ID",
        "Appointment ID",
        "Customer ID",
        "Rating",
        "Comment",
        "Created At"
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
                    new FileReader(COMMENT_FILE))) {

        String line;

        while ((line = reader.readLine()) != null) {

            String[] parts = line.split(",");

            if (parts.length < 6) {
                continue;
            }

            String commentId = parts[0];
            String appointmentId = parts[1];
            String rating = parts[4];
            String comment = parts[5];

            // only show technician's appointments
            if (!technicianAppointments.contains(appointmentId)) {
                continue;
            }

            // get customer id from appointment file
            String customerId =
                    getCustomerIdByAppointmentId(
                            appointmentId);

            // customer module does not save created_at
            String createdAt = "-";

            Object[] row = {
                commentId,
                appointmentId,
                customerId,
                rating,
                comment,
                createdAt
            };

            model.addRow(row);
        }

    } catch (Exception e) {

        System.out.println(
                "Error loading comments: "
                + e.getMessage());
    }

    commentTable.setModel(model);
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

//    GET CUSTOMER ID
        private String getCustomerIdByAppointmentId(
            String appointmentId) {

        try (BufferedReader reader =
                new BufferedReader(
                        new FileReader(APPOINTMENT_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length < 2) {
                    continue;
                }

                if (parts[0].equals(appointmentId)) {

                    return parts[1];
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Error finding customer ID.");
        }

        return "-";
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

    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        commentTable = new javax.swing.JTable();
        titleLabel = new javax.swing.JLabel();
        refreshButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        commentTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4", "Title 5", "Title 6"
            }
        ));
        jScrollPane1.setViewportView(commentTable);

        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        titleLabel.setText("View Customer Comments");

        refreshButton.setText("Refresh");
        refreshButton.addActionListener(this::refreshButtonActionPerformed);

        backButton.setText("Back");
        backButton.addActionListener(this::backButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(titleLabel)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 666, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(refreshButton)
                .addGap(18, 18, 18)
                .addComponent(backButton)
                .addGap(44, 44, 44))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titleLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 338, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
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
        loadCommentTable();
    }//GEN-LAST:event_refreshButtonActionPerformed

   public static void main(String args[]) {

    java.awt.EventQueue.invokeLater(new Runnable() {

            public void run() {

                new TechnicianViewComments(
                        "test1@gmail.com")
                        .setVisible(true);
            }
        }
    );
}
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backButton;
    private javax.swing.JTable commentTable;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton refreshButton;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
