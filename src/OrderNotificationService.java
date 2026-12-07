public class OrderNotificationService {
    private final NotificationService notifications;

    public OrderNotificationService(NotificationService notifications) {
        this.notifications = notifications;
    }

    public void sendNotification(Order order) {
        notifications.sendEmail("Order confirmed: " + order.getId());
    }
}
