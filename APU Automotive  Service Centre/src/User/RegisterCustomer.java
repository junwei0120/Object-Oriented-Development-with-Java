/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package User;
import java.io.*;
import java.util.regex.Pattern;
import javax.swing.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Pattern;
/**
 *
 * @author LIMJUNWEI
 */
public class RegisterCustomer extends javax.swing.JFrame {
    
    private static final String USERS_FILE_PATH = "src/TextFiles/users.txt";
    private static final String CUSTOMER_ROLE = "CUSTOMER";
    private static final String DEFAULT_STATUS = "INACTIVE";
    
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\d{10,11}$");
    private static final Pattern NAME_PATTERN = Pattern.compile("^[A-Za-z\\s]{2,50}$");
    
    private static final String FILE_HEADER = "ID,FULLNAME,USERNAME,EMAIL,PASSWORD,PHONE,STATUS,ROLE,CREATED_DATE";
    
    // Date formatters
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    
    private int mouseX, mouseY;

    public RegisterCustomer() {
        initComponents();
        initializeForm();
        setupPasswordToggleVisibility();
        enableDragging();
    }
    
    /**
    * Make the frame draggable by clicking and dragging anywhere on it
    */
    private void enableDragging() {
       // Add mouse listener to the main content pane
       addMouseListener(new java.awt.event.MouseAdapter() {
           public void mousePressed(java.awt.event.MouseEvent evt) {
               mouseX = evt.getX();
               mouseY = evt.getY();
           }
       });

       addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
           public void mouseDragged(java.awt.event.MouseEvent evt) {
               // Set new location based on mouse movement
               setLocation(evt.getXOnScreen() - mouseX, evt.getYOnScreen() - mouseY);
           }
       });
    }
    
    /**
     * Setup initial visibility for password toggle icons
     */
    private void setupPasswordToggleVisibility() {
        jLabel11.setVisible(false); // Hide password initially
    }
    
    private void initializeForm() {
        clearFields();
        jTextField4.requestFocus();
        initializeUsersFile();
    }
    
    private void initializeUsersFile() {
        File file = new File(USERS_FILE_PATH);
        File directory = file.getParentFile();
        
        if (!directory.exists()) {
            directory.mkdirs();
        }
        
        if (!file.exists()) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write(FILE_HEADER);
                writer.newLine();
            } catch (IOException e) {
                System.err.println("Error creating users file: " + e.getMessage());
            }
        }
    }
    
    private void clearFields() {
        jTextField4.setText("");
        jTextField1.setText("");
        jTextField2.setText("");
        jTextField3.setText("");
        jPasswordField1.setText("");
        jPasswordField2.setText("");
    }
    
    /**
     * Generate next user ID in format U01, U02, U03, etc.
     * @return Next available user ID (e.g., "U01", "U02", "U10", "U100")
     */
    private String generateNextId() {
        int maxNumber = 0;
        File file = new File(USERS_FILE_PATH);
        
        if (!file.exists()) {
            return "U01";
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean hasData = false;
            
            reader.readLine(); // Skip header
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                hasData = true;
                String[] data = line.split(",\\s*");
                
                if (data.length > 0) {
                    String currentId = data[0].trim();
                    
                    if (currentId.matches("^U\\d+$")) {
                        try {
                            int number = Integer.parseInt(currentId.substring(1));
                            if (number > maxNumber) {
                                maxNumber = number;
                            }
                        } catch (NumberFormatException e) {
                            System.err.println("Invalid ID format: " + currentId);
                        }
                    }
                }
            }
            
            if (!hasData) {
                return "U01";
            }
            
        } catch (IOException e) {
            System.err.println("Error reading IDs: " + e.getMessage());
            return "U01";
        }
        
        int nextNumber = maxNumber + 1;
        return String.format("U%02d", nextNumber);
    }
    
    private boolean validateInputs() {
        String fullName = jTextField4.getText().trim();
        String username = jTextField1.getText().trim();
        String email = jTextField2.getText().trim();
        String phone = jTextField3.getText().trim();
        String password = new String(jPasswordField1.getPassword()).trim();
        String confirmPassword = new String(jPasswordField2.getPassword()).trim();
        
        if (fullName.isEmpty() || username.isEmpty() || email.isEmpty() || 
            phone.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields!", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        if (!NAME_PATTERN.matcher(fullName).matches()) {
            JOptionPane.showMessageDialog(this, "Please enter a valid full name (2-50 letters only)!", "Invalid Name", JOptionPane.WARNING_MESSAGE);
            jTextField4.requestFocus();
            return false;
        }
        
        if (username.length() < 3 || !username.matches("^[A-Za-z0-9_]+$")) {
            JOptionPane.showMessageDialog(this, "Username must be at least 3 characters and contain only letters, numbers, and underscores!", "Invalid Username", JOptionPane.WARNING_MESSAGE);
            jTextField1.requestFocus();
            return false;
        }
        
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address!", "Invalid Email", JOptionPane.WARNING_MESSAGE);
            jTextField2.requestFocus();
            return false;
        }
        
        if (isEmailExists(email)) {
            JOptionPane.showMessageDialog(this, "This email is already registered!", "Email Exists", JOptionPane.ERROR_MESSAGE);
            jTextField2.requestFocus();
            return false;
        }
        
        if (!PHONE_PATTERN.matcher(phone).matches()) {
            JOptionPane.showMessageDialog(this, "Please enter a valid phone number (10-11 digits)!", "Invalid Phone Number", JOptionPane.WARNING_MESSAGE);
            jTextField3.requestFocus();
            return false;
        }
        
        if (!isValidPassword(password)) {
            JOptionPane.showMessageDialog(this, 
                "Password must be at least 6 characters long and contain:\n" +
                "- At least 1 uppercase letter\n- At least 1 lowercase letter\n" +
                "- At least 1 digit\n- At least 1 special character (!@#$%^&*)", 
                "Weak Password", JOptionPane.WARNING_MESSAGE);
            jPasswordField1.requestFocus();
            return false;
        }
        
        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!", "Password Mismatch", JOptionPane.WARNING_MESSAGE);
            jPasswordField2.requestFocus();
            return false;
        }
        
        return true;
    }
    
    private boolean isValidPassword(String password) {
        if (password.length() < 6) return false;
        
        boolean hasUpper = false, hasLower = false, hasDigit = false, hasSpecial = false;
        
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if ("!@#$%^&*".indexOf(c) >= 0) hasSpecial = true;
        }
        
        return hasUpper && hasLower && hasDigit && hasSpecial;
    }
    
    private boolean isEmailExists(String email) {
        File file = new File(USERS_FILE_PATH);
        if (!file.exists()) return false;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            reader.readLine(); // Skip header
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                String[] data = line.split(",\\s*");
                if (data.length > 3) {
                    String storedEmail = data[3].trim();
                    if (storedEmail.equalsIgnoreCase(email)) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error checking email: " + e.getMessage());
        }
        return false;
    }
    
    /**
     * Get current formatted date
     * @return Formatted date string (e.g., "29-03-2026" or "29-03-2026 14:30:00")
     */
    private String getFormattedDate(boolean includeTime) {
        LocalDateTime now = LocalDateTime.now();
        if (includeTime) {
            return now.format(DATE_TIME_FORMATTER);
        } else {
            return now.format(DATE_FORMATTER);
        }
    }
    
    private boolean saveUserToFile(String verificationCode) {
        String userId = generateNextId();
        String fullName = jTextField4.getText().trim().toUpperCase(); // Convert to uppercase for consistency
        String username = jTextField1.getText().trim();
        String email = jTextField2.getText().trim();
        String phone = jTextField3.getText().trim();
        String password = new String(jPasswordField1.getPassword()).trim();
        String createdDate = getFormattedDate(true); // Use format like "29-03-2026 14:30:00"
        
        // Format: ID,FULLNAME,USERNAME,EMAIL,PASSWORD,PHONE,STATUS,ROLE,CREATED_DATE
        String userRecord = String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s",
            userId, fullName, username, email, password, phone, 
            DEFAULT_STATUS, CUSTOMER_ROLE, createdDate);
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USERS_FILE_PATH, true))) {
            writer.write(userRecord);
            writer.newLine();
            
            // Store verification code
            EmailVerification.storeVerificationCode(email, verificationCode);
            
            System.out.println("User registered with ID: " + userId + " on " + createdDate);
            return true;
        } catch (IOException e) {
            System.err.println("Error saving user: " + e.getMessage());
            return false;
        }
    }
    
    private void handleRegistration() {
        if (!validateInputs()) {
            return;
        }
        
        String email = jTextField2.getText().trim();
        String username = jTextField1.getText().trim();
        String verificationCode = EmailService.generateVerificationCode();
        
        // Show loading indicator
        JDialog loadingDialog = new JDialog(this, "Processing", true);
        JLabel loadingLabel = new JLabel(" Sending verification email...", JLabel.CENTER);
        loadingDialog.add(loadingLabel);
        loadingDialog.setSize(200, 100);
        loadingDialog.setLocationRelativeTo(this);
        
        // Send email in background thread
        SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return EmailService.sendVerificationEmail(email, username, verificationCode);
            }
            
            @Override
            protected void done() {
                loadingDialog.dispose();
                
                try {
                    boolean emailSent = get();
                    
                    if (emailSent) {
                        if (saveUserToFile(verificationCode)) {
                            JOptionPane.showMessageDialog(RegisterCustomer.this, 
                                "Registration Successful!\n\n" +
                                "A verification email has been sent to:\n" + email + "\n\n" +
                                "Please check your inbox and verify your email to activate your account.\n\n" +
                                "Note: The verification code expires in 24 hours.",
                                "Registration Success", 
                                JOptionPane.INFORMATION_MESSAGE);
                            
                            // Show verification dialog
                            EmailVerificationDialog verifyDialog = new EmailVerificationDialog(
                                RegisterCustomer.this, email, verificationCode);
                            verifyDialog.setVisible(true);
                            
                            // Close registration window
                            RegisterCustomer.this.dispose();
                        } else {
                            JOptionPane.showMessageDialog(RegisterCustomer.this, 
                                "Registration failed! Please try again.",
                                "Registration Error", 
                                JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(RegisterCustomer.this, 
                            "Failed to send verification email.\n" +
                            "Please check your email address and try again.\n\n" +
                            "If the problem persists, please contact support.",
                            "Email Error", 
                            JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(RegisterCustomer.this, 
                        "An error occurred: " + ex.getMessage(),
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        
        worker.execute();
        loadingDialog.setVisible(true);
    }
    
    private void handleCancel() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to cancel registration?",
            "Confirm Cancel",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            new TestLogIn().setVisible(true);
            this.dispose();
        }
    }
    
    private void togglePasswordVisibility(boolean show) {
        if (show) {
            jPasswordField1.setEchoChar((char) 0); // Show plain text
            jPasswordField2.setEchoChar((char) 0); // Show plain text
            jLabel10.setVisible(false);
            jLabel11.setVisible(true);
        } else {
            jPasswordField1.setEchoChar('*'); // Hide password
            jPasswordField2.setEchoChar('*'); // Hide password
            jLabel10.setVisible(true);
            jLabel11.setVisible(false);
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

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jPasswordField1 = new javax.swing.JPasswordField();
        jPasswordField2 = new javax.swing.JPasswordField();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jTextField4 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setAutoscrolls(true);
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Register Customer");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 30, -1, -1));

        jLabel2.setText("Username:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, -1, -1));

        jLabel3.setText("Email Address:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 90, -1));

        jLabel4.setText("Password:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, 59, -1));

        jLabel5.setText("Confirm Password:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 290, -1, -1));

        jLabel6.setText("Phone Number:");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 190, 90, -1));

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jPanel1.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, 191, -1));

        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
            }
        });
        jPanel1.add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 191, -1));

        jTextField3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField3ActionPerformed(evt);
            }
        });
        jPanel1.add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, 191, -1));

        jPasswordField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jPasswordField1ActionPerformed(evt);
            }
        });
        jPanel1.add(jPasswordField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, 191, -1));

        jPasswordField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jPasswordField2ActionPerformed(evt);
            }
        });
        jPanel1.add(jPasswordField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 310, 191, -1));

        jButton3.setText("Cancel");
        jButton3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton3MouseClicked(evt);
            }
        });
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 370, 191, -1));

        jButton4.setText("Register");
        jButton4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 340, 191, -1));

        jTextField4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField4ActionPerformed(evt);
            }
        });
        jPanel1.add(jTextField4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 191, -1));

        jLabel7.setText("Full Name:");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, -1, -1));

        jLabel11.setText("HIDE");
        jLabel11.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel11MouseClicked(evt);
            }
        });
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 240, -1, -1));

        jLabel10.setText("SHOW");
        jLabel10.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel10.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel10MouseClicked(evt);
            }
        });
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 240, -1, -1));

        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 8)); // NOI18N
        jButton1.setText("Back");
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 50, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 240, 400));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jPasswordField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jPasswordField1ActionPerformed

    }//GEN-LAST:event_jPasswordField1ActionPerformed

    private void jPasswordField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jPasswordField2ActionPerformed

    }//GEN-LAST:event_jPasswordField2ActionPerformed

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed

    }//GEN-LAST:event_jTextField3ActionPerformed

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        handleCancel();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        handleRegistration();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jTextField4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField4ActionPerformed

    private void jButton3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton3MouseClicked
        handleCancel();
    }//GEN-LAST:event_jButton3MouseClicked

    private void jLabel10MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel10MouseClicked
        togglePasswordVisibility(true);
    }//GEN-LAST:event_jLabel10MouseClicked

    private void jLabel11MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel11MouseClicked
        togglePasswordVisibility(false);
    }//GEN-LAST:event_jLabel11MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        TestLogIn login = new TestLogIn();
        login.setVisible(true);
        this.dispose();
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
            java.util.logging.Logger.getLogger(TestLogIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TestLogIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TestLogIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TestLogIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RegisterCustomer().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JPasswordField jPasswordField2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    // End of variables declaration//GEN-END:variables
}
