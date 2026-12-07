package OMS;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class DiscountCalculator {
    private final Map<String, DiscountPolicy> policies = new HashMap<>();

    public DiscountCalculator() {
        this(new RegularDiscountPolicy(), new PremiumDiscountPolicy(),
                new OtherDiscountPolicy());
    }

    public DiscountCalculator(DiscountPolicy... policies) {
        for (DiscountPolicy policy : policies) {
            Objects.requireNonNull(policy, "policy");
            DiscountPolicy previous = this.policies.put(policy.customerType(), policy);
            if (previous != null) {
                throw new IllegalArgumentException(
                        "Duplicate discount policy for " + policy.customerType());
            }
        }
    }

    public long finalAmount(Order order) {
        DiscountPolicy policy = policies.get(order.getCustomerType());
        int percentage = policy == null ? 0 : policy.discountPercentage();
        return order.getTotalCents() - order.getTotalCents() * percentage / 100;
    }
}
