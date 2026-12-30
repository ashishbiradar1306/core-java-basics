package java8features.staticmethod;

public interface TestStatic {
    public abstract void m1();
    public abstract void m2();

    static void staticMethod(){
        System.out.println("Static method introduce in java 8");
    }
}
