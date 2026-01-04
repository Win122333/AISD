package BinarySearch;

import java.util.Arrays;

public class Solution34 {
    public int[] searchRange(int[] nums, int target) {
        int left = 0;
        int right = nums.length;
        int[] ans = new int[2];

        while (right - left > 1) {
            int c = (right + left) / 2;
            if (good1(nums[c], target)) {
                left = c;
            }
            else {
                right = c;
            }
        }

        ans[1] = nums[left]==target?left:-1;

        left = -1;
        right = nums.length - 1;
        while (right - left > 1) {
            int c = (right + left) / 2;
            if (good2(nums[c], target)) {
                left = c;
            }
            else {
                right = c;
            }
        }
        ans[0] = nums[right]==target?right:-1;
        return ans;
    }
    private boolean good1(int i, int target) {
        return i <= target;
    }
    private boolean good2(int i, int target) {
        return i < target;
    }
    public static void main(String[] args) {
        Solution34 s = new Solution34();
        System.out.println(Arrays.toString(s.searchRange(new int[] {0, 2, 2, 2, 2, 5}, 2)));
    }
}
