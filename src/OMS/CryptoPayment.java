package OMS;

public class CryptoPayment implements PaymentMethod {

    public void process(double amount) {
        System.out.println(
                "Processing Crypto payment of $" + amount
        );
    }
}