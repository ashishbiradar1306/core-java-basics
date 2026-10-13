package multithreading;

public class GetNameAndGetID {
    public static void main(String[]args){
        Thread t1 = new Thread(()->{
           System.out.println(Thread.currentThread().getName());
           System.out.println(Thread.currentThread().getId());
        });
        t1.start();
    }
}
