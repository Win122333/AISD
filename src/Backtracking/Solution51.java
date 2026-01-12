package Backtracking;

import java.util.ArrayList;
import java.util.List;

public class Solution51 {
    public List<List<String>> solveNQueens(int n) {
        boolean[] row = new boolean[n];
        boolean[] col = new boolean[n];
        boolean[] d1 = new boolean[2 * n];
        boolean[] d2 = new boolean[2 * n];
        List<List<String>> ans = new ArrayList<>();
        List<String> curr = new ArrayList<>();
        findQueens(row, col, d1, d2, ans, 0, 0, curr, n);
        return ans;

    }
    private void findQueens(boolean[] row, boolean[] col, boolean[] d1, boolean[] d2, List<List<String>> ans, int currI, int currJ, List<String> curr, int n) {
        if (curr.size() == n) {
            ans.add(List.copyOf(curr));
            return;
        }
        for (currJ = 0; currJ < n; currJ++) {
            if (row[currI] || col[currJ] || d1[currI - currJ + n] || d2[currI + currJ]) continue;

            row[currI] = true;
            col[currJ] = true;
            d1[currI - currJ + n] = true;
            d2[currI + currJ] = true;

            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                if (i == currJ) {
                    sb.append("Q");
                }
                else {
                    sb.append(".");
                }
            }
            curr.add(sb.toString());
            findQueens(row, col, d1, d2, ans, currI + 1, currJ, curr, n);

            row[currI] = false;
            col[currJ] = false;
            d1[currI - currJ + n] = false;
            d2[currI + currJ] = false;
            curr.remove(sb.toString());
        }
    }

    public static void main(String[] args) {
        Solution51 s = new Solution51();
        System.out.println(s.solveNQueens(4));
    }
}
