package Strings;

import java.util.HashSet;

public class longestsubstring {
    public static void main(String[] args) {
        String str = "abcdab"; // len -4
        int left = 0;
        int maxLength = 0;
        int longestStart = 0;

        HashSet<Character> set = new HashSet<>();

        for (int right = 0; right < str.length(); right++) {

            while (set.contains(str.charAt(right))) {
                set.remove(str.charAt(left));
                left++;
            }

            set.add(str.charAt(right));

            if (right - left + 1 > maxLength) {
                maxLength = right - left + 1;
                longestStart = left;
            }

        }

        System.out.println(maxLength);
        System.out.println(str.substring(longestStart, maxLength + longestStart));
    }

}
