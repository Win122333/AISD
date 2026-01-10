package Anagram;

import java.util.Arrays;

public class Solution628 {
    public int maximumProduct1(int[] nums) {
        Arrays.sort(nums);
        return (Math.max(nums[0] * nums[1] * nums[nums.length - 1], nums[nums.length - 1] * nums[nums.length - 2] * nums[nums.length - 3]));
    }
    public int maximumProduct(int[] nums) {
        int[] count = new int[2002];
        for (int i : nums) {
            count[i + 1000] += 1;
        }
        int[] ans = new int[nums.length];
        int c = 0;
        for (int i = 0; i < count.length; i++) {
            if (count[i] == 0) {
                continue;
            }
            for (int j = 0; j < count[i]; j++, c++) {
                ans[c] = i - 1000;
            }
        }
        return (Math.max(
                ans[0] * ans[1] * ans[2], Math.max(
                        ans[0] * ans[1] * ans[nums.length - 1], ans[nums.length - 1] * ans[nums.length - 2] * ans[nums.length - 3])));
    }
}
