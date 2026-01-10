package Graph;

import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

public class Solution1091 {
        public int shortestPathBinaryMatrix(int[][] grid) {
            if (grid[0][0] == 1) return -1;

            boolean[][] visited = new boolean[grid.length][grid[0].length];
            Queue<int[]> q = new LinkedBlockingQueue<>();
            int count = 1;
            int[][] steps = new int[][] {
                    {0, 1}, {1, 0},
                    {-1, 0}, {0, -1},
                    {-1, -1}, {-1, 1},
                    {1, -1}, {1, 1}
            };
            q.add(new int[] {count, 0, 0});
            visited[0][0] = true;
            while (!q.isEmpty()) {
                int[] curr = q.poll();

                if (curr[1] == (grid.length - 1) && (curr[2] == grid[0].length - 1)) return curr[0];
                for (int i = 0; i < steps.length; i++) {
                    int nX = steps[i][0] + curr[1];
                    int nY = steps[i][1] + curr[2];
                    if (nX > visited.length - 1 || nY > visited[0].length -1 || nX < 0 || nY < 0) continue;
                    if (visited[nX][nY]) continue;
                    if (grid[nX][nY] == 1) continue;

                    visited[nX][nY] = true;
                    q.add(new int[] {curr[0] + 1, nX, nY});
                }
            }
            return -1;
        }
}
