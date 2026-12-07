package OMS;

class OrderProcessor {

    private final NotificationService notificationService;

    public OrderProcessor(
            NotificationService notificationService) {

        this.notificationService = notificationService;
    }

    public void processOrder(String order) {

        System.out.println("Processing order: " + order);

        notificationService.send(
                "Order processed: " + order
        );
    }
}