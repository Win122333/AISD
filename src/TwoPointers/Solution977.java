package TwoPointers;

import java.util.Arrays;

public class Solution977 {
    public int[] sortedSquares(int[] nums) {
        int i = 0;
        int j = nums.length - 1;
        int[] ans = new int[j + 1];
        int c = nums.length - 1;

        while (j - i != -1) {
            if (nums[i] * nums[i] > nums[j] * nums[j]) {
                ans[c] = nums[i] * nums[i];
                i++;
                c--;
            }
            else {
                ans[c] = nums[j] * nums[j];
                j--;
                c--;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution977 s = new Solution977();
        System.out.println(Arrays.toString(s.sortedSquares(new int[] {-4, -1, 0, 9, 10})));
    }
}
