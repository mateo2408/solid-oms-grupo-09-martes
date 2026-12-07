package OMS;

public abstract class Payment {
    /**
     * Processes a non-negative amount in cents and returns the amount collected now.
     * The result must be between zero and the requested amount, inclusive.
     */
    public final long pay(long amountCents) {
        if (amountCents < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }

        long collected = collectNow(amountCents);
        if (collected < 0 || collected > amountCents) {
            throw new IllegalStateException(
                    "Payment must collect between zero and the requested amount");
        }
        return collected;
    }

    protected abstract long collectNow(long amountCents);
}
