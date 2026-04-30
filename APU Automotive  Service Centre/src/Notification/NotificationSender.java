package Notification;

public interface NotificationSender {

    void sendToRole(String role, String message);

    void sendToUser(String email, String role, String message, String type);

}