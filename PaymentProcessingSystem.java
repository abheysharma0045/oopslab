interface Payment {
    void makePayment(double amount);
    void generateReceipt();
}

class CreditCardPayment implements Payment {
    private double amount;

    public void makePayment(double amount) {
        this.amount = amount;
        System.out.printf("Credit card payment of Rs. %.2f processed.%n", amount);
    }

    public void generateReceipt() {
        System.out.printf("Credit Card Receipt: Rs. %.2f%n", amount);
    }
}

class UPIPayment implements Payment {
    private double amount;

    public void makePayment(double amount) {
        this.amount = amount;
        System.out.printf("UPI payment of Rs. %.2f processed using UPI.%n", amount);
    }

    public void generateReceipt() {
        System.out.printf("UPI Receipt: Rs. %.2f%n", amount);
    }
}

class CashPayment implements Payment {
    private double amount;

    public void makePayment(double amount) {
        this.amount = amount;
        System.out.printf("Cash payment of Rs. %.2f received.%n", amount);
    }

    public void generateReceipt() {
        System.out.printf("Cash Receipt: Rs. %.2f%n", amount);
    }
}

public class PaymentProcessingSystem {
    public static void main(String[] args) {
        Payment[] payments = {
            new CreditCardPayment(), new UPIPayment(), new CashPayment()
        };

        for (Payment payment : payments) {
            payment.makePayment(1500.00);
            payment.generateReceipt();
            System.out.println();
        }
    }
}
