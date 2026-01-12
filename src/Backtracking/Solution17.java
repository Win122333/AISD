package Backtracking;

import java.util.*;
import java.util.stream.Collectors;

public class Solution17 {
    public List<String> letterCombinations(String digits) {
        Map<String, String> map = new HashMap<>();
        map.put("2", "abc");
        map.put("3", "def");
        map.put("4", "ghi");
        map.put("5", "jkl");
        map.put("6", "mno");
        map.put("7", "pqrs");
        map.put("8", "tuv");
        map.put("9", "wxyz");



        List<String> ans = new ArrayList<>();
        //решение 1
        bruteforce(0, digits, map, ans, new ArrayList<>());
        return ans;
    }

    private void bruteforce(int idx, String digits, Map<String, String> map, List<String> ans, List<Character> curr) {
        if (idx == digits.length()) {
            ans.add(curr.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining()));
            return;
        }
        String avaibleLetters = map.get(Character.toString(digits.charAt(idx)));
        for (int i = 0; i < avaibleLetters.length(); i++) {
            curr.add(avaibleLetters.charAt(i));
            bruteforce(idx + 1, digits, map, ans, curr);
            curr.removeLast();
        }
    }
}
