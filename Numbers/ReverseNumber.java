package Numbers;

public class ReverseNumber {
    public static void main(String[] args) {
        
        int num = 123;
        int reverse = 0;

        while (num!=0) {

            int dig = num%10;
            reverse = reverse*10+dig;
            num = num/10;
            
        }
       System.out.println(reverse);

    }
    
}
