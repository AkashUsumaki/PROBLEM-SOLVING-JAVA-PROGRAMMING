// Abstract Base Class
abstract class Payment {
    // Transaction ID must not be modified after it is generated
    final String transactionId;
    protected double amount;

    // Constructor
    Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    // Common transaction validation procedure - final so subclasses cannot alter it
    public final boolean validateTransaction() {
        if (transactionId == null || transactionId.trim().isEmpty()) {
            System.out.println("Validation Failed: Invalid Transaction ID.");
            return false;
        }
        if (amount <= 0) {
            System.out.println("Validation Failed [" + transactionId + "]: Amount must be greater than ₹0.");
            return false;
        }
        System.out.println("Validation Passed for Transaction ID: " + transactionId);
        return true;
    }

    // Abstract method: Payment processing differs for each payment method
    public abstract void processPayment();

    // Template method to execute validation followed by processing
    public final void executePayment() {
        System.out.println("----------------------------------------");
        if (validateTransaction()) {
            processPayment();
        }
    }
}

// Subclass 1: Credit Card Payment
class CreditCardPayment extends Payment {
    private String cardNumber;

    CreditCardPayment(String transactionId, double amount, String cardNumber) {
        super(transactionId, amount);
        this.cardNumber = cardNumber;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing Credit Card payment of ₹" + amount);
        System.out.println("Authorizing card ending with " + cardNumber.substring(cardNumber.length() - 4) + "...");
        System.out.println("Credit Card Payment Successful!");
    }
}

// Subclass 2: UPI Payment
class UPIPayment extends Payment {
    private String upiId;

    UPIPayment(String transactionId, double amount, String upiId) {
        super(transactionId, amount);
        this.upiId = upiId;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing UPI payment of ₹" + amount);
        System.out.println("Sending collect request to UPI ID: " + upiId + "...");
        System.out.println("UPI Payment Successful!");
    }
}

// Subclass 3: Net Banking Payment
class NetBankingPayment extends Payment {
    private String bankName;

    NetBankingPayment(String transactionId, double amount, String bankName) {
        super(transactionId, amount);
        this.bankName = bankName;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing Net Banking payment of ₹" + amount);
        System.out.println("Redirecting to " + bankName + " secure portal...");
        System.out.println("Net Banking Payment Successful!");
    }
}

// Driver Class
public class ECommercePayment {
    public static void main(String[] args) {
        // Parent references demonstrating runtime polymorphism
        Payment p1 = new CreditCardPayment("TXN-9001", 2499.0, "4532123456789012");
        Payment p2 = new UPIPayment("TXN-9002", 750.0, "akash@okaxis");
        Payment p3 = new NetBankingPayment("TXN-9003", 5200.0, "HDFC Bank");
        Payment invalid = new UPIPayment("TXN-9004", -100.0, "user@upi");

        System.out.println("=== E-Commerce Payment Gateway ===");
        p1.executePayment();
        p2.executePayment();
        p3.executePayment();
        invalid.executePayment();
    }
}