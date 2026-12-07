package Numbers;

public class PrimeNumber {
    public static void main(String[] args) {
        int num = 170;
        boolean isPrime = true;

        if(num<=1){
            isPrime = false;
        }

        for(int i=2;i<=num/2;i++){
            if(num%i==0){
                isPrime = false;
            }else{
                isPrime = true;
            }
        }
        if(isPrime==true){
            System.out.println("Number is prime");
        }else{
            System.out.println("Number is not prime");
        }
    }
    
}
