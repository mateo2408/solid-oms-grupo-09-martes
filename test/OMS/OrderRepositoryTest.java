package OMS;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class OrderRepositoryTest {
    private static int passed;

    private static void check(String name, boolean condition) {
        if (!condition) {
            throw new AssertionError(name);
        }
        passed++;
        System.out.println("PASS: " + name);
    }

    private static void verifyRepository(String name, OrderRepository repository) throws Exception {
        OrderService service = new OrderService(repository);
        Order order = new Order(name, 10000, "REGULAR");
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        long collected;
        try {
            System.setOut(new PrintStream(captured, true, "UTF-8"));
            collected = service.processOrder(order, new CreditCardPayment());
        } finally {
            System.setOut(originalOut);
        }

        String output = new String(captured.toByteArray(), StandardCharsets.UTF_8);
        check(name + " processes and collects discounted amount", collected == 9500);
        check(name + " stores and finds the order", service.findOrder(name) == order);
        check(name + " returns null for unknown order",
                service.findOrder("missing-" + name) == null);
        check(name + " returns null for null ID", service.findOrder(null) == null);
        check(name + " produces invoice and email confirmation",
                output.contains("InVOICE" + name + " | total cents=9500 | collected cents=9500")
                        && output.contains("EMAIL: Order confirmed: " + name));
    }

    public static void main(String[] args) throws Exception {
        verifyRepository("MEMORY", new MemoryOrderRepository());
        verifyRepository("SORTED", new SortedOrderRepository());
        System.out.println("Passed: " + passed);
    }
}
