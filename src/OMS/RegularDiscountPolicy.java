package OMS;

public class RegularDiscountPolicy implements DiscountPolicy {
    public String customerType() { return "REGULAR"; }
    public int discountPercentage() { return 5; }
}
