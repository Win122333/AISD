package Arrays;

import java.util.Arrays;

public class Solution724 {
    public int pivotIndex(int[] nums) {
        int summ = Arrays.stream(nums)
                .reduce(Integer::sum)
                .orElse(0);
        int summPrev = 0;
        for (int i = 0; i < nums.length; i++) {
            if (summ - summPrev - nums[i] == summPrev) {
                return i;
            }
            summPrev += nums[i];
        }
        return -1;
    }

    public static void main(String[] args) {
        Solution724 s = new Solution724();
        System.out.println(s.pivotIndex(new int[] {1,7,3,6,5,6}));
    }
}
