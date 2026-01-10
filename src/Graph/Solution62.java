package Graph;

public class Solution62 {
    public int uniquePaths(int m, int n) {
        int[][] field = new int[n][m];

        field[0][0] = 1;
        for (int i = 0; i < m; i++) {
            field[0][i] = 1;
        }
        for (int i = 0; i < n; i++) {
            field[i][0] = 1;
        }

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                field[i][j] = field[i-1][j] + field[i][j-1];
            }
        }
        return field[n - 1][m - 1];
    }
}
