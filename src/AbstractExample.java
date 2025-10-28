abstract class PaymentMethod {
    // Common attributes
    protected double amount;

    // Constructor to set the payment amount
    public PaymentMethod(double amount) {
        this.amount = amount;
    }

    // Abstract method: each payment method should implement how the payment is processed
    public abstract void processPayment();

    // Common method for receipt generation
    public void generateReceipt() {
        System.out.println("Payment of $" + amount + " has been processed.");
    }
}

// Concrete class for Credit Card payment
class CreditCardPayment extends PaymentMethod {
    private String cardNumber;
    private String cardHolderName;

    public CreditCardPayment(double amount, String cardNumber, String cardHolderName) {
        super(amount);
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing credit card payment...");
        // Logic to process the credit card payment
    }
}

// Concrete class for PayPal payment
class PayPalPayment extends PaymentMethod {
    private String paypalEmail;

    public PayPalPayment(double amount, String paypalEmail) {
        super(amount);
        this.paypalEmail = paypalEmail;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing PayPal payment...");
        // Logic to process the PayPal payment
    }
}

// Concrete class for Bank Transfer payment
class BankTransferPayment extends PaymentMethod {
    private String bankAccountNumber;

    public BankTransferPayment(double amount, String bankAccountNumber) {
        super(amount);
        this.bankAccountNumber = bankAccountNumber;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing bank transfer payment...");
        // Logic to process the bank transfer payment
    }
}

// Main class to test the payment system
public class AbstractExample {
    public static void main(String[] args) {
        PaymentMethod creditCardPayment = new CreditCardPayment(100.50, "1234-5678-9876-5432", "John Doe");
        PaymentMethod paypalPayment = new PayPalPayment(200.75, "john.doe@example.com");
        PaymentMethod bankTransferPayment = new BankTransferPayment(150.30, "987654321");

        creditCardPayment.processPayment();
        creditCardPayment.generateReceipt();

        paypalPayment.processPayment();
        paypalPayment.generateReceipt();

        bankTransferPayment.processPayment();
        bankTransferPayment.generateReceipt();
    }
}