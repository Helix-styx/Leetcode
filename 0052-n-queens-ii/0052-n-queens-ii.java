class Solution {
    List<List<String>> ans = new ArrayList<>();
    int count=0;
    boolean[] col;
    boolean[] diag1;
    boolean[] diag2;
    public int totalNQueens(int n) {
        col = new boolean[n];
        diag1 = new boolean[2*n-1];
        diag2 = new boolean[2*n-1];
        backtrack(0,n);
        return count;
    }
    public void backtrack(int row, int n){
        if(row==n){
            count++;
            return;
        }
        for(int c = 0; c<n; c++){
            if(!col[c] && !diag1[row-c+n-1] && !diag2[row+c]){
                col[c] = true;
                diag1[row-c+n-1] = true;
                diag2[row+c] = true;
                backtrack(row+1,n);
                col[c] = false;
                diag1[row-c+n-1] = false;
                diag2[row+c] = false;
            }
        }
    }
}