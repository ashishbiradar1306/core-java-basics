package InnerClasses.innerclass;

// Inner class :
// 1) To create an object of Inner class first we need to create a object of Outer class
public class Demo {
    public static void main(String[] args) {
        Outer outerObj = new Outer();
        Outer.Inner innerObj = outerObj.new Inner();

        innerObj.fun();
        innerObj.add();


        // When we don't need a Outer reference then we cna directly create object of Outer and Inner in a single line
        //Outer.Inner inner = new Outer().new Inner();

    }
}

class Outer {
    class Inner {
        int x = 5;
        int y = 5;

        void add() {
            int addition = x + y;
            System.out.println("Addition Is :" + addition);
        }

        void fun() {
            System.out.println("Hello");
        }

    }
}
