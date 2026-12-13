package vashnavi;

public class MethodDemo{
    public static void main(String[] args) {
        printMsg();
        addition(10,50);
        multiplication(20,20);
        division();

        MethodDemo obj = new MethodDemo();
    }

    // No return type no arg method
    public static void printMsg(){
        System.out.println("Hello world !");
    }


    // return type with argument
    public static int addition(int a, int b){
        int addition = a+b;
        System.out.println("Addition of two numbers are :"+addition);
        return addition;
    }

    // no return type with argument
    public static void multiplication(int a, int b){
        int multiplication = a * b;
        System.out.println("Multiplication of two numbers are : "+multiplication);
    }


    // return type without argument
    public static int division(){
        int a = 10;
        int b = 20;
        int division = a / b;
        System.out.println("Divison of two numbers are :"+division);
        return division;
    }
}
