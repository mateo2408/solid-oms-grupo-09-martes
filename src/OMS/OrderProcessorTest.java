package OMS;

public class OrderProcessorTest {

    public static void main(String[] args) {

        FakeNotificationService fake =
                new FakeNotificationService();

        OrderProcessor processor =
                new OrderProcessor(fake);

        processor.processOrder("Order #TEST");

        String expected =
                "Order processed: Order #TEST";

        if (!expected.equals(fake.getLastMessage())) {
            throw new AssertionError(
                    "Unexpected notification message"
            );
        }

        System.out.println(
                "PASS: order notification"
        );
    }
}