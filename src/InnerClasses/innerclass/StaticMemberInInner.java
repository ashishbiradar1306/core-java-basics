package InnerClasses.innerclass;

// Before Java 16 Static member's/methods are not allowed in normal Inner classes
// Why ?
// Suppose i have 2 classes A and B For Every instance of a non-static inner class is associated with an instance of its enclosing class and static means a single copy share for all the objects
// Then how It is possible

public class StaticMemberInInner {
    public static void main(String[]args){
        Outer3.Inner3.fun();
        Outer3.Inner3.accessX();
    }
}

class Outer3{
    class Inner3{
        Inner3(Inner3 inner3){

        }
        int y = 20;
        static int x =10;
        static void fun(){
            System.out.println("Hello Ashish");
        }
        static void accessX(){
            System.out.println(x);
        }
    }
}
