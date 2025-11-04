import java.util.UUID;

public abstract class Payment implements Payable {
    protected double amount;
    protected String currency;
    protected String status;
    protected String referenceId;

    public Payment(double amount, String currency) {
        this.amount = amount;
        this.currency = currency;
        this.status = "PENDING";
        this.referenceId = "TXN-" + UUID.randomUUID().toString().substring(0, 6);
    }

    // Abstract method (must be implemented by subclasses)
    public abstract void processPayment();

    // Partial interface implementation
    @Override
    public String getReference() {
        return referenceId;
    }

    // generateReceipt() is concrete
    public void generateReceipt() {
        System.out.println("----- RECEIPT -----");
        System.out.println("Reference ID: " + getReference());
        System.out.println("Amount: " + amount + " " + currency);
        System.out.println("Status: " + status);
        System.out.println("-------------------");
    }
}
