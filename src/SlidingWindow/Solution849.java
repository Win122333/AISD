package SlidingWindow;

import Patterns.Adapter.Main;

public class Solution849 {
    public int maxDistToClosest(int[] seats) {
        int l = 0;
        int r = 0;
        int res = 1;
        while (l < seats.length) {
            while (r + 1 < seats.length && seats[r] == seats[r + 1]) {
                r++;
            }
            if (seats[r] == 0) {
                if (l == 0 || r == seats.length - 1) {
                    res = Math.max(res, r - l + 1);
                }
                else {
                    res = Math.max(res, (r - l + 2) / 2);
                }
            }
            r++;
            l = r;
        }
        return res;
    }
}
