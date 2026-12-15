class SharedBuffer {
    private Integer value = null;

    synchronized void produce(int number) throws InterruptedException {
        while (value != null) {
            wait();
        }

        value = number;
        System.out.println("Producer produced: " + number);
        notify();
    }

    synchronized int consume() throws InterruptedException {
        while (value == null) {
            wait();
        }

        int number = value;
        value = null;
        System.out.println("Consumer consumed: " + number);
        notify();
        return number;
    }
}

public class ProducerConsumer {
    public static void main(String[] args) {
        SharedBuffer buffer = new SharedBuffer();

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.produce(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Producer");

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.consume();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Consumer");

        producer.start();
        consumer.start();

        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread was interrupted.");
        }

        System.out.println("Producer-Consumer task completed.");
    }
}
