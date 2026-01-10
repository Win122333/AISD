package Heap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution349 {
    public int[] intersection(int[] nums1, int[] nums2) {
        int offset = 1000;
        boolean[] count1 = new boolean[2002];
        boolean[] count2 = new boolean[2002];
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < nums1.length; i++) {
            count1[nums1[i] + offset] = true;
        }
        for (int i = 0; i < nums2.length; i++) {
            count2[nums2[i] + offset] = true;
        }
        for (int i = 0; i < count1.length; i++) {
            if (count1[i] && count2[i]) {
                ans.add(i - offset);
            }
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        Solution349 s = new Solution349();
        System.out.println(Arrays.toString(s.intersection(new int[] {1,2,2,1}, new int[] {2,2})));
    }
}
