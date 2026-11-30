package Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class firstNonrepchar {
    public static void main(String[] args) {
        String str = "I am bad";
        char[] arr = str.toLowerCase().toCharArray();

        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

        for (char c : arr) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {

            if (entry.getValue() == 1) {
                System.out.println(entry.getKey());
                break;
            }

        }
    }

}
