package ThreeSum;

import java.util.*;

public class ThreeSumBrute {
    public static List<List<Integer>> threeSum(int[] arr, int target) {

        List<List<Integer>> list = new ArrayList<>();
        int n = arr.length;

        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                for (int k = j + 1; k < n; k++) {

                    if (arr[i] + arr[j] + arr[k] == target) {

                        List<Integer> triplet = Arrays.asList(
                                arr[i], arr[j], arr[k]);

                        Collections.sort(triplet);

                        if (!list.contains(triplet)) {
                            list.add(triplet);
                        }
                    }
                }
            }
        }

        return list;
    }

    public static void main(String args[]) {

        int[] arr = { 1, 2, 3, 4, -1, 5, -1, -1 };

        System.out.println(threeSum(arr, 3));
    }
}
