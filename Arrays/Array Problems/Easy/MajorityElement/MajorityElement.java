
package MajorityElement;

public class MajorityElement {

    public int majorityElement(int[] nums) {
        int n = nums.length;
        int cnt = 0;
        int el = 0;

        // Step 1: Find the candidate
        for (int i = 0; i < n; i++) {
            if (cnt == 0) {
                cnt = 1;
                el = nums[i];
            } else if (nums[i] == el) {
                cnt++;
            } else {
                cnt--;
            }
        }

        // Step 2: Verify the candidate
        int cnt1 = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] == el) {
                cnt1++;
            }
        }

        if (cnt1 > n / 2) {
            return el;
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {2, 2, 1, 1, 2, 2, 2};

        MajorityElement obj = new MajorityElement();

        int result = obj.majorityElement(nums);

        System.out.println("Majority element: " + result);
    }
}




