import java.util.*;

public class Main {
    public static void main(String[] args) {
        String name = "Anuradha";

        HashMap<Character, Integer> map = new LinkedHashMap<>();

        for (char ch : name.toLowerCase().toCharArray()) {
            if (Character.isLetter(ch)) {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}