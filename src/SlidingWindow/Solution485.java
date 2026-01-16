package SlidingWindow;

public class Solution485 {
    public int findMaxConsecutiveOnes(int[] nums) {
        int l = 0; int r = 0;
        int res = 0;
        while (l < nums.length) {
            while (r + 1 < nums.length && nums[r] == nums[r + 1]) {
                r++;
            }
            if (nums[r] == 1) {
                res = Math.max(res, r - l + 1);
            }
            r++;
            l = r;
        }
        return res;
    }
}
