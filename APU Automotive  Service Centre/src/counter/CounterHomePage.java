package counter;

public class CounterHomePage extends javax.swing.JFrame implements Notification.NotificationListener{
    @Override
    public void onNotificationUpdated() {
        updateNotificationCount();
    }
    private String userEmail;
    private Notification.NotificationService service;

    public CounterHomePage(String email) {
        this.userEmail = email;
        this.service = new Notification.NotificationService();
        initComponents();
        updateNotificationCount();
    }
    
    // Count unread notifications (Process)
    private int getUnreadCount() {

        java.util.List<Notification.Notification> list =
                service.getNotifications(userEmail, "COUNTER");

        int count = 0;

        for (Notification.Notification n : list) {
            if ("Unread".equalsIgnoreCase(n.getStatus())) {
                count++;
            }
        }

        return count;
    }
    
    // Update button text (Output)
    private void updateNotificationCount() {

        int count = getUnreadCount();

        notificationButton.setText("🔔 Notifications (" + count + ")");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        notificationButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        notificationButton.setText("🔔 Notifications (0)");
        notificationButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                notificationButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 269, Short.MAX_VALUE)
                .addComponent(notificationButton))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(notificationButton)
                .addGap(0, 277, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void notificationButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_notificationButtonActionPerformed
    new Notification.NotificationFrame(userEmail, "COUNTER", this).setVisible(true);
    }//GEN-LAST:event_notificationButtonActionPerformed
    // =========================
    // TEST MAIN
    // =========================
    public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(() -> {
        new CounterHomePage("counter@gmail.com").setVisible(true);
    });
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton notificationButton;
    // End of variables declaration//GEN-END:variables
}
