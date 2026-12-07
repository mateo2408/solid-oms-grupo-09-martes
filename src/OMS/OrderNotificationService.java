package OMS;

public class OrderNotificationService {
    private final EmailNotificationChannel notifications;

    public OrderNotificationService(EmailNotificationChannel notifications) {
        this.notifications = notifications;
    }

    public void sendNotification(Order order) {
        notifications.sendEmail("Order confirmed: " + order.getId());
    }
}
