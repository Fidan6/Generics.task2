public class Invoice {
    private String id;
    private double amount;

    public Invoice(double amount, String id) {
        this.amount = amount;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "amount=" + amount +
                ", id='" + id + '\'' +
                '}';
    }
}
