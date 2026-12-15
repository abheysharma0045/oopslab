class NumberPrintingThread extends Thread {
    NumberPrintingThread(String name) {
        super(name);
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + ": " + i);
        }
    }
}

public class JoinMethodDemo {
    public static void main(String[] args) {
        NumberPrintingThread thread1 = new NumberPrintingThread("Thread1");
        NumberPrintingThread thread2 = new NumberPrintingThread("Thread2");
        NumberPrintingThread thread3 = new NumberPrintingThread("Thread3");

        try {
            thread1.start();
            thread1.join();

            thread2.start();
            thread2.join();

            thread3.start();
            thread3.join();

            System.out.println("All threads have completed execution.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread was interrupted.");
        }
    }
}
