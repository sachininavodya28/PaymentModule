import java.util.ArrayList;
import java.util.List;

public class PaymentTest {
    public static void main(String[] args) {
        // Create different payment types
        Payment cod = new CashOnDelivery(2500, "LKR", "Matara, Sri Lanka");
        Payment bank = new BankTransfer(5000, "LKR", "BOC Bank", "123456789", "REF2025");
        Payment credit = new CreditCardPayment(10000, "USD", "4111111111111111", "Sachini Navodya", "12/28", 20000);
        Payment debit = new DebitCardPayment(4500, "LKR", "5111111111111111", "Sachini Navodya", "06/27", 8000);

        // Add to list (polymorphism)
        List<Payment> payments = new ArrayList<>();
        payments.add(cod);
        payments.add(bank);
        payments.add(credit);
        payments.add(debit);

        // Process and generate receipts
        for (Payment p : payments) {
            p.processPayment();
            p.generateReceipt();
            System.out.println("--------------------------------");
        }
    }
}
