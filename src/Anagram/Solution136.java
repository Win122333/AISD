package Anagram;

public class Solution136 {
    public int singleNumberXOR(int[] nums) {
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            ans ^= nums[i];
        }
        return ans;
    }
    public int singleNumber(int[] nums) {
        int[] integers = new int[64];
        for (int i = 0; i < nums.length; i++) {
            long currInt = nums[i] + 2147483648L;
            int c = 0;
            while (currInt != 0) {
                integers[c] += (int) (currInt % 2);
                currInt /= 2;
                c++;
            }
        }
        long ans = 0;
        boolean fl = true;
        for (int i = 0; i < integers.length ; i++) {
            ans += integers[i] % 3 * (long) Math.pow(2, i);
        }
        return (int) (ans - 2147483648L);
    }

    public static void main(String[] args) {
        Solution136 s = new Solution136();
        System.out.println(s.singleNumber(new int[] {4,1, 1, 2,2,1,2}));
    }
}
