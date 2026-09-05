package CountSubarraysWithSumK;



class CountSubarraysWithSumKBrute {
    // Function to find count of subarrays with sum equal to k
    public static int countSubarraysWithSumK(int[] arr, int k) {
        // Size of the array
        int n = arr.length;

        // Initialize count of subarrays
        int count = 0;

        // Traverse all possible start indices
        for (int i = 0; i < n; i++) {
            // Traverse all possible end indices from start
            for (int j = i; j < n; j++) {
                // Initialize sum for current subarray
                int sum = 0;

                // Calculate sum of subarray from i to j
                for (int m = i; m <= j; m++) {
                    sum += arr[m];
                }

                // If sum equals k, increment count
                if (sum == k) {
                    count++;
                }
            }
        }

        // Return total count of subarrays
        return count;
    }



    public static void main(String[] args) {
        // Input array
        int[] arr = { 3, 1, 2, 4 };

        // Target sum
        int k = 6;

        // Call function and store result
        int result = countSubarraysWithSumK(arr, k);

        // Print the count of subarrays
        System.out.println("The number of subarrays is: " + result);
    }
}

