package InnerClasses.localinnerclass;

// Local classes: A class declared in any block like method,loops if
public class Demo {
    public static void main(String[] args) {

    }
}

class Outer{
void fun(){
    class Local{
        void greet(){
            System.out.println("Hello");
        }
    }
    Local local = new Local();
    local.greet();
}
}

// We can use local class in a
/*
1) Constructor
2) Method
3) Loop
4) If
5) Static block
 */