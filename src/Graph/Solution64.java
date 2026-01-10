package Graph;

import java.util.Arrays;

public class Solution64 {
    public int minPathSum(int[][] grid) {
        int[][] ans = new int[grid.length + 1][grid[0].length + 1];
        for (int i = 0; i < ans.length; i++) {
            ans[i][0] = Integer.MAX_VALUE;
        }
        Arrays.fill(ans[0], Integer.MAX_VALUE);
        ans[1][1] = grid[0][0];
        for (int i = 1; i < ans.length; i++) {
            for (int j = 1; j < ans[0].length; j++) {
                if (i == 1 && j ==1) {
                    continue;
                }
                ans[i][j] = grid[i - 1][j - 1] + Math.min(ans[i - 1][j], ans[i][j - 1]);
            }
        }
        return ans[ans.length - 1][ans[0].length - 1];
    }
}
