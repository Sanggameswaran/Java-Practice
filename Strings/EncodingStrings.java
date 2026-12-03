package Strings;

public class EncodingStrings {
    public static void main(String[] args) {
        String str = "aaaccbbbda";
        int left = 0;
        int right = 0;
        int count = 0;

        StringBuilder sb = new StringBuilder();

        while (right < str.length()) {
            while (right < str.length() && str.charAt(left) == str.charAt(right)) {
                count++;
                right++;
            }
            sb = sb.append(str.charAt(left)).append(count);
            count = 0;
            left = right;

        }

        System.out.println(sb.toString());
    }

}
