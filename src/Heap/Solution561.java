package Heap;

public class Solution561 {
    public int arrayPairSum(int[] nums) {
        int offset = 10000;
        int[] count = new int[20000 + 2];
        for (int i = 0; i < nums.length; i++) {
            count[nums[i] + offset] += 1;
        }
        int summ = 0;
        int c = 0;
        for (int i = 0; i < count.length; i++) {
            for (int j = 0; j < count[i]; j++) {
                if (c % 2 == 0) {
                    summ += i - offset;
                }
                c++;
            }
        }
        return summ;
    }

    public static void main(String[] args) {
        Solution561 s = new Solution561();
        System.out.println(s.arrayPairSum(new int[] {6,2,6,5,1,2}));
    }
}
