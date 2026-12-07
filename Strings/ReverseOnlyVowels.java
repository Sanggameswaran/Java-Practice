package Strings;

public class ReverseOnlyVowels {
    public static void main(String[] args) {

        String str = "Hello";
        //op str = "Holle"

        String vowels = "AEIOUaeiou";
        char[] str1 = str.toCharArray();

        int left = 0;
        int right = str1.length-1;

        while(left<right){
            if(vowels.indexOf(str1[left]) == -1){
                left++;

            }else if(vowels.indexOf(str1[right]) == -1){
                right--;
            }else{
                char temp = str1[left];
                str1[left] = str1[right];
                str1[right] = temp;

                left++;
                right--;

            }
        }
        System.out.println(new String(str1));
        
    }
    
}
