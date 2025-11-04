public interface Payable {
    boolean validate();     // Generic validation
    String getReference();  // Returns a unique reference or ID
}

