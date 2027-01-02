package multithreading;

class SharedData {

    int data;
    boolean available = false;

    // Producer method
    synchronized void produce(int value)
            throws InterruptedException {

        while (available) {
            wait();
        }

        data = value;
        System.out.println("Produced: " + data);

        available = true;
        notify();
    }

    // Consumer method
    synchronized void consume()
            throws InterruptedException {

        while (!available) {
            wait();
        }

        System.out.println("Consumed: " + data);

        available = false;
        notify();
    }
}

public class ProducerConsumer {

    public static void main(String[] args) {

        SharedData obj = new SharedData();

        // Producer Thread
        Thread t1 = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    obj.produce(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Consumer Thread
        Thread t2 = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    obj.consume();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        t1.start();
        t2.start();
    }
}