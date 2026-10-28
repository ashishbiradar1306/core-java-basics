package demo;

public class WihGenericDemo {
    public static void main(String[]args){
    WithGeneric<Integer,String> obj = new WithGeneric<>(23,"Ashish");
    System.out.println(obj.first + " " + obj.second);
    }
}
class WithGeneric<T,U>{
    T first;
    U second;
    WithGeneric(T first , U second){
    this.first=first;
    this.second=second;
    }
}
