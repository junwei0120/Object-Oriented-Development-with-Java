package Notification;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class NotificationService implements NotificationSender {

    private final String FILE_PATH = "src/TextFiles/notifications.txt";

    // =====================
    // SEND NOTIFICATIONS
    // =====================

    // Broadcast (e.g. all counters)
    @Override
    public void sendToRole(String role, String message) {
        Notification n = createNotification(null, role, "", message, "APPOINTMENT");
        saveNotification(n);
    }

    // Personal (customer / technician)
    @Override
    public void sendToUser(String email, String role, String message, String type) {
        Notification n = createNotification(email, role, "", message, type);
        saveNotification(n);
    }
    
    public void sendToUser(String email, String role,
                       String appointmentId, String message, String type) {

    Notification n = createNotification(email, role, appointmentId, message, type);
    saveNotification(n);
    }

    // =====================
    // CORE LOGIC
    // =====================

    private Notification createNotification(String email, String role,
                                            String appointmentId, String message, String type) {

        String id = generateNotificationId();
        String status = "Unread";
        String dateTime = java.time.LocalDateTime.now().toString();

        return new Notification(id, email, role, appointmentId, message, status, dateTime, type);
    }

    private String generateNotificationId() {
        List<Notification> list = loadNotifications();
        int max = 0;

        for (Notification n : list) {
            try {
                int id = Integer.parseInt(n.getNotificationId().substring(1));
                if (id > max) max = id;
            } catch (Exception e) {}
        }

        return String.format("N%03d", max + 1);
    }

    // =====================
    // LOAD / SAVE
    // =====================

    public List<Notification> loadNotifications() {

        List<Notification> list = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {

            String line;
            while ((line = reader.readLine()) != null) {
                Notification n = Notification.fromFileString(line);
                if (n != null) list.add(n);
            }

        } catch (IOException e) {
            System.out.println("Error reading file");
        }

        return list;
    }

    public void saveNotification(Notification n) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {

            writer.write(n.toFileString());
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error writing file");
        }
    }

    // =====================
    // FILTER LOGIC (IMPORTANT)
    // =====================

    public List<Notification> getNotifications(String email, String role) {

        List<Notification> all = loadNotifications();
        List<Notification> result = new ArrayList<>();

        for (Notification n : all) {

            // personal
            if (n.getReceiverEmail() != null &&
                n.getReceiverEmail().equalsIgnoreCase(email)) {

                result.add(n);
            }

            // broadcast
            else if (n.getReceiverEmail() == null &&
                     n.getReceiverRole().equalsIgnoreCase(role)) {

                result.add(n);
            }
        }

        return result;
    }

    // =====================
    // ACTIONS
    // =====================

    public void markAsRead(String id) {

        List<Notification> list = loadNotifications();

        for (Notification n : list) {
            if (n.getNotificationId().equals(id)) {
                n.setStatus("Read");
            }
        }

        rewriteFile(list);
    }

    public void deleteNotification(String id) {

        List<Notification> list = loadNotifications();
        List<Notification> updated = new ArrayList<>();

        for (Notification n : list) {
            if (!n.getNotificationId().equals(id)) {
                updated.add(n);
            }
        }

        rewriteFile(updated);
    }

    private void rewriteFile(List<Notification> list) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {

            for (Notification n : list) {
                writer.write(n.toFileString());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error rewriting file");
        }
    }
}