package InnerClasses.staticinnerclass;


// Creating static inner class

public class Demo {
    public static void main(String[] args) {
        Outer outer = new Outer(); // Outer class Object
        Outer.Inner innerObj = new Outer.Inner(outer);
        innerObj.fun();

    }
}

class Outer {
    int y;
    static int x=5;

    // The static inner class can extends the class and implements the interfaces
    static class Inner extends Demo{

        // We can also use the access modifiers
        public String name = "Ashish";
        private int z;

        Outer outer;
        Inner(Outer outer){
            this.outer = outer;
        }

    void fun(){
        System.out.println(x); // We can access the static member/method of outer class in static inner class
        // System.out.println(y); But we cannot access the non static member/method of the Outer class in static inner class
        // The reason is Static member belongs to the class and non static member belongs to the object
        System.out.println("Hello Ashish");
    }


    // To access the outer non static member we need to pass the Outer reference in the method parameter
    void fun1(Outer outer){
        System.out.println(outer.y);
    }
    }

    class BankAccount{
        private static class InterestCalculator{
            static double calculateYearly(double principle, double rate){
                return principle * rate;
            }

           static double computeInterest(double principle){
                return InterestCalculator.calculateYearly(principle,0.09);
           }
        }
    }
}


