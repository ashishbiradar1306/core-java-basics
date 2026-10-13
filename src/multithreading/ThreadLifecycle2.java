package multithreading;

public class ThreadLifecycle2 {
    public static void main() throws InterruptedException {
        System.out.println("Main thread starts :");
        Thread t1 = new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
            }
            System.out.println("Thread-0 starts");
        });
        t1.start();
        t1.join(); // It takes into Waiting state
        t1.join(1000); // It takes into TimedWaitingState
        System.out.println("Main Thread ends");
    }
}
