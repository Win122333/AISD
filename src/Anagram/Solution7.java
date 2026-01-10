package Anagram;

public class Solution7 {
    public int reverse(int x) {
        if (x < 0) {
            if (x == -2147483648) {
                return 0;
            }
            return -reverse(-x);
        }
        int ans = 0;
        while (x != 0) {
            if (ans > Integer.MAX_VALUE / 10) {
                return 0;
            }
            if (ans == Integer.MAX_VALUE / 10 && x > Integer.MAX_VALUE % 10) {
                return 0;
            }
            ans = ans * 10 + x % 10;
            x /= 10;
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution7 s = new Solution7();
        String ss = "1463847412";
        System.out.println(s.reverse(1534236469));
    }
}
