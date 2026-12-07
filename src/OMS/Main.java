package OMS;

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

        DiscountCalculator discounts = new DiscountCalculator(
                new RegularDiscountPolicy(),
                new PremiumDiscountPolicy(),
                new OtherDiscountPolicy(),
                new VipDiscountPolicy());
        OrderService orderService =
                new OrderService(new MemoryOrderRepository(), discounts);
        orderService.processOrder(
                new Order("A01", 10000, "REGULAR"),
                new CreditCardPayment());
        orderService.processOrder(
                new Order("A02", 20000, "PREMIUM"),
                new DeferredPayment());
        orderService.processOrder(
                new Order("A03", 10000, "VIP"),
                new CreditCardPayment());
    }
}