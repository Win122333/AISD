package Graph;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

public class Solution130 {
    public void solve(char[][] board) {
        int[][] steps = new int[][] {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        boolean[][] visited = new boolean[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            bfs(i, 0, steps, visited, board);
            bfs(i, board[0].length - 1, steps, visited, board);
        }
        for (int i = 0; i < board[0].length; i++) {
            bfs(0, i, steps, visited, board);
            bfs(board.length - 1, i, steps, visited, board);
        }
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == 'X') continue;
                if (visited[i][j]) continue;
                board[i][j] = 'X';
            }
        }
    }
    private void bfs(int x, int y, int[][] steps, boolean[][] visited, char[][] board) {
        Queue<int[]> q = new LinkedBlockingQueue<>();
        q.add(new int[]{x, y});
        while (!q.isEmpty()) {
            int[] el = q.poll();
                if (el[0] > visited.length - 1 || el[1] > visited[0].length -1 || el[0] < 0 || el[1] < 0) continue;
                if (board[el[0]][el[1]] == 'X') continue;
                if (visited[el[0]][el[1]]) continue;

            visited[el[0]][el[1]] = true;
            for (int i = 0; i < steps.length; i++) {
                q.add(new int[] {el[0] + steps[i][0], el[1] + steps[i][1]});
            }
        }
    }
    private void dfs(int x, int y, int[][] steps, boolean[][] visited, char[][] board) {
        if (x > visited.length - 1 || y > visited[0].length -1 || x < 0 || y < 0) return;
        if (board[x][y] == 'X') return;
        if (visited[x][y]) return;

        visited[x][y] = true;
        for (int i = 0; i < steps.length; i++) {
            dfs(x + steps[i][0], y + steps[i][1], steps, visited, board);
        }
    }

    public static void main(String[] args) {
        Solution130 s = new Solution130();
        s.solve(new char[][]{{'0', '0', '0'},
                {'0', '0', '0'},
                {'0', '0', '0'}});
    }
}
