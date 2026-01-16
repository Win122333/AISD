package SlidingWindow;

import java.util.Arrays;

public class Solution567 {
    public boolean checkInclusion(String s1, String s2) {
        int l = 0;
        int r = 0;
        int[] s1Freq = new int[26];
        int[] zeroArr = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            s1Freq[s1.charAt(i) - 'a'] += 1;
        }
        int[] freq = Arrays.copyOf(s1Freq, s1Freq.length);
        freq[s2.charAt(0) - 'a'] -= 1;
        while (l < s2.length()) {
            while (r + 1 < s2.length() && freq[s2.charAt(r + 1) - 'a'] > 0) {
                freq[s2.charAt(r + 1) - 'a'] -= 1;
                r++;
            }
            if (Arrays.equals(freq, zeroArr)) {
                return true;
            }
            else {
                freq[s2.charAt(l) - 'a'] += 1;
                l++;
                if (l > r && l < s2.length()) {
                    freq[s2.charAt(l) - 'a'] -= 1;
                    r = l;
                }
            }
        }
        return false;
    }
}