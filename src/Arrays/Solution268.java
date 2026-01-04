package Arrays;

import java.util.Arrays;

public class Solution268 {
    public static int missingNumber(int[] nums) {
        int summ = 0;
        for (int i = 0; i < nums.length + 1; i++) {
            summ += i;
        }
        return summ - Arrays.stream(nums).sum();
    }

    public static void main(String[] args) {
        System.out.println(missingNumber(new int[] {9,6,4,2,3,5,7,0,1}));
    }
}
