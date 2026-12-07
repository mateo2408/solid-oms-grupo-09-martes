package OMS;

public class OtherDiscountPolicy implements DiscountPolicy {
    public String customerType() { return "OTHER"; }
    public int discountPercentage() { return 0; }
}
