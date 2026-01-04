package HashTable;

import java.util.HashMap;

public class Solution36 {
    public boolean isValidSudoku(char[][] board) {
        HashMap<String, Integer> row = new HashMap<>();
        HashMap<String, Integer> col = new HashMap<>();
        HashMap<String, Integer> block = new HashMap<>();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    continue;
                }
                String currRow = Integer.toString(i) + board[i][j];
                String currCol = Integer.toString(j) + board[i][j];
                String currBlock = Integer.toString(i/3 * 3) + Integer.toString(j / 3) + board[i][j];

                if (row.containsKey(currRow) || col.containsKey(currCol) || block.containsKey(currBlock)) {
                    return false;
                }
                else {
                    row.put(currRow, null);
                    col.put(currCol, null);
                    block.put(currBlock, null);
                }

            }

        }
        return true;
    }

    public static void main(String[] args) {
    }
}
