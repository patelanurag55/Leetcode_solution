class Solution {
    public void gameOfLife(int[][] board) {
        int m = board.length, n = board[0].length;
        int[][] res = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int cnt = 0;
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        if (dr == 0 && dc == 0) continue;  
                        int r = i + dr, c = j + dc;
                        // Inside the board and alive
                        if (r >= 0 && r < m && c >= 0 && c < n && board[r][c] == 1)
                            cnt++;
                    }
                }
                if (board[i][j] == 1)
                    res[i][j] = (cnt == 2 || cnt == 3) ? 1 : 0;   
                else
                    res[i][j] = (cnt == 3) ? 1 : 0;         
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = res[i][j];
            }
        }
    }
}
