package OMS;

public class PaymentContractTest {
    private static int passed;

    private static void check(String name, boolean condition) {
        if (!condition) {
            throw new AssertionError(name);
        }
        passed++;
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {
        OrderService service = new OrderService(new MemoryOrderRepository());
        Order cardOrder = new Order("PAY-CARD", 10000, "OTHER");
        Order deferredOrder = new Order("PAY-DEFERRED", 10000, "OTHER");

        long cardCollected = service.processOrder(cardOrder, new CreditCardPayment());
        long deferredCollected = service.processOrder(deferredOrder, new DeferredPayment());

        check("Credit card collects full amount", cardCollected == 10000);
        check("Deferred payment collects zero", deferredCollected == 0);
        check("Credit card order stored", service.findOrder("PAY-CARD") == cardOrder);
        check("Deferred order stored", service.findOrder("PAY-DEFERRED") == deferredOrder);

        try {
            new CreditCardPayment().pay(-1);
            throw new AssertionError("Negative payment amount must be rejected");
        } catch (IllegalArgumentException expected) {
            check("Negative amount rejected", true);
        }

        Payment invalidPayment = new Payment() {
            @Override
            protected long collectNow(long amountCents) {
                return amountCents + 1;
            }
        };
        try {
            invalidPayment.pay(10000);
            throw new AssertionError("Over-collection must be rejected");
        } catch (IllegalStateException expected) {
            check("Out-of-contract collection rejected", true);
        }

        System.out.println("Passed: " + passed);
    }
}
