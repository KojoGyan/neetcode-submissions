class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<String> found = new HashSet<>();

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if(board[i][j]=='.') continue;
                if(!found.add(board[i][j] + "found in row" + i)) return false;
				else if (!found.add(board[i][j] + "found in column" + j)) return false;
				else if (!found.add(board[i][j] + "found in box" + (i/3) + " " + (j/3))) return false;
            }
        }
        return true;
    }
}
