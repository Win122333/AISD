package Arrays;

import java.util.Arrays;

public class Solution189 {
    public static void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        fullRotate(nums, 0, n);
        fullRotate(nums, 0, k);
        fullRotate(nums, k, n);
    }
    private static void fullRotate(int[] nums, int st, int end) {
        end --;
        while (st < end) {
            int temp = nums[st];
            nums[st] = nums[end];
            nums[end] = temp;
            st++;
            end--;
        }
    }

    public static void main(String[] args) {
        var s = new int[] {1, 2, 3, 4, 5};
        rotate(s, 3);
        System.out.println(Arrays.toString(s));
    }
}
