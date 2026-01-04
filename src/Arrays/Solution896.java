package Arrays;

public class Solution896 {
    public boolean isMonotonic(int[] nums) {
        boolean isInc = true;
        boolean isDec = true;
        int prevDec = Integer.MAX_VALUE;
        int prevInc = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (!(isDec || isInc)) {
                break;
            }
            if (prevDec < nums[i]) {
                isDec = false;
            }
            if (prevInc > nums[i]) {
                isInc = false;
            }
            prevDec = nums[i];
            prevInc = nums[i];
        }
        return isDec || isInc;
    }
}
