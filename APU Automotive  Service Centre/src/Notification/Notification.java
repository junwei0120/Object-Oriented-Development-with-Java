package Notification;

public class Notification {

    // =======
    // Fields
    // =======
    private String notificationId;
    private String receiverEmail;   // nullable (null = broadcast)
    private String receiverRole;
    private String appointmentId;
    private String message;
    private String status;
    private String dateTime;
    private String type;

    // ============
    // Constructor
    // ============
    public Notification() {}

    public Notification(String notificationId, String receiverEmail, String receiverRole,
                        String appointmentId, String message, String status,
                        String dateTime, String type) {

        this.notificationId = notificationId;
        this.receiverEmail = receiverEmail;
        this.receiverRole = receiverRole;
        this.appointmentId = appointmentId;
        this.message = message;
        this.status = status;
        this.dateTime = dateTime;
        this.type = type;
    }

    // ===========
    // Getters
    // ===========
    public String getNotificationId() { return notificationId; }
    public String getReceiverEmail() { return receiverEmail; }
    public String getReceiverRole() { return receiverRole; }
    public String getAppointmentId() { return appointmentId; }
    public String getMessage() { return message; }
    public String getStatus() { return status; }
    public String getDateTime() { return dateTime; }
    public String getType() { return type; }

    // ===========
    // Setters
    // ===========
    public void setStatus(String status) { this.status = status; }

    // ===========
    // File Format
    // ===========
    public String toFileString() {
        return notificationId + "|" +
               (receiverEmail == null ? "null" : receiverEmail) + "|" +
               receiverRole + "|" +
               appointmentId + "|" +
               message + "|" +
               status + "|" +
               dateTime + "|" +
               type;
    }

    public static Notification fromFileString(String line) {

        if (line == null || line.trim().isEmpty()) return null;

        String[] parts = line.split("\\|");

        if (parts.length != 8) return null;

        for (int i = 0; i < parts.length; i++) {
            parts[i] = parts[i].trim();
        }

        String email = parts[1].equalsIgnoreCase("null") ? null : parts[1];

        return new Notification(
            parts[0],
            email,
            parts[2],
            parts[3],
            parts[4],
            parts[5],
            parts[6],
            parts[7]
        );
    }
}