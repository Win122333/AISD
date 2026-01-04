package Arrays;

import java.util.Arrays;

public class Solution303 {
    private int[] prefixArr;
    public Solution303(int[] nums) {
        prefixArr = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            prefixArr[i + 1] = prefixArr[i] + nums[i];
        }
    }

    public int sumRange(int left, int right) {
        return prefixArr[right + 1] - prefixArr[left];
    }

    public static void main(String[] args) {
        var s = new Solution303(new int[]{1, 2, 3, 4, 5, 6});
        System.out.println(s.sumRange(0, 5));
    }
}
