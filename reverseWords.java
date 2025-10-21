public class ReverseWords {
    public static String reverseWords(String str) {
        String[] words = str.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if (i > 0) sb.append(" ");
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        String input = "  Java   is   powerful  ";
        System.out.println("Original: [" + input + "]");
        System.out.println("Reversed: [" + reverseWords(input) + "]");
    }
}
