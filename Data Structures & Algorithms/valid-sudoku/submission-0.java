class Solution {
    public boolean isValidSudoku(char[][] board) {

        HashMap<Character, Integer> row = new HashMap<>();
        HashMap<Character, Integer> column = new HashMap<>();
        HashMap<Character, Integer> field = new HashMap<>();

        for (int i = 0; i < 9; i++) {
            if (checkRow(i, board) == false || checkCol(i, board) == false 
            || checkField(i, board) == false) return false;
        }

        return true;
    }

    private boolean checkRow(int row, char[][] board) {

        HashSet<Character> check = new HashSet<>();

        for (int column = 0; column < 9; column++) {
            
            Character putter = board[row][column];
            if (putter == '.') continue;

            if (check.contains(putter)) return false;
            check.add(putter);
        }

        return true;
    }

    private boolean checkCol(int column, char[][] board) {
        
        HashSet<Character> check = new HashSet<>();

        for (int row = 0; row < 9; row++) {

            Character putter = board[row][column];
            if (putter == '.') continue;

            if (check.contains(putter)) return false;
            check.add(putter);
        }

        return true;
    }

    private boolean checkField(int field, char[][] board) {

        HashSet<Character> check = new HashSet<>();

        int fieldRow = field / 3;
        int fieldCol = field % 3;

        for (int i = 0; i < 9; i++) {

            int row = (fieldRow * 3) + (i / 3);
            int column = (fieldCol  * 3) + (i % 3);

            Character putter = board[row][column];
            if (putter == '.') continue;

            if (check.contains(putter)) return false;
            check.add(putter);
        }
        
        return true;
    }
}
