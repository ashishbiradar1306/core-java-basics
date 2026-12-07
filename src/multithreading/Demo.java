package multithreading;

public class Demo {
    public static void main(String[]args){
        Thread t1 = new Thread();
        t1.start();
    }
}

class MyThread extends Thread{
@Override
    public void run(){
    System.out.println("Thread is running");
    // t1.start -> jvm asks os to create new thread -> Thread gets stack/pc space, thread executes run()
}
}