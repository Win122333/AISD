package Arrays;

public class Solution1314 {
    public static int[][] matrixBlockSum(int[][] mat, int k) {
        int rowCount = mat.length;
        int colCount = mat[0].length;
        int[][] matr = new int[rowCount + 1][colCount + 1];
        for (int i = 1; i < rowCount + 1; i++) {
            for (int j = 1; j < colCount + 1; j++) {
                int otherSum = matr[i - 1][j] + matr[i][j - 1] - matr[i - 1][j - 1];
                matr[i][j] = otherSum + mat[i - 1][j - 1];
            }
        }
        int[][] matrRet = new int[rowCount][colCount];
        for (int i = 1; i < rowCount + 1; i++) {
            for (int j = 1; j < colCount + 1; j++) {
                int row1 = Math.max(i - k, 1);
                int row2 = Math.min(i + k, rowCount);
                int col1 = Math.max(j - k, 1);
                int col2 = Math.min(j + k, colCount);

                matrRet[i - 1][j - 1] = matr[row2][col2] - matr[row1 - 1][col2] - matr[row2][col1 - 1] + matr[row1 - 1][col1 - 1];
            }
        }
        return matrRet;
    }


    public static void main(String[] args) {
        int[][] matr = matrixBlockSum(new int[][] {{3, 0, 1, 4, 2}, {5, 6, 3, 2, 1}, {1, 2, 0, 1, 5}, {4, 1, 0, 1, 7}, {1, 0, 3, 0, 5}}, 1);
        for (int i = 0; i < matr.length; i++) {
            for (int j = 0; j < matr[0].length; j++) {
                System.out.print(matr[i][j] + "  ");
            }
            System.out.println();
        }
    }
}
