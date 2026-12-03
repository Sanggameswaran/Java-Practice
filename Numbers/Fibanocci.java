package Numbers;

public class Fibanocci {
    public static void main(String[] args) {
        int first = 0;
        int second = 1;
        int third;
        int n = 10;

        System.out.print(first + " " + second);

        for (int i = 2; i <= n; i++) {
            third = first + second;

            System.out.print(" " + third);

            first = second;
            second = third;
        }

    }

}
