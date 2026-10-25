
package strings;

// Count the total number of words in a String
public class CountWordsInString {
    public static void main(String[] args) {

        int wordCount = 1;
        String str = "Java Programming";

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {
                wordCount++;
            }
        }
        System.out.println("Total words: " + wordCount);
    }
}
