package multithreading;

public class SleepMethod {
    public static void main(String[]args){
        // sleep()
        System.out.println("Main thread starts");
        try{
            Thread.sleep(2000);
        }catch(InterruptedException e){}
        System.out.println("Main Thread ends");
    }
}

// thread.sleep() -> RUNNABLE
// thread.sleep(1000) -> TimedWaiting
