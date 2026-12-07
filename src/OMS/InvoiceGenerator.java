package OMS;

public class InvoiceGenerator {
    public String generateInvoice(
            Order order, long amount, long collected){
        return "InVOICE" + order.getId() + " | total cents=" + amount +
                " | collected cents=" + collected;
    }
}
