package multithreading;

public class NewDemo {
    public static void main(String[] args) {

        newThread runRef = new newThread();

        Thread newThread1 = new Thread(runRef);

        newThread1.start();
    }
}

class newThread implements Runnable {

    @Override
    public void run() {
        System.out.println(
                "New thread is created by implementing Runnable interface"
        );
    }
}