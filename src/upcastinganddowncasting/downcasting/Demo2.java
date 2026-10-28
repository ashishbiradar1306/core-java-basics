package upcastinganddowncasting.downcasting;

public class Demo2 {
    public static void main(String[]args){
        Object obj = "Ashish";
        String str = (String) obj;
        System.out.println(str);

        Object obj2 = 10;
        String str2 = (String) obj2;
        System.out.println(str2);
    }
}
