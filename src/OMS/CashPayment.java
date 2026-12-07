package OMS;

class CashPayment implements PaymentMethod {

    public void process(double amount) {
        System.out.println(
                "Processing Cash payment of $" + amount
        );
    }
}