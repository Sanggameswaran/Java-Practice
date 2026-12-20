package Array;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {

    static int[] twoSum(int[] arr, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];

            if (map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }
            map.put(arr[i], i);
        }
        return new int[] {}; // no pair found
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 5, 4, 3, 9, 1, 0, 8 };
        int target = 9;

        int[] result = twoSum(arr, target);
        System.out.println(Arrays.toString(result));
    }
}