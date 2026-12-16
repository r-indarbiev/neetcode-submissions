class Solution {
    public boolean isValidSudoku(char[][] board) {

        //rows [0, 9), columns [9, 18), squares [18, 27) for the bits in each indx
        int[] data = new int[9];
        
        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {

                char myChar = board[row][column];
                if (myChar == '.') continue;
                int num = myChar - '1';

                int square = (row / 3) * 3 + (column / 3);

                //check row
                int prev = data[row];
                int next = data[row] = prev ^ (1 << 0 + num);
                if (next < prev) return false;

                //check column
                prev = data[column];
                next = data[column] = prev ^ (1 << 9 + num);
                if (next < prev) return false;

                //check square
                prev = data[square];
                next = data[square] = prev ^ (1 << 18 + num);
                if (next < prev) return false;
            }
        }

        return true;
    }
}
