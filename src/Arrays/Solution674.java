package Arrays;

public class Solution674 {
    public static int findLengthOfLCIS(int[] nums) {
        int prevVal = Integer.MIN_VALUE;
        int currLcis = 0;
        int lcis = 1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > prevVal) {
                currLcis++;
                if (currLcis > lcis) {
                    lcis = currLcis;
                }
            }
            else {
                currLcis = 1;
            }

            prevVal = nums[i];
        }
        return lcis;
    }

    public static void main(String[] args) {
        System.out.println(findLengthOfLCIS(new int[] {1,3,5,4,2,3,4,5}));
    }
}
