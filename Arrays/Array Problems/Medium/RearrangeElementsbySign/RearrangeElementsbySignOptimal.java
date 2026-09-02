
package RearrangeElementsbySign;

import java.util.*;
public class RearrangeElementsbySignOptimal {
    
    public static void alternateNumbers(int[] arr) {
        int n = arr.length;
        int pos = 0;
        int neg = 1;
        int[] arranged = new int[n];

        for (int i = 0; i < n; i++) {
            if (arr[i] > 0) {
                arranged[pos] = arr[i];
                pos += 2;
            } else if (arr[i] < 0) {
                arranged[neg] = arr[i];
                neg += 2;
            }
        }
        System.out.println(Arrays.toString(arranged));
    }

    public static void main(String args[]) {
        int[] arr = { 2,1,-3,-1,3,-2 };
        alternateNumbers(arr); 
    }
}

