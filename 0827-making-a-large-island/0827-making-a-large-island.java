class Solution {
    int[] parent;
    int[] size;
    int[][] direction = {{0,1},{1,0}};
    int[][] direction4 = {{0,1},{0,-1},{1,0},{-1,0}};
    public int find(int x){
        if(parent[x]!=x) return parent[x] = find(parent[x]);
        return x;
    }
    public void union(int x, int y){
        int rootx = find(x);
        int rooty = find(y);
        if(rootx==rooty) return;

        if(size[rootx]>=size[rooty]){
            parent[rooty] = rootx;
            size[rootx]+=size[rooty];
        }else{
            parent[rootx] = rooty;
            size[rooty]+=size[rootx];
        }
    }
    public int largestIsland(int[][] grid) {
        int n = grid.length;
        parent = new int[n*n];
        size = new int[n*n];
        for(int i = 0; i<n*n; i++){
            parent[i] = i;
            size[i] = 1;
        }

        for(int i =0; i<n; i++){
            for(int j = 0; j<n; j++){
                if(grid[i][j]==1){
                    int id = i*n+j;
                    for(int[] dir: direction){
                        int r = i+dir[0];
                        int c = j+dir[1];
                        if(r>=0 && c>=0 && r<n && c<n && grid[r][c]==1){
                            int newId = r*n+c;
                            union(id,newId);
                        }
                    }
                }
            }
        }
        int maxArea = 0;
        for(int i =0; i<n; i++)
            for(int j =0; j<n; j++)
                if(grid[i][j]==1 && parent[i*n+j]==i*n+j) maxArea = Math.max(maxArea,size[i*n+j]);

        
        for(int i =0; i<n; i++){
            for(int j = 0; j<n; j++){
                if(grid[i][j]==0){
                    int s =0;
                    Set<Integer> neighbour = new HashSet<>();
                    for(int[] dir: direction4){
                        int r = i+dir[0];
                        int c = j+dir[1];
                        if(r>=0 && c>=0 && r<n && c<n && grid[r][c]==1){
                            int id = r*n+c;
                            neighbour.add(find(id));
                        }
                    }
                    for(int k:neighbour) s+=size[k];
                    maxArea = Math.max(maxArea,1+s);
                }  
            }
        }
        return maxArea;
    }
}