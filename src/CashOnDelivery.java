public class CashOnDelivery extends Payment {

    public CashOnDelivery(double amount, String currency) {
        super(amount, currency);
    }

    @Override
    public boolean validate() {
        System.out.println("Validating Cash On Delivery order...");
        // Example: Always valid if amount > 0
        return amount > 0;
    }

    @Override
    public void processPayment() {
        if (validate()) {
            status = "COMPLETED";
            System.out.println("Payment completed on delivery.");
        } else {
            status = "FAILED";
            System.out.println("Payment validation failed!");
        }
    }
}