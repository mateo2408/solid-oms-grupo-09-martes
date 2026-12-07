package OMS;

class PayPalPayment implements PaymentMethod {

    public void process(double amount) {
        System.out.println(
                "Processing PayPal payment of $" + amount
        );
    }
}