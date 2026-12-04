package InnerClasses;

public class Demo {
    public static void main(String[] args) {

        Outer outer = new Outer();

        Outer.Inner inner = new Outer.Inner(outer);
        inner.fun();
    }
}

// Static nested class
class Outer {

    private static int x = 4;
    int y;

    static class Inner {

        Outer outer;
        private String name;
        private static int number;

        Inner(Outer outer) {
            this.outer = outer;
        }

        void fun() {
            System.out.println(x);
            System.out.println(outer.y);
        }

        static void fun2() {

        }
    }
}