import java.util.ArrayList;

class Payment {
    protected String payerName;
    protected double amount;

    Payment(String payerName, double amount) {
        this.payerName = payerName;
        this.amount = amount;
    }

    boolean processPayment() {
        if (amount <= 0) {
            System.out.println("Invalid payment amount.");
            return false;
        }
        System.out.println("Generic payment processed.");
        return true;
    }

    boolean processPayment(String transactionReference) {
        System.out.println("Transaction reference: " + transactionReference);
        return processPayment();
    }

    void printSummary() {
        System.out.println("Payer: " + payerName + ", Amount: " + amount);
    }
}

class CreditCardPayment extends Payment {
    private String cardNumber;

    CreditCardPayment(String name, double amount, String cardNumber) {
        super(name, amount);
        this.cardNumber = cardNumber;
    }

    @Override
    boolean processPayment() {
        if (amount <= 0) {
            System.out.println("Invalid credit card amount.");
            return false;
        }
        System.out.println("Credit card payment approved for card ending "
                + cardNumber.substring(Math.max(0, cardNumber.length() - 4)));
        return true;
    }
}

class UPIPayment extends Payment {
    private String upiId;

    UPIPayment(String name, double amount, String upiId) {
        super(name, amount);
        this.upiId = upiId;
    }

    @Override
    boolean processPayment() {
        if (amount <= 0) {
            System.out.println("Invalid UPI amount.");
            return false;
        }
        System.out.println("UPI payment sent from " + upiId);
        return true;
    }
}

class NetBankingPayment extends Payment {
    private String bankName;

    NetBankingPayment(String name, double amount, String bankName) {
        super(name, amount);
        this.bankName = bankName;
    }

    @Override
    boolean processPayment() {
        if (amount <= 0) {
            System.out.println("Invalid net banking amount.");
            return false;
        }
        System.out.println("Net banking payment processed through " + bankName);
        return true;
    }
}

public class EcommerceOrderPaymentProcessing {
    public static void main(String[] args) {
        ArrayList<Payment> payments = new ArrayList<>();

        payments.add(new CreditCardPayment("Aamir", 2500, "1234567812345678"));
        payments.add(new UPIPayment("Sara", 1200, "sara@upi"));
        payments.add(new NetBankingPayment("Rahul", 3500, "SBI"));
        payments.add(new UPIPayment("Neha", -100, "neha@upi"));

        int transactionNumber = 1;
        for (Payment payment : payments) {
            System.out.println("\\nTransaction " + transactionNumber++);
            boolean successful = payment.processPayment("TXN-" + transactionNumber);
            payment.printSummary();
            System.out.println("Status: " + (successful ? "SUCCESS" : "FAILED"));
        }
    }
}
