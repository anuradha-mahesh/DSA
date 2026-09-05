package CountSubarraysWithSumK;

import java.util.HashMap;

class CountSubarraysWithSumKOptimal {

    public static int countSubarraysWithSumK(int[] arr, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Prefix sum 0 occurs once initially
        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        // Traverse the array
        for (int element : arr) {

            // Add current element to prefix sum
            prefixSum += element;

            // Find the required previous prefix sum
            int remove = prefixSum - k;

            // If required prefix sum exists
            if (map.containsKey(remove)) {
                count += map.get(remove);
            }

            // Store current prefix sum and update its frequency
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        return count;
    }

    public static void main(String[] args) {

        int[] arr = { 3, 1, 2, 4 };

        int k = 6;
        int result = countSubarraysWithSumK(arr, k);

        System.out.println("The number of subarrays is: " + result);
    }
}