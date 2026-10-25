package strings;

public class CheckStringContainsOnlyAlphabets {
    public static void main(String[] args) {

        String str = "Java";
        boolean onlyAlphabets = true;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (!((ch >= 'A' && ch <= 'Z') ||
                    (ch >= 'a' && ch <= 'z'))) {
                onlyAlphabets = false;
                break;
            }
        }

        if (onlyAlphabets && !str.isEmpty()) {
            System.out.println("String contains only alphabets");
        } else {
            System.out.println("String does not contain only alphabets");
        }
    }
}
