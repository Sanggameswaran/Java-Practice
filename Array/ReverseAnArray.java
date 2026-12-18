package Array;

import java.util.Arrays;

public class ReverseAnArray {
    public static void main(String[] args) {
        //int arr[] = {2,3,4,1,6,10,15};
        String arr[] = {"a","b","c","d"};

        int left = 0;
        int right = arr.length-1;

        while(left<right){

            String temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }

        System.out.println(Arrays.toString(arr));

    }
    
}
