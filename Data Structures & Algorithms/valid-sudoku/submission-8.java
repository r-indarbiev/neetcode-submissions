class Solution {
    public boolean isValidSudoku(char[][] board) {

        //rows [0, 9), cs [9, 18), squares [18, 27) for the bits in each indx
        int[] row = new int[9];
        int[] column = new int[9];
        int[] square = new int[9];


        
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {

                char myChar = board[r][c];
                if (myChar == '.') continue;
                int num = myChar - '1';
                

                int sq =  (r / 3) * 3 + (c / 3);
                int bit = 1 << num;

                if (((row[r] | column[c] | square[sq]) & bit) != 0) return false;
                row[r] |= bit;
                column[c] |= bit;
                square[sq] |= bit;
            }
        }

        return true;
    }
}
