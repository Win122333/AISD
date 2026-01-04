package BinarySearch;

public class Solution74 {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = matrix.length;
        int col = matrix[0].length;
        int r = row * col;
        int l = 0;
        while (r - l > 1) {
            int c = (l + r) / 2;
            if (good(target, matrix[c / col][c % col])) {
                l = c;
            }
            else {
                r = c;
            }
        }
        return matrix[l / col][l % col] == target;
    }
    private boolean good(int target, int curr) {
        return curr <= target;
    }
}
