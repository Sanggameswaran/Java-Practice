package Array;

public class TwoSumTwoPointer {
    public static void main(String[] args) {
        int[] arr = {0,1,2,5,7,8,9};
        int target = 7;

        int left = 0;
        int right = arr.length-1;

        while(left<right){
            int sum = arr[left]+arr[right];
            if(sum == target){
                   System.out.println(left+" "+right);
                   left++;
                   right--;
            }else if(arr[right]>target){
                right--;
            }
            else{
                left++;
            }
        }


    }
    
}
