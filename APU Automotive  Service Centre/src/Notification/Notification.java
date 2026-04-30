package Notification;

public class Notification {
    // =======
    // Fields
    // =======
    private String notificationId;
    private String userId;
    private String appointmentId;
    private String message;
    private String status;     // Unread / Read
    private String dateTime;
    private String type;       // Appointment / Payment / etc
    
    // ============
    // Contructors
    // ============
    public Notification() {
    }
    
    public Notification(String notificationId, String userId, String appointmentId,
                        String message, String status, String dateTime, String type) {

        this.notificationId = notificationId;
        this.userId = userId;
        this.appointmentId = appointmentId;
        this.message = message;
        this.status = status;
        this.dateTime = dateTime;
        this.type = type;
    }
    
    // ====================
    // Getters and Setters
    // ====================
    // notificationId
    public String getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(String notificationId) {
        this.notificationId = notificationId;
    }

    // userId
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    // appointmentId
    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    // message
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    // status
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // dateTime
    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    // type
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    
    // ===============
    // String to File
    // ===============
    public String toFileString() {
        return notificationId + "|" + userId + "|" + appointmentId + "|" +
               message + "|" + status + "|" + dateTime + "|" + type;
    }
    
    public static Notification fromFileString(String line) {

    if (line == null || line.trim().isEmpty()) {
        return null;
    }

    String[] parts = line.split("\\|");

    if (parts.length != 7) {
        return null; // invalid format
    }

    // Trim all parts to remove unwanted spaces
    
    for (int i = 0; i < parts.length; i++) {
        parts[i] = parts[i].trim();
    }

    return new Notification(
        parts[0],
        parts[1],
        parts[2],
        parts[3],
        parts[4],
        parts[5],
        parts[6]
    );
}
}
