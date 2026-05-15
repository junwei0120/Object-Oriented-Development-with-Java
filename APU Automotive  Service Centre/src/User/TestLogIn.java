/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package User;

import counter.CounterHomePage;
import customer.CustomerHomePage;
import java.io.*;
import javax.swing.*;
import manager.ManagerMainPage;
import technician.TechnicianHomePage;

// testing
//test
// Enum for login status - more type-safe than using strings or integers
enum LoginStatus {
    SUCCESS,
    EMAIL_NOT_FOUND,
    WRONG_PASSWORD,
    INACTIVE,
    WRONG_ROLE,
    EMPTY_FIELDS,
    FILE_ERROR
}

public class TestLogIn extends javax.swing.JFrame {
    private ButtonGroup roleButtonGroup = new ButtonGroup();
    private int mouseX, mouseY;

    
    // Constants for better maintainability
    private static final String USERS_FILE_PATH = "src/TextFiles/users.txt";
    private static final String[] ROLES = {"MANAGER", "COUNTER", "TECHNICIAN", "CUSTOMER"};

    /**
     * Creates new form LogIn
     */
    public TestLogIn() {
        initComponents();
        initializeRoleButtons();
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
     * Initialize radio buttons to allow only one selection
     */
    private void initializeRoleButtons() {
        roleButtonGroup.add(Customer);
        roleButtonGroup.add(Manager);
        roleButtonGroup.add(Counter);
        roleButtonGroup.add(Technician);
        Customer.setSelected(true); // Default selection
    }
    
    /**
     * Setup initial visibility for password toggle icons
     */
    private void setupPasswordToggleVisibility() {
        jLabel11.setVisible(false); // Hide password initially
    }
    
    /**
     * Get the currently selected user role
     * @return Selected role as uppercase string
     */
    private String getSelectedRole() {
        if (Manager.isSelected()) {
            return "MANAGER";
        } else if (Counter.isSelected()) {
            return "COUNTER";
        } else if (Technician.isSelected()) {
            return "TECHNICIAN";
        } else {
            return "CUSTOMER";
        }
    }
    
    /**
     * Open the appropriate dashboard based on user role
     * @param role User role
     */
    private void openDashboard(String role) {
        String email = jTextField2.getText().trim();
        switch (role) {
            case "MANAGER":
                new ManagerMainPage(email).setVisible(true);
                break;
            case "COUNTER":
                new CounterHomePage(email).setVisible(true);
                break;
            case "TECHNICIAN":
                new TechnicianHomePage(email).setVisible(true);
                break;
            case "CUSTOMER":
                new CustomerHomePage(email).setVisible(true);
                break;
            default:
                JOptionPane.showMessageDialog(this, "Unknown role selected!");
                return;
        }
        this.dispose(); // Close login window after successful navigation
    }
    
    /**
     * Authenticate user credentials against the users file
     * @param role Selected role
     * @param email User email
     * @param password User password
     * @return LoginStatus indicating authentication result
     */
    private LoginStatus authenticateUsers(String role, String email, String password) {
        // Input validation
        if (email.isEmpty() || password.isEmpty()) {
            return LoginStatus.EMPTY_FIELDS;
        }
        
        File file = new File(USERS_FILE_PATH);
        
        // Check if file exists
        if (!file.exists()) {
            JOptionPane.showMessageDialog(this, "User database file not found!");
            return LoginStatus.FILE_ERROR;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                
                // Skip empty lines
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",\\s*");
                
                // Validate data format
                if (data.length < 9) {
                    System.err.println("Invalid data format at line " + lineNumber);
                    continue;
                }

                String storedEmail = data[3].trim();
                String storedPassword = data[4].trim();
                String status = data[6].trim();
                String storedRole = data[7].trim();

                // Check if email matches
                if (storedEmail.equalsIgnoreCase(email)) {
                    
                    // Check account status
                    if (status.equalsIgnoreCase("INACTIVE")) {
                        return LoginStatus.INACTIVE;
                    }

                    // Verify password
                    if (!storedPassword.equals(password)) {
                        return LoginStatus.WRONG_PASSWORD;
                    }

                    // Verify role (if role is specified)
                    if (role != null && !role.isEmpty() && !storedRole.equalsIgnoreCase(role)) {
                        return LoginStatus.WRONG_ROLE;
                    }

                    // Authentication successful
                    return LoginStatus.SUCCESS;
                }
            }

        } catch (IOException e) {
            System.err.println("Error reading user file: " + e.getMessage());
            JOptionPane.showMessageDialog(this, "Unable to read user data. Please try again later.");
            return LoginStatus.FILE_ERROR;
        }

        return LoginStatus.EMAIL_NOT_FOUND;
    }
    
    /**
     * Handle login button click
     */
    private void handleLogin() {
        String email = jTextField2.getText().trim();
        String password = new String(jPasswordField1.getPassword()).trim();
        String role = getSelectedRole();

        LoginStatus result = authenticateUsers(role, email, password);

        switch (result) {
            case SUCCESS:
                JOptionPane.showMessageDialog(this, "Login Successful! Welcome, " + email);
                openDashboard(role);
                break;
                
            case EMPTY_FIELDS:
                JOptionPane.showMessageDialog(this, 
                    "Please fill in both email and password fields!", 
                    "Login Error", 
                    JOptionPane.WARNING_MESSAGE);
                break;
                
            case EMAIL_NOT_FOUND:
                JOptionPane.showMessageDialog(this, 
                    "No account found with this email address. Please register first.", 
                    "Login Failed", 
                    JOptionPane.ERROR_MESSAGE);
                break;
                
            case WRONG_PASSWORD:
                JOptionPane.showMessageDialog(this, 
                    "Incorrect password. Please try again.", 
                    "Login Failed", 
                    JOptionPane.ERROR_MESSAGE);
                jPasswordField1.setText(""); // Clear password field
                break;
                
            case INACTIVE:
                int response = JOptionPane.showConfirmDialog(this, 
                    "Your account is not verified!\n\n" +
                    "Would you like to verify your account now?",
                    "Account Not Verified",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
                
                if (response == JOptionPane.YES_OPTION) {
                    // Show verification dialog directly
                    showVerificationDialog(email);
                } else {
                    // Offer to resend email
                    int resendResponse = JOptionPane.showConfirmDialog(this,
                        "Would you like to resend the verification email?",
                        "Resend Email",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE);
                    
                    if (resendResponse == JOptionPane.YES_OPTION) {
                        resendVerificationEmail(email);
                    }
                }
                break;
                
            case WRONG_ROLE:
                JOptionPane.showMessageDialog(this, 
                    "The selected role doesn't match your account. Please select the correct role.", 
                    "Role Mismatch", 
                    JOptionPane.ERROR_MESSAGE);
                break;
                
            case FILE_ERROR:
                // Error message already shown in authenticateUsers
                break;
        }
    }
    
    /**
     * Show verification dialog for user to enter code
     */
    private void showVerificationDialog(String email) {
        // Get the stored verification code for this email
        String storedCode = getVerificationCodeFromEmail(email);
        
        if (storedCode != null) {
            // Show the verification dialog
            EmailVerificationDialog verifyDialog = new EmailVerificationDialog(
                this, email, storedCode);
            verifyDialog.setVisible(true);
            
            // After verification dialog closes, check if account is now ACTIVE
            if (isAccountActive(email)) {
                JOptionPane.showMessageDialog(this,
                    "Your account has been verified successfully!\nPlease login again.",
                    "Verification Successful",
                    JOptionPane.INFORMATION_MESSAGE);
                // Clear password field for new login attempt
                jPasswordField1.setText("");
            }
        } else {
            // No verification code found, offer to resend
            int response = JOptionPane.showConfirmDialog(this,
                "No verification code found for this account.\nWould you like to resend the verification email?",
                "No Code Found",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            
            if (response == JOptionPane.YES_OPTION) {
                resendVerificationEmail(email);
                this.dispose();
            }
        }
    }
    
    /**
     * Check if account is active
     */
    private boolean isAccountActive(String email) {
        File file = new File(USERS_FILE_PATH);
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            reader.readLine(); // Skip header
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                String[] data = line.split(",\\s*");
                if (data.length > 6) {
                    String storedEmail = data[3].trim();
                    String status = data[6].trim();
                    
                    if (storedEmail.equalsIgnoreCase(email) && status.equalsIgnoreCase("ACTIVE")) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error checking account status: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Get verification code from email
     */
    private String getVerificationCodeFromEmail(String email) {
        File file = new File("src/TextFiles/verification_codes.txt");
        
        if (!file.exists()) {
            return null;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            reader.readLine(); // Skip header
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                String[] data = line.split(",\\s*");
                if (data.length >= 2) {
                    String storedEmail = data[0].trim();
                    String code = data[1].trim();
                    String status = data[4].trim();
                    
                    if (storedEmail.equalsIgnoreCase(email) && status.equalsIgnoreCase("PENDING")) {
                        return code;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading verification code: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Resend verification email to user
     */
    private void resendVerificationEmail(String email) {
        // First, get the username from the email
        String username = getUsernameFromEmail(email);
        
        if (username != null) {
            String newVerificationCode = EmailService.generateVerificationCode();
            
            // Show loading dialog
            JDialog loadingDialog = new JDialog(this, "Sending Email", true);
            JLabel loadingLabel = new JLabel(" Sending verification email...", JLabel.CENTER);
            loadingDialog.add(loadingLabel);
            loadingDialog.setSize(200, 100);
            loadingDialog.setLocationRelativeTo(this);
            
            // Send email in background
            SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
                @Override
                protected Boolean doInBackground() throws Exception {
                    return EmailService.sendVerificationEmail(email, username, newVerificationCode);
                }
                
                @Override
                protected void done() {
                    loadingDialog.dispose();
                    try {
                        if (get()) {
                            // Store the new verification code
                            EmailVerification.storeVerificationCode(email, newVerificationCode);
                            JOptionPane.showMessageDialog(TestLogIn.this, 
                                "A new verification email has been sent to:\n" + email + 
                                "\n\nPlease check your inbox and enter the verification code.",
                                "Email Sent",
                                JOptionPane.INFORMATION_MESSAGE);
                            
                            // Show verification dialog to enter the code
                            EmailVerificationDialog verifyDialog = new EmailVerificationDialog(
                                TestLogIn.this, email, newVerificationCode);
                            verifyDialog.setVisible(true);
                            
                            // After verification, check if account is now ACTIVE
                            if (isAccountActive(email)) {
                                JOptionPane.showMessageDialog(TestLogIn.this,
                                    "Your account has been verified successfully!\nPlease login again.",
                                    "Verification Successful",
                                    JOptionPane.INFORMATION_MESSAGE);
                                jPasswordField1.setText("");
                            }
                        } else {
                            JOptionPane.showMessageDialog(TestLogIn.this,
                                "Failed to send verification email. Please try again later.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(TestLogIn.this,
                            "Error sending email: " + ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    }
                }
            };
            worker.execute();
            loadingDialog.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this,
                "Unable to find your account information.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Get username from email address
     */
    private String getUsernameFromEmail(String email) {
        File file = new File(USERS_FILE_PATH);
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            reader.readLine(); // Skip header
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                String[] data = line.split(",\\s*");
                if (data.length > 3) {
                    String storedEmail = data[3].trim();
                    if (storedEmail.equalsIgnoreCase(email)) {
                        return data[2].trim(); // Return username
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading user data: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Clear all input fields
     */
    private void clearFields() {
        jTextField2.setText("");
        jPasswordField1.setText("");
        Customer.setSelected(true);
    }
    
    /**
     * Toggle password visibility
     */
    private void togglePasswordVisibility(boolean show) {
        if (show) {
            jPasswordField1.setEchoChar((char) 0); // Show plain text
            jLabel10.setVisible(false);
            jLabel11.setVisible(true);
        } else {
            jPasswordField1.setEchoChar('*'); // Hide password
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
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        password = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jPasswordField1 = new javax.swing.JPasswordField();
        Customer = new javax.swing.JRadioButton();
        jButton2 = new javax.swing.JButton();
        Manager = new javax.swing.JRadioButton();
        Counter = new javax.swing.JRadioButton();
        Technician = new javax.swing.JRadioButton();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("WELCOME");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("TO");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("APU AUTOMOTIVE");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("SERVICE CENTER");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(71, 71, 71)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addGap(18, 18, 18)
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addContainerGap(75, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 190, 300));

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));
        jPanel2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Email Address:");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, -1, -1));

        password.setText("Password:");
        jPanel2.add(password, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 140, -1, -1));

        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
            }
        });
        jPanel2.add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 90, 170, 30));

        jButton1.setText("Cancel");
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 220, 70, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel3.setText("Forget password?");
        jLabel3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 260, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jLabel4.setText("Register Customer?");
        jLabel4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Log In");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 30, 60, -1));

        jLabel9.setText("X");
        jLabel9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel9MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(252, 6, -1, -1));

        jPasswordField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jPasswordField1ActionPerformed(evt);
            }
        });
        jPanel2.add(jPasswordField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, 170, 30));

        Customer.setFont(new java.awt.Font("Segoe UI", 0, 8)); // NOI18N
        Customer.setText("CUSTOMER");
        Customer.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Customer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CustomerActionPerformed(evt);
            }
        });
        jPanel2.add(Customer, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 200, -1, -1));

        jButton2.setText("Log In ");
        jButton2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, 70, -1));

        Manager.setFont(new java.awt.Font("Segoe UI", 0, 8)); // NOI18N
        Manager.setText("MANAGER");
        Manager.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Manager.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ManagerActionPerformed(evt);
            }
        });
        jPanel2.add(Manager, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, -1, -1));

        Counter.setFont(new java.awt.Font("Segoe UI", 0, 8)); // NOI18N
        Counter.setText("COUNTER");
        Counter.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Counter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CounterActionPerformed(evt);
            }
        });
        jPanel2.add(Counter, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 200, -1, -1));

        Technician.setFont(new java.awt.Font("Segoe UI", 0, 8)); // NOI18N
        Technician.setText("TECHNICIAN");
        Technician.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Technician.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TechnicianActionPerformed(evt);
            }
        });
        jPanel2.add(Technician, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 200, -1, -1));

        jLabel10.setText("SHOW");
        jLabel10.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel10.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel10MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 170, -1, -1));

        jLabel11.setText("HIDE");
        jLabel11.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel11MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 170, -1, -1));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(189, 0, 270, 300));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        clearFields();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jLabel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel9MouseClicked
        int  exit= JOptionPane.showConfirmDialog(
            this, 
            "Do you want to close the program",
            "Exit",
            JOptionPane.YES_NO_OPTION);

        if ((exit) == 0) { // the 0 is represent to the yes, 1 is represent to no
           this.dispose(); // close current page
       }
    }//GEN-LAST:event_jLabel9MouseClicked

    private void jPasswordField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jPasswordField1ActionPerformed
    }//GEN-LAST:event_jPasswordField1ActionPerformed

    private void jLabel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4MouseClicked
        //Go to register page
        RegisterCustomer register = new RegisterCustomer();
        register.setVisible(true); // go to register pages
        this.dispose(); // close the current page
        
    }//GEN-LAST:event_jLabel4MouseClicked

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        handleLogin();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void CustomerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CustomerActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CustomerActionPerformed

    private void ManagerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ManagerActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ManagerActionPerformed

    private void CounterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CounterActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CounterActionPerformed

    private void TechnicianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TechnicianActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TechnicianActionPerformed

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
        new ForgetPassword().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel3MouseClicked

    private void jLabel10MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel10MouseClicked
        togglePasswordVisibility(true);
    }//GEN-LAST:event_jLabel10MouseClicked

    private void jLabel11MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel11MouseClicked
        togglePasswordVisibility(false);
    }//GEN-LAST:event_jLabel11MouseClicked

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
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TestLogIn().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton Counter;
    private javax.swing.JRadioButton Customer;
    private javax.swing.JRadioButton Manager;
    private javax.swing.JRadioButton Technician;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JLabel password;
    // End of variables declaration//GEN-END:variables
}
