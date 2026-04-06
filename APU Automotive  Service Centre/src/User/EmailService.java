package User;

import java.util.Properties;
import java.util.UUID;
import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;


/**
 * EmailService handles sending verification emails
 */
public class EmailService {
    
    // Email configuration - Update with your email settings
    private static final String SMTP_HOST = "smtp.gmail.com";
    private static final String SMTP_PORT = "587";
    private static final String FROM_EMAIL = "limjunwei0120@gmail.com"; // 
    private static final String FROM_PASSWORD = "zsgz oyjt dmem cbnq"; // (use App Password for Gmail)
    
    /**
     * Send verification email with activation link
     * @param toEmail Recipient email address
     * @param username User's name
     * @param verificationCode Unique verification code
     * @return true if email sent successfully
     */
    public static boolean sendVerificationEmail(String toEmail, String username, String verificationCode) {
        
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", SMTP_HOST);
        props.put("mail.smtp.port", SMTP_PORT);
        props.put("mail.smtp.ssl.trust", SMTP_HOST);
        
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM_EMAIL, FROM_PASSWORD);
            }
        });
        
        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(FROM_EMAIL));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject("Verify Your Account - APU Automotive Service Center");
            
            // HTML email content
            String htmlContent = generateVerificationEmailContent(username, verificationCode);
            message.setContent(htmlContent, "text/html; charset=utf-8");
            
            Transport.send(message);
            return true;
            
        } catch (MessagingException e) {
            System.err.println("Failed to send email: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Generate HTML content for verification email
     */
    private static String generateVerificationEmailContent(String username, String verificationCode) {
        return String.format(
            "<!DOCTYPE html>" +
            "<html>" +
            "<head>" +
            "<style>" +
            "body { font-family: Arial, sans-serif; line-height: 1.6; color: #333; }" +
            ".container { max-width: 600px; margin: 0 auto; padding: 20px; }" +
            ".header { background-color: #2c3e50; color: white; padding: 20px; text-align: center; }" +
            ".content { padding: 20px; background-color: #f9f9f9; }" +
            ".button { display: inline-block; padding: 12px 24px; background-color: #3498db; " +
            "color: white; text-decoration: none; border-radius: 5px; margin: 20px 0; }" +
            ".footer { font-size: 12px; text-align: center; color: #777; margin-top: 20px; }" +
            ".code { font-size: 24px; font-weight: bold; color: #2c3e50; text-align: center; " +
            "padding: 15px; background-color: #ecf0f1; border-radius: 5px; letter-spacing: 5px; }" +
            "</style>" +
            "</head>" +
            "<body>" +
            "<div class='container'>" +
            "<div class='header'>" +
            "<h2>APU Automotive Service Center</h2>" +
            "</div>" +
            "<div class='content'>" +
            "<h3>Welcome, %s!</h3>" +
            "<p>Thank you for registering with APU Automotive Service Center. " +
            "Please verify your email address to activate your account.</p>" +
            "<p>Your verification code is:</p>" +
            "<div class='code'>%s</div>" +
            "<p>Click the button below to activate your account:</p>" +
            "<div style='text-align: center;'>" +
            "<a href='http://localhost:8080/activate?code=%s' class='button'>Activate Account</a>" +
            "</div>" +
            "<p><strong>Note:</strong> This verification link will expire in 24 hours.</p>" +
            "<p>If you didn't create an account with us, please ignore this email.</p>" +
            "</div>" +
            "<div class='footer'>" +
            "<p>© 2024 APU Automotive Service Center. All rights reserved.</p>" +
            "</div>" +
            "</div>" +
            "</body>" +
            "</html>",
            username, verificationCode, verificationCode
        );
    }
    
    /**
     * Generate unique verification code
     */
    public static String generateVerificationCode() {
        return UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}