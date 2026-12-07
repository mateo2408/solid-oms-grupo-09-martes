package OMS;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class OrderNotificationTest {
    private static int passed;

    private static void check(String name, boolean condition) {
        if (!condition) {
            throw new AssertionError(name);
        }
        passed++;
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) throws Exception {
        DiscountCalculator discounts = new DiscountCalculator(
                new RegularDiscountPolicy(),
                new PremiumDiscountPolicy(),
                new OtherDiscountPolicy(),
                new VipDiscountPolicy());
        OrderService service = new OrderService(new MemoryOrderRepository(), discounts);
        Order regular = new Order("A01", 10000, "REGULAR");
        Order premium = new Order("A02", 20000, "PREMIUM");
        Order vip = new Order("A03", 10000, "VIP");

        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        long regularCollected;
        long premiumCollected;
        long vipCollected;
        try {
            System.setOut(new PrintStream(captured, true, "UTF-8"));
            regularCollected = service.processOrder(regular, new CreditCardPayment());
            premiumCollected = service.processOrder(premium, new DeferredPayment());
            vipCollected = service.processOrder(vip, new CreditCardPayment());
        } finally {
            System.setOut(originalOut);
        }

        String output = new String(captured.toByteArray(), StandardCharsets.UTF_8);
        check("REGULAR discount and immediate collection", regularCollected == 9500);
        check("PREMIUM discount and deferred collection", premiumCollected == 0);
        check("VIP 20% discount and immediate collection", vipCollected == 8000);
        check("All orders stored", service.findOrder("A01") == regular
                && service.findOrder("A02") == premium
                && service.findOrder("A03") == vip);
        check("Email confirmations preserved", output.contains("EMAIL: Order confirmed: A01")
                && output.contains("EMAIL: Order confirmed: A02")
                && output.contains("EMAIL: Order confirmed: A03"));
        check("Invoices preserved", output.contains(
                "InVOICEA01 | total cents=9500 | collected cents=9500")
                && output.contains("InVOICEA02 | total cents=18000 | collected cents=0")
                && output.contains("InVOICEA03 | total cents=8000 | collected cents=8000"));

        System.out.println("Passed: " + passed);
    }
}
