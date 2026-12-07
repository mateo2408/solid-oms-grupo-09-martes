public class Main {

    public static void main(String[] args) {

        NotificationService emailService =
                new EmailService();

        NotificationService smsService =
                new SmsService();

        OrderProcessor emailProcessor =
                new OrderProcessor(emailService);

        OrderProcessor smsProcessor =
                new OrderProcessor(smsService);

        emailProcessor.processOrder("Order #12345");

        smsProcessor.processOrder("Order #67890");

        OrderService orderService = new OrderService(new MemoryOrderRepository());
        orderService.processOrder(
                new Order("A01", 10000, "REGULAR"),
                new CreditCardPayment());
    }
}