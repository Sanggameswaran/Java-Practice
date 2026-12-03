package Strings;
public class Swaptwostrwothirdvarialble {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "World";

        str1 = str1.concat(str2);
        //HelloWorld
        str2 = str1.substring(0, str1.length() - str2.length());//0,5

        str1 = str1.substring(5);

        System.out.println(str1);
        System.out.println(str2);
    }

}
