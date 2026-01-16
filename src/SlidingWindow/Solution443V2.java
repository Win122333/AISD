package SlidingWindow;

import java.util.ArrayList;
import java.util.List;

public class Solution443V2 {
    public int compress(char[] chars) {
        int l = 0;
        int r = 0;
        int res = 0;
        List<Character> lst = new ArrayList<>();
        while (l < chars.length) {
            while (r + 1 < chars.length && chars[r] == chars[r + 1]) {
                r++;
            }
            int len = r - l + 1;
            res = Math.max(res, len);
            if (len == 1) {
                lst.add(chars[l]);
            }
            else {
                lst.add(chars[l]);
                String str = Integer.toString(len);
                for (int i = 0; i < str.length(); i++) {
                    lst.add(str.charAt(i));
                }
            }
            r++;
            l = r;
        }
        for (int i = 0; i < lst.size(); i++) {
            chars[i] = lst.get(i);
        }
        return lst.size();
    }
}
