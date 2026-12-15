class BankAccount {
    private int balance = 10000;

    synchronized void withdraw(int amount) {
        String threadName = Thread.currentThread().getName();
        System.out.println(threadName + " is attempting to withdraw Rs. " + amount);

        if (balance >= amount) {
            balance -= amount;
            System.out.println(threadName + " withdrawal successful.");
            System.out.println("Remaining balance: Rs. " + balance);
        } else {
            System.out.println(threadName + " withdrawal failed: insufficient balance.");
        }
    }

    int getBalance() {
        return balance;
    }
}

public class BankAccountSynchronization {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        Thread t1 = new Thread(() -> account.withdraw(7000), "Thread-1");
        Thread t2 = new Thread(() -> account.withdraw(7000), "Thread-2");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread was interrupted.");
        }

        System.out.println("Final balance: Rs. " + account.getBalance());
    }
}
