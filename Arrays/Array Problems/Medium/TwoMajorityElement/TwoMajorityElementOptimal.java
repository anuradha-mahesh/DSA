package TwoMajorityElement;

import java.util.*;

public class TwoMajorityElementOptimal {

    public static List<Integer> twoMajorityElement(int[] arr) {

        int n = arr.length;

        int cnt1 = 0;
        int cnt2 = 0;

        int el1 = Integer.MIN_VALUE;
        int el2 = Integer.MIN_VALUE;

        // Boyer-Moore Voting
        for (int i : arr) {

            if (cnt1 == 0 && el2 != i) {
                cnt1 = 1;
                el1 = i;
            }
            else if (cnt2 == 0 && el1 != i) {
                cnt2 = 1;
                el2 = i;
            }
            else if (i == el1) {
                cnt1++;
            }
            else if (i == el2) {
                cnt2++;
            }
            else {
                cnt1--;
                cnt2--;
            }
        }

        // Count the candidates again
        cnt1 = 0;
        cnt2 = 0;

        for (int i : arr) {
            if (i == el1) {
                cnt1++;
            }

            if (i == el2) {
                cnt2++;
            }
        }

        int mini = n / 3 + 1;

        List<Integer> list = new ArrayList<>();

        if (cnt1 >= mini) {
            list.add(el1);
        }

        if (cnt2 >= mini && el1 != el2) {
            list.add(el2);
        }

        return list;
    }

    public static void main(String[] args) {

        int[] arr = {11, 33, 33, 11, 33, 11};

        List<Integer> ans = twoMajorityElement(arr);

        System.out.println("The majority elements are: " + ans);
    }
}