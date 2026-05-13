package User;

import javax.swing.*;
import java.awt.*;

/**
 * EmailVerificationDialog shows verification status and code input
 */
public class EmailVerificationDialog extends JDialog {
    
    private JTextField verificationCodeField;
    private JLabel statusLabel;
    private String userEmail;
    private String verificationCode;
    private boolean verified = false;
    
    public EmailVerificationDialog(JFrame parent, String email, String code) {
        super(parent, "Email Verification", true);
        this.userEmail = email;
        this.verificationCode = code;
        initComponents();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        setSize(400, 300);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Title
        JLabel titleLabel = new JLabel("Verify Your Email Address");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);
        
        // Info text
        JLabel infoLabel = new JLabel("<html>We've sent a verification code to:<br><b>" + userEmail + "</b></html>");
        gbc.gridy = 1;
        mainPanel.add(infoLabel, gbc);
        
        // Status label
        statusLabel = new JLabel("Please enter the 8-digit verification code:");
        gbc.gridy = 2;
        mainPanel.add(statusLabel, gbc);
        
        // Verification code field
        verificationCodeField = new JTextField(15);
        verificationCodeField.setFont(new Font("Monospaced", Font.BOLD, 16));
        verificationCodeField.setHorizontalAlignment(JTextField.CENTER);
        gbc.gridy = 3;
        mainPanel.add(verificationCodeField, gbc);
        
        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton verifyButton = new JButton("Verify");
        verifyButton.addActionListener(e -> verifyCode());
        
        JButton resendButton = new JButton("Resend Code");
        resendButton.addActionListener(e -> resendCode());
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> {
            dispose();
            System.exit(0);
        });
        
        buttonPanel.add(verifyButton);
        buttonPanel.add(resendButton);
        buttonPanel.add(cancelButton);
        
        gbc.gridy = 4;
        mainPanel.add(buttonPanel, gbc);
        
        add(mainPanel, BorderLayout.CENTER);
        
        // Auto-focus on code field
        verificationCodeField.requestFocus();
    }
    
    private void verifyCode() {
        String enteredCode = verificationCodeField.getText().trim().toUpperCase();
        
        if (enteredCode.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter the verification code!", 
                "Verification Failed", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (enteredCode.equals(verificationCode)) {
            // Verify account
            if (EmailVerification.verifyAccount(userEmail, verificationCode) &&
                EmailVerification.activateUserAccount(userEmail)) {
                
                JOptionPane.showMessageDialog(this, 
                    "Email verified successfully!\n\nYour account has been activated. You can now login.",
                    "Verification Successful", 
                    JOptionPane.INFORMATION_MESSAGE);
                
                verified = true;
                dispose();
                
                // Return to login page
                SwingUtilities.invokeLater(() -> {
                    new TestLogIn().setVisible(true);
                });
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Verification failed. Please try again or contact support.",
                    "Verification Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "Invalid verification code!\nPlease check and try again.",
                "Verification Failed", 
                    JOptionPane.ERROR_MESSAGE);
            verificationCodeField.setText("");
            verificationCodeField.requestFocus();
        }
    }
    
    private void resendCode() {
        String newCode = EmailService.generateVerificationCode();
        
        if (EmailService.sendVerificationEmail(userEmail, "User", newCode) &&
            EmailVerification.storeVerificationCode(userEmail, newCode)) {
            
            verificationCode = newCode;
            JOptionPane.showMessageDialog(this, 
                "A new verification code has been sent to your email.",
                "Code Resent", 
                JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, 
                "Failed to resend verification code. Please try again later.",
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public boolean isVerified() {
        return verified;
    }
}