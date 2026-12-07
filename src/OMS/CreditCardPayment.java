package OMS;

class CreditCardPayment extends Payment implements PaymentMethod {

    @Override
    protected long collectNow(long amountCents) {
        return amountCents;
    }

    public void process(double amount) {
        System.out.println(
                "Processing Credit Card payment of $" + amount
        );
    }
}