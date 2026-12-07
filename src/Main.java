public class Main {

    public static void main(String[] args) {

        PaymentProcessor processor = new PaymentProcessor();

        processor.processPayment(
                new CreditCardPayment(), 100.0
        );

        processor.processPayment(
                new PayPalPayment(), 200.0
        );

        processor.processPayment(
                new CashPayment(), 50.0
        );
    }
}