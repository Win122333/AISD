package SlidingWindow;

import java.util.*;
import java.util.stream.Collectors;

public class Solution76 {
    public String minWindow(String s, String t) {
        int l = 0;
        int r = 0;
        List<String> res = new ArrayList<>();
        Map<Character, Integer> freq = new HashMap<>();
        freq.put(s.charAt(0), 1);
        while (l < s.length()) {
            while (r + 1 < s.length() && !containsAllSymbols(freq, t)) {
                r++;
                freq.put(s.charAt(r), freq.getOrDefault(s.charAt(r), 0) + 1);
            }
            if (containsAllSymbols(freq, t))
                res.add(s.substring(l, r + 1));
            freq.put(s.charAt(l), freq.get(s.charAt(r)) - 1);
            l++;
            if (l > r && l < s.length()) {
                r = l;
            }
        }
        return res.stream().min((a, b) -> a.length() - b.length()).orElse("");
    }
    private boolean containsAllSymbols(Map<Character,Integer> map, String s) {
        for (char c : s.toCharArray()) {
            if (map.getOrDefault(c, -1) <= 0) {
                return false;
            }
        }
        return true;
    }
}
