package OMS;

import java.util.Objects;

public class OrderService {
    private final OrderRepository repository;
    private final DiscountCalculator discounts;
    private final OrderNotificationService notifications;
    private final InvoiceGenerator invoices;

    public OrderService(OrderRepository repository) {
        this(repository, new DiscountCalculator());
    }

    public OrderService(OrderRepository repository, DiscountCalculator discounts) {
        this.repository = Objects.requireNonNull(repository, "repository");
        this.discounts = Objects.requireNonNull(discounts, "discounts");
        this.notifications = new OrderNotificationService(new EmailNotification());
        this.invoices = new InvoiceGenerator();
    }

    public long processOrder(Order order, Payment payment) {
        long amount = discounts.finalAmount(order);
        long collected = payment.pay(amount);
        repository.save(order);
        System.out.println(invoices.generateInvoice(order, amount, collected));
        notifications.sendNotification(order);
        return collected;
    }

    public Order findOrder(String id) { return repository.find(id); }
}
