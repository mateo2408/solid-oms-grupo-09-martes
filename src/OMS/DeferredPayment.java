package OMS;

public class DeferredPayment extends Payment {
    @Override
    protected long collectNow(long amountCents) { return 0; }
}
