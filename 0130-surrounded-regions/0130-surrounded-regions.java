class Solution {
    int[][] direction= {{0,1},{0,-1},{1,0},{-1,0}};
    public void dfs(char[][] board, int i, int j){
        board[i][j] = '#';
        for(int[] dir: direction){
            int r = i+dir[0];
            int c = j+dir[1];
            if(r>=0 && c>=0 && r<board.length && c<board[0].length && board[r][c]=='O') dfs(board,r,c);
        }
    }
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        for(int i =0; i<m; i++){
            if(board[i][0]=='O') dfs(board,i,0);
            if(board[i][n-1]=='O') dfs(board,i,n-1);
        }
        for(int i =0; i<n; i++){
            if(board[0][i]=='O') dfs(board,0,i);
            if(board[m-1][i]=='O') dfs(board,m-1,i);
        }
        for(int i =0; i<m; i++){
            for(int j = 0; j<n; j++){
                if(board[i][j]=='O') board[i][j] = 'X';
                else if(board[i][j]=='#') board[i][j] = 'O';
            }
        }
    }
}