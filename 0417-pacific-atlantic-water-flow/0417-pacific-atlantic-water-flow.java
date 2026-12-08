class Solution {
    boolean[][] pacific;
    boolean[][] atlantic;
    int[][] dir = {{0,1},{0,-1},{1,0},{-1,0}};
    public void dfs(int[][] heights, int r, int c, boolean[][] ocean){
        ocean[r][c] = true;
        
        for(int[] d: dir){
            int nr = r+d[0];
            int nc = c+d[1];
            if(nr>=0 && nc>=0 && nr<heights.length && nc<heights[0].length && !ocean[nr][nc] && heights[nr][nc]>=heights[r][c]) 
                dfs(heights, nr, nc, ocean);
        }
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> ans = new ArrayList<>();
        int m = heights.length;
        int n = heights[0].length;
        pacific = new boolean[m][n];
        atlantic = new boolean[m][n];

        for(int r=0; r<m; r++){
            dfs(heights, r, 0, pacific);
            dfs(heights, r, n-1, atlantic);
        }

        for(int c=0; c<n; c++){
            dfs(heights, 0, c, pacific);
            dfs(heights, m-1, c, atlantic);
        }

        for(int i =0; i<m; i++){
            for(int j=0; j<n; j++){
                if(pacific[i][j] && atlantic[i][j]) ans.add(new ArrayList<>(Arrays.asList(i,j)));
            }
        }
        return ans;
    }
}