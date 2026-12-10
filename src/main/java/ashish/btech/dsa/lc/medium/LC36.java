package ashish.btech.dsa.lc.medium;

public class LC36 {

    public boolean isRowValid(char[][] board, int rowIndx) {
        boolean[] exists = new boolean[9];
        for (int i = 0; i < 9; i++) {
            int num = board[rowIndx][i] - 49;
            if (num < 0) continue;
            if (exists[num]) return false;
            else exists[num] = true;
        }
        return true;
    }

    public boolean isColumnValid(char[][] board, int columnIndx) {
        boolean[] exists = new boolean[9];
        for (int i = 0; i < 9; i++) {
            int num = board[i][columnIndx] - 49;
            if (num < 0) continue;
            if (exists[num]) return false;
            else exists[num] = true;
        }
        return true;
    }

    public boolean isBlockValid(char[][] board, int boxX, int boxY) {
        boolean exists[] = new boolean[9];
        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                int num = board[(boxX * 3) + x][(boxY * 3) + y] - 49;
                if (num < 0) continue;
                if (exists[num]) return false;
                else exists[num] = true;
            }
        }
        return true;
    }

    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            if (!isRowValid(board, i)) return false;
            if (!isColumnValid(board, i)) return false;
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (!isBlockValid(board, i, j)) return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        char[][] board = {
            {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
            {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
            {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
            {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
            {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
            {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
            {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
            {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
            {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };

        LC36 blah = new LC36();
        System.out.println(blah.isValidSudoku(board));
    }
}
