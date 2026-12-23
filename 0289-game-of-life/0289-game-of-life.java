class Solution {
    public void gameOfLife(int[][] board) {
        int dr[] = { -1, 1, 0, 0, -1, 1, -1, 1 };
        int dc[] = { 0, 0, 1, -1, -1, -1, 1, 1 };

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                help(board, i, j, dr, dc);
            }
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if(board[i][j] == 2){
                    board[i][j] = 1;
                }
                if(board[i][j] == 3){
                    board[i][j] = 0;
                }
            }
        }
    }

    private void help(int[][] board, int row, int col, int[] dr, int[] dc) {
        int zero = 0;
        int one = 0;
        for (int i = 0; i < 8; i++) {
            int newR = row + dr[i];
            int newC = col + dc[i];
            if(newR >=0 && newC >= 0 && newR < board.length && newC < board[0].length){
                //originally boarder[newR][newC] == 3 is 1; you can check down
                if (board[newR][newC] == 1 || board[newR][newC] == 3) {
                    one++;
                } else {
                    zero++;
                }
            }
        }
        if (board[row][col] == 0 && one == 3) {
            board[row][col] = 2;//1
        }
        if (board[row][col] == 1 && one < 2) {
            board[row][col] = 3;//0
        }
        if (board[row][col] == 1 && one > 3) {
            board[row][col] = 3;//0
        }
    }
}