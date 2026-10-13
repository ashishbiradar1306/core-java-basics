package multithreading;

public class GetPriorityAndSetPriority {
    public static void main(String[]args){
        Thread t1 = new Thread(()->{
            System.out.println("Custom thread is runiing");
        });

        Thread t2 = new Thread(()->{
            System.out.println("Custom thread is runiing");
        });

        t1.start();
        System.out.println(t1.getPriority());

        t2.start();
        System.out.println(t1.getPriority());

        t1.setPriority(10);
        System.out.println(t1.getPriority());
    }
}

/*
Priority in Java:
MAX_PRIORITY : 10
MIN_PRIORITY : 1
NORM_PRIORITY : 5
 */