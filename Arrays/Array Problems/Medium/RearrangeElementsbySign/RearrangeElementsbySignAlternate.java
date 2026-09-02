package RearrangeElementsbySign;

import java.util.*;


public class RearrangeElementsbySignAlternate {

    public static int[] alternateNumbers(int[] arr) {
        int n = arr.length;

        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();

        for (int x : arr) {
            if (x > 0) pos.add(x);
            else neg.add(x);
        }

        int[] result = new int[n];

        int i = 0; // index for result
        int p = 0; // index for pos
        int q = 0; // index for neg

        while (p < pos.size() && q < neg.size()) {
            result[i++] = pos.get(p++);
            result[i++] = neg.get(q++);
        }

        while (p < pos.size()) {
            result[i++] = pos.get(p++);
        }

        while (q < neg.size()) {
            result[i++] = neg.get(q++);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, -4, -5, 3, 6,10,9,12};
        System.out.println(Arrays.toString(alternateNumbers(arr)));
    }
}

