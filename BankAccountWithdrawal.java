class BankAccount {
    private String accountNumber;
    private double balance;

    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void withdraw(double amount) throws Exception {
        if (amount > balance) {
            throw new Exception("Insufficient account balance.");
        }
        if (amount <= 0) {
            throw new Exception("Withdrawal amount must be greater than zero.");
        }
        balance -= amount;
        System.out.printf("Withdrawal successful. Amount: Rs. %.2f%n", amount);
    }

    void displayBalance() {
        System.out.println("Account: " + accountNumber);
        System.out.printf("Available balance: Rs. %.2f%n", balance);
    }
}

public class BankAccountWithdrawal {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("AC102030", 5000);

        try {
            account.withdraw(1500);
            account.withdraw(6000); // Demonstrates insufficient-balance exception
        } catch (Exception e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        } finally {
            System.out.println("Transaction attempt completed.");
            account.displayBalance();
        }
    }
}
