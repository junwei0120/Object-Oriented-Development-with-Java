package User;

import java.io.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * EmailVerification handles verification code storage and validation
 */
public class EmailVerification {
    
    private static final String VERIFICATION_FILE = "src/TextFiles/verification_codes.txt";
    private static final long EXPIRY_HOURS = 24;
    
    // In-memory cache for active verifications (optional, for performance)
    private static Map<String, VerificationRecord> verificationCache = new HashMap<>();
    
    static {
        // Ensure verification file exists
        initializeVerificationFile();
    }
    
    private static void initializeVerificationFile() {
        File file = new File(VERIFICATION_FILE);
        File directory = file.getParentFile();
        
        if (!directory.exists()) {
            directory.mkdirs();
        }
        
        if (!file.exists()) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write("EMAIL,VERIFICATION_CODE,CREATED_TIME,EXPIRY_TIME,STATUS");
                writer.newLine();
            } catch (IOException e) {
                System.err.println("Error creating verification file: " + e.getMessage());
            }
        }
    }
    
    /**
     * Store verification code for user
     */
    public static boolean storeVerificationCode(String email, String verificationCode) {
        LocalDateTime createdTime = LocalDateTime.now();
        LocalDateTime expiryTime = createdTime.plusHours(EXPIRY_HOURS);
        
        String record = String.format("%s,%s,%s,%s,PENDING",
            email, verificationCode, createdTime, expiryTime);
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(VERIFICATION_FILE, true))) {
            writer.write(record);
            writer.newLine();
            
            // Also store in cache
            VerificationRecord vr = new VerificationRecord(verificationCode, createdTime, expiryTime, "PENDING");
            verificationCache.put(email, vr);
            
            return true;
        } catch (IOException e) {
            System.err.println("Error storing verification code: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Verify account using verification code
     */
    public static boolean verifyAccount(String email, String verificationCode) {
        File file = new File(VERIFICATION_FILE);
        if (!file.exists()) return false;
        
        StringBuilder content = new StringBuilder();
        boolean verified = false;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            String header = reader.readLine(); // Read header
            content.append(header).append("\n");
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                String[] data = line.split(",\\s*");
                if (data.length >= 5) {
                    String storedEmail = data[0].trim();
                    String storedCode = data[1].trim();
                    String status = data[4].trim();
                    LocalDateTime expiryTime = LocalDateTime.parse(data[3].trim());
                    
                    if (storedEmail.equalsIgnoreCase(email) && 
                        storedCode.equals(verificationCode) && 
                        status.equals("PENDING")) {
                        
                        // Check if not expired
                        if (LocalDateTime.now().isBefore(expiryTime)) {
                            // Update status to VERIFIED
                            line = line.replace("PENDING", "VERIFIED");
                            verified = true;
                            
                            // Update cache
                            VerificationRecord vr = verificationCache.get(email);
                            if (vr != null) vr.status = "VERIFIED";
                        }
                    }
                }
                content.append(line).append("\n");
            }
            
            // Write back updated content
            if (verified) {
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                    writer.write(content.toString());
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error verifying account: " + e.getMessage());
        }
        
        return verified;
    }
    
    /**
     * Update user status in users.txt from INACTIVE to ACTIVE
     */
    public static boolean activateUserAccount(String email) {
        File userFile = new File("src/TextFiles/users.txt");
        if (!userFile.exists()) return false;
        
        StringBuilder content = new StringBuilder();
        boolean updated = false;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(userFile))) {
            String line;
            String header = reader.readLine(); // Read header
            content.append(header).append("\n");
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    content.append(line).append("\n");
                    continue;
                }
                
                String[] data = line.split(",\\s*");
                if (data.length > 6) {
                    String storedEmail = data[3].trim();
                    
                    if (storedEmail.equalsIgnoreCase(email) && data[6].trim().equals("INACTIVE")) {
                        // Change status from INACTIVE to ACTIVE
                        line = line.replace("INACTIVE", "ACTIVE");
                        updated = true;
                    }
                }
                content.append(line).append("\n");
            }
            
            // Write back updated content
            if (updated) {
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(userFile))) {
                    writer.write(content.toString());
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error activating user: " + e.getMessage());
        }
        
        return updated;
    }
    
    /**
     * Check if verification code is valid
     */
    public static boolean isValidVerificationCode(String email, String code) {
        File file = new File(VERIFICATION_FILE);
        if (!file.exists()) return false;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            reader.readLine(); // Skip header
            
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                String[] data = line.split(",\\s*");
                if (data.length >= 5) {
                    String storedEmail = data[0].trim();
                    String storedCode = data[1].trim();
                    String status = data[4].trim();
                    LocalDateTime expiryTime = LocalDateTime.parse(data[3].trim());
                    
                    if (storedEmail.equalsIgnoreCase(email) && 
                        storedCode.equals(code) && 
                        status.equals("PENDING") &&
                        LocalDateTime.now().isBefore(expiryTime)) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error checking verification: " + e.getMessage());
        }
        
        return false;
    }
    
    // Helper class for cache
    static class VerificationRecord {
        String code;
        LocalDateTime createdTime;
        LocalDateTime expiryTime;
        String status;
        
        VerificationRecord(String code, LocalDateTime createdTime, LocalDateTime expiryTime, String status) {
            this.code = code;
            this.createdTime = createdTime;
            this.expiryTime = expiryTime;
            this.status = status;
        }
    }
}