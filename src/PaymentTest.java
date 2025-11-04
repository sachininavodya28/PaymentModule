public class PaymentTest {
    public static void main(String[] args) {

        Payable p1 = new CashOnDelivery(2500, "LKR");
        p1.validate();
        ((Payment)p1).processPayment();
        ((Payment)p1).generateReceipt();

        System.out.println();

        Payable p2 = new BankTransfer(5000, "LKR", "ACC123456");
        p2.validate();
        ((Payment)p2).processPayment();
        ((Payment)p2).generateReceipt();

        System.out.println();

        CreditCardPayment credit = new CreditCardPayment(10000, "LKR", "41111111", "Sachini", "12/30");
        credit.validate();
        credit.applyDiscount(10);
        credit.processPayment();
        System.out.println("Final amount to pay (after discount): " + credit.finalAmount());
        credit.generateReceipt();

        System.out.println();

        DebitCardPayment debit = new DebitCardPayment(8000, "LKR", "5111111", "Navodya", "10/29");
        debit.applyDiscount(5);
        debit.processPayment();
        System.out.println("Final amount to pay (after discount): " + debit.finalAmount());
        debit.generateReceipt();
    }
}
