package Anagram;

public class Solution1952 {
    public boolean isThree(int n) {
        int sqrt = (int) Math.sqrt(n);
        if (sqrt * sqrt == n) {
            for (int i = 2; i < sqrt; i++) {
                if (n % i == 0) {
                    return false;
                }
            }
            return true;
        }
        else {
            return false;
        }
    }
}
