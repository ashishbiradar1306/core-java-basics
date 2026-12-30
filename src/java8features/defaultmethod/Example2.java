package java8features.defaultmethod;

public class Example2 implements TestDefault {
    public static void main(String[] args) {
        Example2 obj = new Example2();
        obj.demo();
        obj.show();
        obj.callDefault();

        obj.fun(); // Overrided method

    }
    @Override
    public void demo() {
        System.out.println("Hello from Example 2");
    }

    @Override
    public void show(){
        System.out.println("Hello from Example 2");
    }

    // To access the default method of interface in Implemented class we use this syntax :
    // InterfaceName.SuperKeyword.Methodname();

    // To call the Default method of interface in implemented class
    // We need to create another instance method
    // Why ?
    // We can call default method from main method?
    // We cannot call the default method from static because default is non static and we cannot access the instance/method from static/main method
    public void callDefault(){
        TestDefault.super.fun();
    }

    // The default method of interface can be override in implemented classes
    @Override
    public void fun(){
        System.out.println("Default overrided method");
    }

    // To call the overriden default method we can call the method by using creating an object
    // To call the default method written inside the interface then we can simply use this syntax: interfaceName.super.methodName();
}
