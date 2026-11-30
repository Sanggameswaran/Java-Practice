package Strings;
public class reverseSentence {
    public static void main(String[] args) {
        String str = "Hellow World";
        String[] word = str.split(" ");

        StringBuilder sb = new StringBuilder();

        for(int i=word.length-1; i>=0; i--){
            sb.append(word[i]);
            sb.append(" ");
        }
        System.out.println(sb);
    }
    
}


//Since string is immuatable normal add like reverse string make more lops and copying
//So string builder is used to make the string mutable and and avoild new string creation

