
package RearrangeElementsbySign;

import java.util.*;

public class RearrangeElementsbySignBrute {
    
    public static ArrayList<Integer> alternateNumbers(int[] arr) {
        int n = arr.length;
        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();
        ArrayList<Integer> arranged = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (arr[i] > 0) {
                pos.add(arr[i]);
            } else if (arr[i] < 0) {
                neg.add(arr[i]);
            }
        }

        for (int i = 0; i < n / 2; i++) {
            arranged.add(pos.get(i));
            arranged.add(neg.get(i));
        }
        return arranged;
    }

    public static void main(String args[]) {
        int[] arr = { 2,1,-3,-1,3,-2 };
        System.out.println(alternateNumbers(arr));
    }
}

