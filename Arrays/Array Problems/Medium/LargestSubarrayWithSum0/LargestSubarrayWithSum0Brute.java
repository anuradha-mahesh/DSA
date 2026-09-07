package LargestSubarrayWithSum0;

public class LargestSubarrayWithSum0Brute {
    public static int largestSubarrayWithSum0(int[] arr) {
        int n = arr.length;
        int len = 0;
        for (int i = 0; i < n; i++) {

            int sum = 0;
            for (int j = i; j < n; j++) {
                sum = sum + arr[j];

                if (sum == 0) {
                    len = Math.max(len, j - i + 1);
                }
            }
        }
        return len;
    }

    public static void main(String[] args) {
        int[] arr = { 9, -3, 3, -1, 6, -5 };
        System.out.println(largestSubarrayWithSum0(arr));
    }
}
