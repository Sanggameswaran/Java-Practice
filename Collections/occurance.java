package Collections;
import java.util.LinkedHashMap;

public class occurance {
    public static void main(String[] args) {
        String str = "Hello";
        char[] c = str.toCharArray();

        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

        for (char c1 : c) {
            map.put(c1, map.getOrDefault(c1, 0) + 1);
        }
        System.out.println(map);
    }

}
