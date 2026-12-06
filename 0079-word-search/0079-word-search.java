class Solution {
    int[][] direction= {{-1,0},{1,0},{0,-1},{0,1}};
    boolean[][] visited; 
    public boolean exist(char[][] board, String word) {
        visited = new boolean[board.length][board[0].length];
        for(int i=0; i<board.length; i++)
            for(int j = 0; j<board[0].length; j++)
                if(backtrack(board,word, i, j, 0)) return true;
        return false;
    }
    public boolean backtrack(char[][] board, String word, int i, int j, int index){
        if(i<0 || j<0 || i>=board.length || j>=board[0].length) return false;
        if(visited[i][j]) return false;
        if(board[i][j]!=word.charAt(index)) return false;
        if(index==word.length()-1) return true;
        visited[i][j]=true;
        for(int[] dir: direction){
            int r = i+dir[0];
            int c = j+dir[1];
            if(backtrack(board,word,r,c,index+1)) return true; 
        }
        visited[i][j] = false;
        return false;
    }
}