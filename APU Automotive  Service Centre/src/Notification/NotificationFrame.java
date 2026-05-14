package Notification;

public class NotificationFrame extends javax.swing.JFrame {
    private NotificationListener listener;
    private String role;
    private String userEmail;
    private NotificationService service;
    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(NotificationFrame.class.getName());

    // OOP: Encapsulation (store userEmail and role inside class)
    public NotificationFrame(String userEmail, String role, NotificationListener listener) {
        this.userEmail = userEmail;
        this.role = role;
        this.listener = listener;
        this.service = new NotificationService();
        initComponents();
        loadTable();
    }

    // =========================
    // Load Notifications Table
    // =========================
    // OOP: Abstraction (delegates logic to service layer)
    private void loadTable() {

        String[] columnNames = {"ID", "Message", "Type", "Status", "Date"};

        javax.swing.table.DefaultTableModel model =
                new javax.swing.table.DefaultTableModel(columnNames, 0) {
                    @Override
                    public boolean isCellEditable(int row, int column) {
                        return false;
                    }
                };

        // ✅ NEW: unified filtering (NO userId, NO manager special case)
        java.util.List<Notification> list =
                service.getNotifications(userEmail, role);

        for (Notification n : list) {
            Object[] row = {
                n.getNotificationId(),
                n.getMessage(),
                n.getType(),
                n.getStatus(),
                n.getDateTime()
            };
            model.addRow(row);
        }

        jTable1.setModel(model);
    }

    // =========================
    // Get Selected Row
    // =========================
    private String getSelectedNotificationId() {

        int selectedRow = jTable1.getSelectedRow();

        if (selectedRow == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a notification.");
            return null;
        }

        return jTable1.getValueAt(selectedRow, 0).toString();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        markAsReadButton = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();
        refreshButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();

        jButton1.setText("jButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel1.setText("Notifications");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

        markAsReadButton.setText("Mark as Read");
        markAsReadButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                markAsReadButtonActionPerformed(evt);
            }
        });

        deleteButton.setText("Delete");
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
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
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(650, 650, 650)
                        .addComponent(markAsReadButton)
                        .addGap(32, 32, 32)
                        .addComponent(deleteButton)
                        .addGap(53, 53, 53)
                        .addComponent(refreshButton)
                        .addGap(38, 38, 38)
                        .addComponent(backButton))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(724, 724, 724)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1491, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(50, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 413, Short.MAX_VALUE)
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(markAsReadButton)
                    .addComponent(deleteButton)
                    .addComponent(refreshButton)
                    .addComponent(backButton))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    //=============
    //Delete Button
    //==============
    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
        String id = getSelectedNotificationId();

    if (id != null) {

        int confirm = javax.swing.JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this notification?",
                "Confirm Delete",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            service.deleteNotification(id);
            loadTable(); // refresh table after deletion
        }
    }
    }//GEN-LAST:event_deleteButtonActionPerformed

    
    //====================
    //Mark as Read button
    //====================
    private void markAsReadButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_markAsReadButtonActionPerformed
    String id = getSelectedNotificationId();

    if (id != null) {
        service.markAsRead(id);
        loadTable(); // refresh
    }
    
    }//GEN-LAST:event_markAsReadButtonActionPerformed

    //===============
    //Refresh button
    //===============
    private void refreshButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshButtonActionPerformed
    loadTable();
    }//GEN-LAST:event_refreshButtonActionPerformed
    
    //============
    //Back button
    //============
    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
    if (listener != null) {
        listener.onNotificationUpdated(); // 🔥 notify homepage
    }

    this.dispose();
    }//GEN-LAST:event_backButtonActionPerformed


    public static void main(String args[]) {

        // Counter test (sees broadcast)
       //new NotificationFrame("counter@gmail.com", "COUNTER", null).setVisible(true);

        //Technician test
         //new NotificationFrame("tech@gmail.com", "TECHNICIAN").setVisible(true);

        // Customer test
        //new NotificationFrame("cust@gmail.com", "CUSTOMER").setVisible(true);
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backButton;
    private javax.swing.JButton deleteButton;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton markAsReadButton;
    private javax.swing.JButton refreshButton;
    // End of variables declaration//GEN-END:variables
}
