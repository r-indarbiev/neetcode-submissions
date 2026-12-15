class Solution {
    public boolean isValidSudoku(char[][] board) {

        boolean[][] rows = new boolean[9][9];
        boolean[][] cols = new boolean[9][9];
        boolean[][] squares = new boolean[9][9];

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {

                char c = board[row][col];
                if (c == '.') continue;

                int index = c - '1';
                int square = (row / 3) * 3 + (col / 3);

                if (rows[row][index] || cols[col][index] || squares[square][index]) return false;

                rows[row][index] = cols[col][index] = squares[square][index] = true;
            }
        }

        return true;
    }
}