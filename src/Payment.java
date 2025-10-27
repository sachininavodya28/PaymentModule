public class Payment {
    private double amount;
    private String currency;
    private String status;

    // Constructor
    public Payment(double amount, String currency) {
        this.amount = amount;
        this.currency = currency;
        this.status = "PENDING";
    }

    // Getters and Setters
    public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Common Methods
    public void processPayment() {
        System.out.println("Processing generic payment...");
    }

    public void generateReceipt() {
        System.out.println("Receipt for amount " + amount + " " + currency);
    }

    public void markAsCompleted() {
        this.status = "COMPLETED";
        System.out.println("Payment marked as COMPLETED.");
    }
}