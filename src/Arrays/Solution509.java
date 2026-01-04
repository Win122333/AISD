package Arrays;

public class Solution509 {
    public int fib(int n) {
        return f(n-1) + f(n-2);
    }
    private int f(int n) {
        if (n == 1) {
            return 1;
        }
        if (n == 0) {
            return 0;
        }
        return f(n - 1) + f (n - 2);
    }
}
