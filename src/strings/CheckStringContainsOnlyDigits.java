package strings;

public class CheckStringContainsOnlyDigits {
    public static void main(String[] args) {

        String str = "Java Programming 123";
        boolean onlyDigits = true;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch < '0' || ch > '9') {
                onlyDigits = false;
                break;
            }
        }

        if (onlyDigits && !str.isEmpty()) {
            System.out.println("String contains only digits");
        } else {
            System.out.println("String does not contain only digits");
        }
    }
}

