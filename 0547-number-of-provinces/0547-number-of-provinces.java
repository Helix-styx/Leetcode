class Solution {
    int[] parent;
    public int find(int x){
        if(parent[x]!=x) parent[x] = find(parent[x]);
        return parent[x];
    }
    public void union(int x, int y){
        int rootX = find(x);
        int rootY = find(y);
        if(rootX==rootY) return;
        parent[rootY] = rootX;
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int count =0;
        parent = new int[n];
        for(int i=0; i<n; i++) parent[i] = i;
        for(int i =0; i<n; i++)
            for(int j =0; j<n; j++)
                if(isConnected[i][j]==1)
                    union(i,j);

        for(int i =0; i<n; i++)
            if(parent[i]==i)
                count++;
        return count;
    }
}