package Numbers;

public class CountVowelsAndConsonents {
    public static void main(String[] args) {
        String str1 = "Hello";
        //op v = 2 , c = 3

        String vowels = "AEIOUaeiou";
        int v = 0;
        int c = 0;
        char[] arr = str1.toCharArray();

        int left = 0;
        int right  = arr.length-1;

        while(left<=right){
            if(vowels.indexOf(arr[left]) != -1){
                v++;
            }else{
                c++;
            }
            left++;
            
        }

        System.out.println("C: " + c);
        System.out.println("V: " + v);

    }
    
}
