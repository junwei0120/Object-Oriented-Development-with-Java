package Notification;

public interface NotificationSender {
    
    void sendNotification(String userId, String message);

    void sendNotification(String userId, String appointmentId, String message);
    
}
