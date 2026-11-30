package Strings;
public class reverseSentenceWithoutChangeitsPOS {
    public static void main(String[] args) {
        String str = "Hellow World";
        String result = "";
        String[] words = str.split(" ");

        for (String word : words) {
            for (int i = word.length() - 1; i >= 0; i--) {
                result += word.charAt(i);
            }
            result += " ";
        }
        System.out.println(result.trim());

    }
}
