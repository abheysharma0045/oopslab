class BankAccount {
    private int accountNumber;
    private String accountHolderName;
    private double balance;

    // Constructor with zero opening balance
    public BankAccount(int accountNumber, String name) {
        this(accountNumber, name, 0.0);
    }

    // Constructor with a specified opening balance
    public BankAccount(int accountNumber, String name, double openingBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = name;
        this.balance = Math.max(0, openingBalance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
        }
    }

    public void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.printf("Balance: %.2f%n", balance);
    }
}

public class BankAccountConstructorOverloading {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(1001, "Aamir");
        BankAccount a2 = new BankAccount(1002, "Sara", 5000);

        a1.deposit(2000);
        a2.withdraw(1500);

        System.out.println("Account 1");
        a1.displayBalance();
        System.out.println("\\nAccount 2");
        a2.displayBalance();
    }
}
