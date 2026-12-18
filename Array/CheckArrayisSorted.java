package Array;

public class CheckArrayisSorted {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 5, 7, 8 };
        boolean isSorted = true;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < arr[i - 1]) {
                isSorted = false;
                break;
            }

        }
        if (isSorted) {
            System.out.println("Sorted");
        } else {
            System.out.println("Unsorted");
        }

    }

}
