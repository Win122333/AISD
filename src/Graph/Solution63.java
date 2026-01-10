package Graph;

public class Solution63 {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        if (obstacleGrid[0][0] == 1) {
            return 0;
        }
        int[][] ans = new int[obstacleGrid.length + 1][obstacleGrid[0].length + 1];
        ans[1][1] = 1;

        for (int i = 1; i < ans.length; i++) {
            for (int j = 1; j < ans[0].length; j++) {
                if (i == 1 && j == 1) {
                    continue;
                }
                if (obstacleGrid[i - 1][j - 1] == 1) {
                    ans[i][j] = 0;
                    continue;
                }
                ans[i][j] = ans[i - 1][j] + ans[i][j - 1];
            }
        }
        return ans[ans.length - 1][ans[0].length - 1];
    }

    public static void main(String[] args) {
        Solution63 s = new Solution63();
        s.uniquePathsWithObstacles(new int[][]{{0,0,0}, {0,1,0}, {0,0,0}});
    }
}
