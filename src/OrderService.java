import java.util.Objects;

public class OrderService {
    private final MemoryOrderRepository repository;
    private final DiscountCalculator discounts;
    private final OrderNotificationService notifications;
    private final InvoiceGenerator invoices;

    public OrderService() {
        this(new DiscountCalculator());
    }

    public OrderService(DiscountCalculator discounts) {
        this.repository = new MemoryOrderRepository();
        this.discounts = Objects.requireNonNull(discounts, "discounts");
        this.notifications = new OrderNotificationService(new EmailNotification());
        this.invoices = new InvoiceGenerator();
    }

    public long processOrder(Order order, Payment payment) {
        long amount = discounts.finalAmount(order);
        long collected;
        if (payment instanceof DeferredPayment) {
            collected = 0; // Current business rule: deferred payment is allowed.
        } else {
            collected = payment.pay(amount);
        }
        repository.save(order);
        System.out.println(invoices.generateInvoice(order, amount, collected));
        notifications.sendNotification(order);
        return collected;
    }

    public Order findOrder(String id) { return repository.find(id); }
}
