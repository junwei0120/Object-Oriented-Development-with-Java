package Notification;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

// Implements interface → ABSTRACTION + POLYMORPHISM
public class NotificationService implements NotificationSender { 
    
    private final String FILE_PATH = "TextFiles/notifications.txt";
    
    // ===================================
    // Method Overloading to Polomorphism
    // ===================================
    
    // Send Notification (Process + Output)
    @Override
    public void sendNotification(String userId, String message) {
        sendNotification(userId, "", message);
    }
    
    @Override
    public void sendNotification(String userId, String appointmentId, String message) {

        // Create object → COMPOSITION (Notification object used inside service)
        Notification notification = createNotification(userId, appointmentId, message, "GENERAL");

        saveNotification(notification);
    }

    // =================
    // Process Methods
    // =================

    // Generate Notification ID (Process)
    private String generateNotificationId() {

    List<Notification> list = loadNotifications();

    int max = 0;

    for (Notification n : list) {

        String idStr = n.getNotificationId();

        // Check ID is not null and has at least 2 characters (e.g., "N1")
        if (idStr != null && idStr.length() > 1) {

            try {
                // Remove the first character "N" → get numeric part
                int id = Integer.parseInt(idStr.substring(1));

                // Keep track of the largest ID found
                if (id > max) {
                    max = id;
                }

            } catch (NumberFormatException e) {
                // Skip invalid ID formats (e.g., "NABC", "N-01")
            }
        }
    }

    // Generate next ID in format N001, N002, etc.
    return String.format("N%03d", max + 1);
}
    
    // Create Notification Object (Process)
    private Notification createNotification(String userId, String appointmentId, String message, String type) {

        String notificationId = generateNotificationId();
        String status = "Unread";
        String dateTime = getCurrentDateTime();

        // Object creation → ENCAPSULATION (using constructor)
        return new Notification(notificationId, userId, appointmentId, message, status, dateTime, type);
    }
    
    // Get Current DateTime (Process)
    private String getCurrentDateTime() {
        return java.time.LocalDateTime.now().toString();
    }

    // ==============
    // Input Methods
    // ===============

    // Load Notifications from File (Input)
    public List<Notification> loadNotifications() {

        List<Notification> list = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {

            String line;

            while ((line = reader.readLine()) != null) {

                // Convert string to object to Abstraction
                Notification n = Notification.fromFileString(line);

                if (n != null) {
                    list.add(n);
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading notifications file.");
        }

        return list;
    }
    
    // ================
    // Output Methods
    // ================

    // Save Notification to File (Output)
    public void saveNotification(Notification notification) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {

            writer.write(notification.toFileString());
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error writing notification.");
        }
    }

    // ==========================
    // Process and Output METHODS
    // =========================

    // Get Notifications by User (Process)
    public List<Notification> getNotificationsByUser(String userId) {

        List<Notification> all = loadNotifications();
        List<Notification> result = new ArrayList<>();

        for (Notification n : all) {
            if (n.getUserId().equals(userId)) {
                result.add(n);
            }
        }

        return result;
    }

    // Mark Notification as Read (Process + Output)
    public void markAsRead(String notificationId) {

        List<Notification> list = loadNotifications();

        for (Notification n : list) {
            if (n.getNotificationId().equals(notificationId)) {
                n.setStatus("Read");
            }
        }

        rewriteFile(list);
    }

    // Delete Notification (Process + Output)
    public void deleteNotification(String notificationId) {

        List<Notification> list = loadNotifications();
        List<Notification> updated = new ArrayList<>();

        for (Notification n : list) {
            if (!n.getNotificationId().equals(notificationId)) {
                updated.add(n);
            }
        }

        rewriteFile(updated);
    }

    // Rewrite Entire File (Output)
    private void rewriteFile(List<Notification> list) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {

            for (Notification n : list) {
                writer.write(n.toFileString());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error rewriting file.");
        }
    }
}