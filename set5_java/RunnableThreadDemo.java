class EvenNumberTask implements Runnable {
    public void run() {
        for (int i = 2; i <= 20; i += 2) {
            System.out.println(Thread.currentThread().getName() + ": " + i);
        }
    }
}

class OddNumberTask implements Runnable {
    public void run() {
        for (int i = 1; i <= 19; i += 2) {
            System.out.println(Thread.currentThread().getName() + ": " + i);
        }
    }
}

public class RunnableThreadDemo {
    public static void main(String[] args) {
        Thread evenThread = new Thread(new EvenNumberTask(), "EvenThread");
        Thread oddThread = new Thread(new OddNumberTask(), "OddThread");

        evenThread.start();
        oddThread.start();
    }
}
