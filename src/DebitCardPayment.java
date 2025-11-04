public class DebitCardPayment extends CardPayment implements Discount {

    private double discountedAmount;

    public DebitCardPayment(double amount, String currency, String cardNumber, String cardHolder, String expiryDate) {
        super(amount, currency, cardNumber, cardHolder, expiryDate);
    }

    @Override
    public void processPayment() {
        if (validate()) {
            status = "COMPLETED";
            System.out.println("Debit Card Payment processed successfully!");
        } else {
            status = "FAILED";
            System.out.println("Debit Card validation failed!");
        }
    }

    @Override
    public double applyDiscount(double percent) {
        discountedAmount = amount * (1 - percent / 100);
        System.out.println("Discount applied: " + percent + "%");
        return discountedAmount;
    }

    @Override
    public double finalAmount() {
        return discountedAmount > 0 ? discountedAmount : amount;
    }
}
