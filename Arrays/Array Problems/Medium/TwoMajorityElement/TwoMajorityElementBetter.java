package TwoMajorityElement;

import java.util.*;

public class TwoMajorityElementBetter {

    public static List<Integer> twoMajorityElement(int[] arr) {

        int n = arr.length;
        int mini = n / 3 + 1;

        List<Integer> list = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i : arr) {

            map.put(i, map.getOrDefault(i, 0) + 1);

            if (map.get(i) == mini) {
                list.add(i);
            }

            if (list.size() == 2) {
                break;
            }
        }

        return list;
    }

    public static void main(String[] args) {

        int[] arr = { 11, 33, 33, 11, 33, 11 };

        List<Integer> ans = twoMajorityElement(arr);

        System.out.println("The majority elements are: " + ans);
    }
}