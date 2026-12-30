package java8features.staticmethod;

public class Example1 implements TestStatic{
    public static void main(String[] args) {

    }

    @Override
    public void m1() {
        System.out.println("M1 method implemented in class Example1");
    }

    @Override
    public void m2(){
        System.out.println("M2 method implemented in class Example1");
    }

    // Static methods are not override ... Because it belongs to the class
    // To call static method in a implemented class we use this syntax:
    // InterfaceName.methodName();



}
