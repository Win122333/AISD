package Anagram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution204 {
    public int countPrimes(int n) {
        if (n < 2) {
            return 0;
        }
        boolean[] arr = new boolean[n];
        Arrays.fill(arr, true);
        arr[0] = false;
        arr[1] = false;

        for (int i = 2; i * i < n; i++) {

            long nextIdx = i * i;
            while (nextIdx < arr.length) {
                arr[(int) nextIdx] = false;
                nextIdx = nextIdx + i;
            }
        }
        int c = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]) {
                c++;
            }
        }
        return c;
    }
    private boolean isPrimary(long n) {
        if (n == 2) {
            return true;
        }
        for (int i = 2; i <= Math.sqrt(n) + 1; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Solution204 s = new Solution204();
        s.countPrimes(10);
        boolean[] arr = new boolean[10];
        System.out.println(Arrays.toString(arr));
    }
}
