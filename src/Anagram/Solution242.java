package Anagram;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import static java.time.chrono.JapaneseEra.values;

public class Solution242 {
    public boolean isAnagramSort(String s, String t) {
        int[] c = s.chars().sorted().toArray();
        int[] c2 = t.chars().sorted().toArray();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < c.length; i++) {
            sb.append((char) c[i]);
        }
        for (int i = 0; i < c2.length; i++) {
            sb2.append((char) c2[i]);
        }
        return sb.toString().equals(sb2.toString());
    }
    public boolean isAnagramHash(String s, String t) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }
        for (int i = 0; i < t.length(); i++) {
            if (!map.containsKey(t.charAt(i))) {
                return false;
            }
            else {
                map.put(t.charAt(i), map.get(t.charAt(i)) - 1);
            }
        }
        boolean fl = false;
        for (Integer val : map.values()) {
            if (val != 0) {
                return false;
            }
        }
        return true;
    }
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] freq = new int[26];
        int[] freq2 = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[(int) s.charAt(i) - (int) 'a'] += 1;
            freq2[(int) t.charAt(i) - (int) 'a'] += 1;
        }
        for (int i = 0; i < freq2.length; i++) {
            if (freq[i] != freq2[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Solution242 s = new Solution242();
        System.out.println(s.isAnagram("sobaka", "sfa"));
    }
}
