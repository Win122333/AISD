package Anagram;

import java.util.*;

public class Solution49 {
    public List<List<String>> groupAnagramsSort(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        HashMap<String, List<String>> map = new HashMap<>();
        for (int i = 0; i < strs.length; i++) {
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String str = new String(chars);
            if (map.containsKey(str)) {
                map.get(str).add(strs[i]);
            }
            else {
                map.put(str, new ArrayList<>(List.of(strs[i])));
            }
        }
        for (List<String> lst : map.values()) {
            ans.add(lst);
        }
        ans.sort((x, z) -> x.size() - z.size());
        return ans;
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (String str:strs) {
            int[] freq = new int[26];
            for (char c : str.toCharArray()) {
                freq[c - 'a']++;
            }
            String s = Arrays.toString(freq);
            map.computeIfAbsent(s, (x) -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {
        Solution49 s = new Solution49();
        s.groupAnagrams(new String[] {"asd", "sdaf", "dsgdsg"});
    }
}
