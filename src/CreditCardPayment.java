public class CreditCardPayment extends CardPayment implements Discount {

    private double discountedAmount;

    public CreditCardPayment(double amount, String currency, String cardNumber, String cardHolder, String expiryDate) {
        super(amount, currency, cardNumber, cardHolder, expiryDate);
    }

    @Override
    public void processPayment() {
        if (validate()) {
            status = "COMPLETED";
            System.out.println("Credit Card Payment processed successfully!");
        } else {
            status = "FAILED";
            System.out.println("Credit Card validation failed!");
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
