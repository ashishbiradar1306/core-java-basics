
package strings;

public class ConvertFirstLetterToUppercase {
    public static void main(String[] args) {
        String str = "java Programming";
        char [] chArray = str.toCharArray();
        chArray[0]=Character.toUpperCase(chArray[0]);
        String newStr = String.valueOf(chArray);
        System.out.println(newStr);
    }
}
