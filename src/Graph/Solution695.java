package Graph;

public class Solution695 {
    public int maxAreaOfIsland(int[][] grid) {
        int[][] steps = new int[][] {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int ans = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                int c = dfs(i, j,steps, visited, grid);
                if (grid[i][j] == 0) continue;
                ans = Math.max(dfs(i, j, steps, visited, grid), ans);
                System.out.println(c);
            }
        }
        return ans;
    }
    private int dfs(int x, int y, int[][] steps, boolean[][] visited, int[][] grid) {
        if (x > visited.length - 1 || y > visited[0].length - 1 || x < 0 || y < 0) return 0;
        if (grid[x][y] == 0) return 0;
        if (visited[x][y]) return 0;

        visited[x][y] = true;
        int count = 1;
        for (int i = 0; i < steps.length; i++) {
            count += dfs(x + steps[i][0], y + steps[i][1], steps, visited, grid);
        }
        return count;
    }

    public static void main(String[] args) {
        Solution695 s = new Solution695();
        s.maxAreaOfIsland(new int[][]{{0,0,1,0,0,0,0,1,0,0,0,0,0}, {0,0,0,0,0,0,0,1,1,1,0,0,0}, {0,1,1,0,1,0,0,0,0,0,0,0,0}, {0,1,0,0,1,1,0,0,1,0,1,0,0}, {0,1,0,0,1,1,0,0,1,1,1,0,0}, {0,0,0,0,0,0,0,0,0,0,1,0,0}, {0,0,0,0,0,0,0,1,1,1,0,0,0}, {0,0,0,0,0,0,0,1,1,0,0,0,0}});
    }
}
