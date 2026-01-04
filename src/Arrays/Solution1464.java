package Arrays;

public class Solution1464 {
    public int maxProduct(int[] nums) {
        int minVal = Integer.MAX_VALUE;
        int maxVal = Integer.MIN_VALUE;

        int mnInd = 0;
        int mxInd = 0;
        int nmxInd = 0;
        int nInd = 0;
        int mxValue = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] - 1 > maxVal) {
                maxVal = nums[i];
                mxInd = i;
            }
            if (nums[i] - 1< minVal) {
                minVal = nums[i];
                mnInd = i;
            }
        }
        for (int i = 0; i < nums.length; i++) {
            if (mnInd != i && (nums[i] - 1) * minVal > mxValue) {
                mxValue = (nums[i] - 1) * minVal;
                nmxInd = mnInd;
                nInd = i;
            }
            if (mxInd != i && (nums[i] - 1) * maxVal > mxValue) {
                mxValue = (nums[i] - 1) * maxVal;
                nmxInd = mnInd;
                nInd = i;
            }
        }
        return Integer.parseInt(Integer.toString(nmxInd) + Integer.toString(nInd));
    }
}
