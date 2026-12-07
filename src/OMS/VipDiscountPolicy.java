package OMS;

public class VipDiscountPolicy implements DiscountPolicy {
    public String customerType() { return "VIP"; }
    public int discountPercentage() { return 20; }
}
