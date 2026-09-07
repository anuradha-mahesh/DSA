package LargestSubarrayWithSum0;

import java.util.HashMap;
import java.util.Map;

public class LargestSubarrayWithSum0Optimal {
    public static int largestSubarrayWithSum0(int[] A) {
        int n = A.length;
        Map<Integer, Integer> mpp = new HashMap<>();
        int maxi = 0;
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += A[i];

            if (sum == 0) {
                maxi = i + 1;
            } else {
                if (mpp.containsKey(sum)) {
                    maxi = Math.max(maxi, i - mpp.get(sum));
                } else {
                    mpp.put(sum, i);
                }
            }
        }

        return maxi;
    }

    public static void main(String[] args) {
        int[] arr = { 9, -3, 3, -1, 6, -5 };

        System.out.println(largestSubarrayWithSum0(arr));
    }
}
