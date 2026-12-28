package InnerClasses.staticinnerclass;

// Declaring non static member in static inner class and accessing it
public class NonStaticMember {

}

class Outer1 {

    private static class Inner {
        int y = 10;
        static int x = 50;

        void getY() {
            System.out.println("Y :" + y);
        }

        void addition() {
            int add = x + y;
            System.out.println("Addition is :" + add);
        }
    }

    public static void main(String[] args) {
        Outer1.Inner objInner = new Outer1.Inner();
        objInner.addition();
        objInner.getY();
    }
}