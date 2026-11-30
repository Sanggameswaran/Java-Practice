package Strings;
public class removeDuplicate {
    public static void main(String[] args) {
        String str = "Hello";
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (result.indexOf(c) == -1) {
                result += c;
            }
        }
        System.out.println(result);
    }
}