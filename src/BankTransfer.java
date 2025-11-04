public class BankTransfer extends Payment {

    private String bankAccount;

    public BankTransfer(double amount, String currency, String bankAccount) {
        super(amount, currency);
        this.bankAccount = bankAccount;
    }

    @Override
    public boolean validate() {
        System.out.println("Validating Bank Transfer...");
        return bankAccount != null && !bankAccount.isEmpty();
    }

    @Override
    public void processPayment() {
        if (validate()) {
            status = "COMPLETED";
            System.out.println("Bank transfer successful from account: " + bankAccount);
        } else {
            status = "FAILED";
            System.out.println("Bank transfer validation failed!");
        }
    }
}