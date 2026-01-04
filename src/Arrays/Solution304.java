package Arrays;

import com.sun.tools.javac.Main;

import java.util.Arrays;

public class Solution304 {
    int[][] matr;

    public Solution304(int[][] matrix) {
        matr = new int[matrix.length + 1][matrix[0].length + 1];

        for (int i = 1; i < matr.length; i++) {
            for (int j = 1; j < matr[0].length; j++) {
                matr[i][j] = matrix[i - 1][j - 1];
            }
        }
        prefixSum();
    }
    public void prefixSum() {
        for (int i = 1; i < matr.length; i++) {
            for (int j = 1; j < matr[0].length; j++) {
                matr[i][j] = matr[i - 1][j] + matr[i][j - 1] - matr[i - 1][j - 1] + matr[i][j];
            }
        }
    }
    public int sumRegion(int row1, int col1, int row2, int col2) {
        row1++; col1++; row2++; col2++;
        return matr[row2][col2] - matr[row1 - 1][col2] - matr[row2][col1 - 1] + matr[row1 - 1][col1 - 1];
    }

    public static void main(String[] args) {
        Solution304 m = new Solution304(new int[][] {{3, 0, 1, 4, 2}, {5, 6, 3, 2, 1}, {1, 2, 0, 1, 5}, {4, 1, 0, 1, 7}, {1, 0, 3, 0, 5}});
        System.out.println(m.sumRegion(0, 0, 1, 1));
        for (int i = 0; i < m.matr.length; i++) {
            for (int j = 0; j < m.matr[0].length; j++) {
                System.out.print(m.matr[i][j] + "  ");
            }
            System.out.println();
        }
    }
}
