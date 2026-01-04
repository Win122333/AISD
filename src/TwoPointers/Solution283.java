package TwoPointers;

import java.util.ArrayList;

public class Solution283 {
    public void moveZeroes(int[] nums) {
        int i = 0;
        int j = i;

        while (j < nums.length) {
            if (nums[j] == 0) {
                j++;
                continue;
            }
            else {
                nums[i] = nums[j];
                i++;
                j++;
            }
        }
        for (int k = i; k < nums.length; k++) {
            nums[k] = 0;
        }
    }
}
