package Heap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Solution451 {
    public static String frequencySort(String s) {
        HashMap<Character, Integer> count = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            count.put(s.charAt(i), count.getOrDefault(s.charAt(i), 0) + 1);
        }
        List<CharAndFreq>[] freqList = new List[s.length()];
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < freqList.length; i++) {
            freqList[i] = new ArrayList<>();
        }
        count.forEach((x, z) -> freqList[z].add(new CharAndFreq(z, x)));
        for (int i = freqList.length - 1; i >= 0 ; i--) {
            for (int j = 0; j < freqList[i].size(); j++) {
                for (int k = 0; k < freqList[i].get(j).freq; k++) {
                    sb.append(freqList[i].get(j).ch);
                }
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(frequencySort("cccaaa"));
    }
    public static class CharAndFreq {
        Character ch;
        int freq;

        public CharAndFreq(int freq, Character ch) {
            this.freq = freq;
            this.ch = ch;
        }
    }
}
