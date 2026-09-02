package LeadersInArray;

import java.util.ArrayList;
import java.util.Collections;

public class LeadersInArrayOptimal {

     public static ArrayList<Integer> leader(int[] arr) {
        ArrayList<Integer> leaders = new ArrayList<>();
        int max = Integer.MIN_VALUE;

        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] > max) {
                leaders.add(arr[i]);
                max = arr[i];
            }
        }

        Collections.reverse(leaders);
        return leaders;
    }

    public static void main(String[] args) {
        int[] arr = {10, 22, 12, 3, 0, 6};
        System.out.println(leader(arr));
    }
}
