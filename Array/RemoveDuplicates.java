package Array;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arr = { 1, 1, 2, 2, 6, 6, 8, 9, 10 };
        int dup = 0;
        for (int i = 1; i < arr.length; i++) {

            if (arr[dup] != arr[i]) {
                dup++;
                arr[dup] = arr[i];
            }
        }
        for (int k = 0; k <= dup; k++) {
            System.out.print(arr[k] + " ");
        }

    }
}