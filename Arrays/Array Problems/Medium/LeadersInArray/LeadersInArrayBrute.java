package LeadersInArray;

import java.util.ArrayList;

public class LeadersInArrayBrute {
    public static ArrayList<Integer> leader(int[] arr) {
        int n = arr.length;
        ArrayList<Integer> leaders = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            boolean isLeader = true;

            for (int j = i + 1; j < n; j++) {
                if (arr[i] < arr[j]) {
                    isLeader = false;
                    break;   // no need to check further
                }
            }

            if (isLeader) {
                leaders.add(arr[i]);
            }
        }

        return leaders;
    }

    public static void main(String[] args) {
        int[] arr = {12, 13, 11, 10, 9, 8, 6, 3, 1};
        System.out.println(leader(arr));
    }
}
