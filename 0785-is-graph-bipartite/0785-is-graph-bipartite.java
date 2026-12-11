class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color,-1);
        for(int i =0; i<n; i++){
            if(color[i]==-1)
                if(!dfs(i,0,graph,color)) 
                    return false;
        }
        return true;
    }
    public boolean dfs(int node, int currColor, int[][] graph, int[] color){
        color[node] = currColor;
        for(int i: graph[node]){
            if(color[i]==-1){
                if(!dfs(i,1-currColor,graph,color)) return false;
            }else if(color[i]==color[node]) return false;
        }
        return true;
    }
}