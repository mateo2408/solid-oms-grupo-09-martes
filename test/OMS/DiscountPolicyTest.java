package OMS;

public class DiscountPolicyTest {
    private static int passed;

    private static void check(String name, long expected, long actual) {
        if (expected != actual) {
            throw new AssertionError(name + ": expected " + expected + ", got " + actual);
        }
        passed++;
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator(
                new RegularDiscountPolicy(),
                new PremiumDiscountPolicy(),
                new OtherDiscountPolicy(),
                new VipDiscountPolicy());

        check("REGULAR 5%", 9500,
                calculator.finalAmount(new Order("R1", 10000, "REGULAR")));
        check("PREMIUM 10%", 9000,
                calculator.finalAmount(new Order("P1", 10000, "PREMIUM")));
        check("OTHER 0%", 10000,
                calculator.finalAmount(new Order("O1", 10000, "OTHER")));
        check("VIP 20%", 8000,
                calculator.finalAmount(new Order("V1", 10000, "VIP")));

        System.out.println("Passed: " + passed);
    }
}
