package Array;

import java.util.Arrays;

public class MoveZerostoEnd {
    public static void main(String[] args) {
        int[] nums = { 0, 1, 3, 0, 4, 0, 2, 1 };

        int z = 0;
        int nz = 0;

        while (nz < nums.length) {
            if (nums[nz] != 0) {
                int temp = nums[nz];
                nums[nz] = nums[z];
                nums[z] = temp;

                z++;
                nz++;

            } else {
                nz++;
            }

        }

        System.out.println(Arrays.toString(nums));
    }
}
