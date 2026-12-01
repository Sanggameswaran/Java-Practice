package Strings;

import java.util.HashSet;

public class longestsubstring {
    public static void main(String[] args) {
        String str = "abcdab"; // len -4
        int start = 0;
        int maxLength = 0;
        int longestStart = 0;

        HashSet<Character> set = new HashSet<>();

        for (int end = 0; end < str.length(); end++) {

            while (set.contains(str.charAt(end))) {
                set.remove(str.charAt(start));
                start++;
            }

            set.add(str.charAt(end));

            if (end - start + 1 > maxLength) {
                maxLength = end - start + 1;
                longestStart = start;
            }

        }

        System.out.println(maxLength);
        System.out.println(str.substring(longestStart, maxLength + longestStart));
    }

}
