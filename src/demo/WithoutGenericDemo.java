package demo;

public class WithoutGenericDemo {
    public static void main(String[]args){
        WithoutGeneric obj = new WithoutGeneric(23,"Ashish");
        System.out.println(obj.first + " " + obj.second);
    }
}

class WithoutGeneric{
    int first;
    String second;
    WithoutGeneric(int first, String second){
        this.first=first;
        this.second=second;
    }
}
