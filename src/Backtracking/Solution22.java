package Backtracking;

import java.util.ArrayList;
import java.util.List;

public class Solution22 {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        generate(n * 2, 0, 0, new StringBuilder(), ans);
        return ans;
    }
    private void generate(int totalCount, int openCount, int closeCount, StringBuilder curr, List<String> ans) {
        if (openCount > totalCount - openCount) {
            return;
        }
        if (closeCount > openCount) {
            return;
        }
        if (curr.length() == totalCount) {
            ans.add(curr.toString());
        }

        char[] par = new char[] {'(', ')'};
        for (char c : par) {
            curr.append(c);
            if (c == '(') generate(totalCount, openCount + 1, closeCount, curr, ans);
            else generate(totalCount, openCount, closeCount + 1, curr, ans);
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}
