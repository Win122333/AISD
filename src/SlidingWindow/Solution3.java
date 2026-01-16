package SlidingWindow;

import java.util.HashSet;

public class Solution3 {
    public int lengthOfLongestSubstring(String s) {
        int l = 0; int r = 0;
        int res = 0;
        HashSet<Character> set = new HashSet<>();
        if (s.isEmpty()) {
            return 0;
        }
        set.add(s.charAt(0));
        while (l < s.length()) {
            while (r + 1 < s.length() && !set.contains(s.charAt(r + 1))) {
                set.add(s.charAt(r + 1));
                r++;
            }
            res = Math.max(res, r - l + 1);
            set.remove(s.charAt(l));
            l++;
            if (l > r) {
                set.add(s.charAt(r));
                r = l;
            }
        }
        return res;
    }
}
