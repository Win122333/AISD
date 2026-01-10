package Graph;

import java.util.Arrays;

public class Solution200 {
    public int numIslands(char[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int[][] steps = new int[][] {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};
        int answer = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '0') continue;
                if (visited[i][j]) continue;
                dfs(i, j, steps, visited, grid);
                answer++;
            }
        }
        return answer;
    }
    private void dfs(int x, int y, int[][] steps, boolean[][] visited, char[][] grid) {
        if (x >= visited.length || y >= visited[0].length || x < 0 || y < 0) return;
        if (grid[x][y] == '0') return;
        if (visited[x][y]) return;

        visited[x][y] = true;
        for (int[] step : steps) {
            dfs(x + step[0], y + step[1], steps, visited, grid);
        }
    }
}
