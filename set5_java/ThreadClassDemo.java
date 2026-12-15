class AscendingThread extends Thread {
    public void run() {
        System.out.println(getName() + " (ascending):");
        for (int i = 1; i <= 10; i++) {
            System.out.println(getName() + " -> " + i);
        }
    }
}

class DescendingThread extends Thread {
    public void run() {
        System.out.println(getName() + " (descending):");
        for (int i = 10; i >= 1; i--) {
            System.out.println(getName() + " -> " + i);
        }
    }
}

public class ThreadClassDemo {
    public static void main(String[] args) {
        AscendingThread first = new AscendingThread();
        DescendingThread second = new DescendingThread();

        first.setName("AscendingThread");
        second.setName("DescendingThread");

        first.start();
        second.start();
    }
}
