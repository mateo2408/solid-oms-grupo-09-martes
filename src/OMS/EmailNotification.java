package OMS;

public class EmailNotification implements EmailNotificationChannel {
    public void sendEmail(String message) { System.out.println("EMAIL: " + message); }
}
