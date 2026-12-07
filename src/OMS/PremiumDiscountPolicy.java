package OMS;

public class PremiumDiscountPolicy implements DiscountPolicy {
    public String customerType() { return "PREMIUM"; }
    public int discountPercentage() { return 10; }
}
