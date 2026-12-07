public class Main {

    public static void showBird(Bird bird) {
        bird.display();
    }

    public static void makeBirdFly(FlyingBird bird) {
        bird.fly();
    }

    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        processor.processPayment(new CreditCardPayment(), 100.0);
        processor.processPayment(new PayPalPayment(), 200.0);
        processor.processPayment(new CashPayment(), 50.0);

        Sparrow sparrow = new Sparrow();
        Penguin penguin = new Penguin();
        Eagle eagle = new Eagle();

        showBird(sparrow);
        showBird(penguin);
        showBird(eagle);

        makeBirdFly(sparrow);
        makeBirdFly(eagle);
    }
}