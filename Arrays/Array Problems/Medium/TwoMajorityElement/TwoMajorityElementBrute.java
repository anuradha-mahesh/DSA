package TwoMajorityElement;

import java.util.*;

public class TwoMajorityElementBrute {
    public static List<Integer> twoMajorityElement(int[] arr) {
        List<Integer> list = new ArrayList<>();
        int n = arr.length;

        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (visited[i]) {
                continue;
            }
            int cnt = 0;

            for (int j = 0; j < n; j++) {
                if (arr[j] == arr[i]) {
                    cnt++;
                    visited[j] = true;
                }
            }

            if (cnt > n / 3) {
                list.add(arr[i]);
            }
        }
        return list;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 1, 1, 2, 2, 3, 3, 4, 7, 0 };
        System.out.println(twoMajorityElement(arr));
    }
}
