package InnerClasses.innerclass;

public class SameVariable {
    public static void main(String[] args) {
    Outer2 outerObj = new Outer2();
    Outer2.Inner2 innerObj = outerObj.new Inner2();
    innerObj.demo();
    innerObj.demo2();
    }
}

// When same name variable present inside the Inner and Outer both class and and you trying to access that variable first in a
// Inner then it give priority to the Inner class variable first and

class Outer2 {
    int x = 10;

    class Inner2 {
        int x = 20;

        void demo() {
            System.out.println("Inner :" + x);
        }

        // To access the Outer class member we can use Class name and this and access it
        void demo2() {
            System.out.println("Outer :" + Outer2.this.x);
        }
    }
}