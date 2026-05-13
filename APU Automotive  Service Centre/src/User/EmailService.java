package User;

import java.util.Properties;
import java.util.UUID;
import javax.mail.*;
import javax.mail.internet.*;

/**
 * Email Configuration - separate config object
 */
class EmailConfig {
    private final String smtpHost;
    private final String smtpPort;
    private final String fromEmail;
    private final String fromPassword;
    
    public EmailConfig(String smtpHost, String smtpPort, String fromEmail, String fromPassword) {
        this.smtpHost = smtpHost;
        this.smtpPort = smtpPort;
        this.fromEmail = fromEmail;
        this.fromPassword = fromPassword;
    }
    
    public String getSmtpHost() { return smtpHost; }
    public String getSmtpPort() { return smtpPort; }
    public String getFromEmail() { return fromEmail; }
    public String getFromPassword() { return fromPassword; }
    
    public static EmailConfig defaultGmailConfig(String email, String password) {
        return new EmailConfig("smtp.gmail.com", "587", email, password);
    }
}

/**
 * Email Content Generator - separate content generation
 */
class EmailContentGenerator {
    
    public String generateVerificationEmail(String username, String verificationCode) {
        return String.format(
            "<!DOCTYPE html>" +
            "<html>" +
            "<head>" +
            "<style>" +
            "body { font-family: Arial, sans-serif; line-height: 1.6; color: #333; }" +
            ".container { max-width: 600px; margin: 0 auto; padding: 20px; }" +
            ".header { background-color: #2c3e50; color: white; padding: 20px; text-align: center; }" +
            ".content { padding: 20px; background-color: #f9f9f9; }" +
            ".code { font-size: 24px; font-weight: bold; color: #2c3e50; text-align: center; " +
            "padding: 15px; background-color: #ecf0f1; border-radius: 5px; letter-spacing: 5px; }" +
            ".footer { font-size: 12px; text-align: center; color: #777; margin-top: 20px; }" +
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
            "<p><strong>Note:</strong> This verification link will expire in 24 hours.</p>" +
            "<p>If you didn't create an account with us, please ignore this email.</p>" +
            "</div>" +
            "<div class='footer'>" +
            "<p>© 2024 APU Automotive Service Center. All rights reserved.</p>" +
            "</div>" +
            "</div>" +
            "</body>" +
            "</html>",
            username, verificationCode
        );
    }
}

/**
 * Email Session Factory - separate session creation
 */
class EmailSessionFactory {
    private final EmailConfig config;
    
    public EmailSessionFactory(EmailConfig config) {
        this.config = config;
    }
    
    public Session createSession() {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", config.getSmtpHost());
        props.put("mail.smtp.port", config.getSmtpPort());
        props.put("mail.smtp.ssl.trust", config.getSmtpHost());
        
        return Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(config.getFromEmail(), config.getFromPassword());
            }
        });
    }
}

/**
 * Email Sender - handles actual sending
 */
class EmailSender {
    private final EmailConfig config;
    private final EmailSessionFactory sessionFactory;
    private final EmailContentGenerator contentGenerator;
    
    public EmailSender(EmailConfig config, EmailSessionFactory sessionFactory, 
                       EmailContentGenerator contentGenerator) {
        this.config = config;
        this.sessionFactory = sessionFactory;
        this.contentGenerator = contentGenerator;
    }
    
    public boolean sendEmail(String toEmail, String subject, String content) {
        try {
            Session session = sessionFactory.createSession();
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(config.getFromEmail()));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject(subject);
            message.setContent(content, "text/html; charset=utf-8");
            
            Transport.send(message);
            return true;
        } catch (MessagingException e) {
            System.err.println("Failed to send email: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}

/**
 * Verification Code Generator
 */
class VerificationCodeGenerator {
    public String generateCode() {
        return UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}

/**
 * Main EmailService - maintains SAME public interface for backward compatibility
 * Uses aggregation internally
 */
public class EmailService {
    // Static instance for backward compatibility (singleton pattern)
    private static EmailService instance;
    
    private final EmailSender emailSender;
    private final VerificationCodeGenerator codeGenerator;
    private final EmailContentGenerator contentGenerator;
    
    // Private constructor for singleton
    private EmailService(EmailSender emailSender, VerificationCodeGenerator codeGenerator, 
                        EmailContentGenerator contentGenerator) {
        this.emailSender = emailSender;
        this.codeGenerator = codeGenerator;
        this.contentGenerator = contentGenerator;
    }
    
    // Initialize default instance
    static {
        // Your Gmail credentials
        EmailConfig config = EmailConfig.defaultGmailConfig(
            "limjunwei0120@gmail.com", 
            "zsgz oyjt dmem cbnq"
        );
        EmailSessionFactory sessionFactory = new EmailSessionFactory(config);
        EmailContentGenerator contentGenerator = new EmailContentGenerator();
        EmailSender emailSender = new EmailSender(config, sessionFactory, contentGenerator);
        VerificationCodeGenerator codeGenerator = new VerificationCodeGenerator();
        
        instance = new EmailService(emailSender, codeGenerator, contentGenerator);
    }
    
    /**
     * Send verification email - SAME method signature as your original code
     * This ensures ALL your existing code continues to work!
     */
    public static boolean sendVerificationEmail(String toEmail, String username, String verificationCode) {
        String emailContent = instance.contentGenerator.generateVerificationEmail(username, verificationCode);
        String subject = "Verify Your Account - APU Automotive Service Center";
        return instance.emailSender.sendEmail(toEmail, subject, emailContent);
    }
    
    /**
     * Generate unique verification code - SAME method signature
     */
    public static String generateVerificationCode() {
        return instance.codeGenerator.generateCode();
    }
}