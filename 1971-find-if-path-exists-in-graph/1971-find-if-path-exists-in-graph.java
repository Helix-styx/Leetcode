class Solution {
    boolean[] visited;
    public boolean dfs(int n,List<List<Integer>> adjList, int s, int d){
        if(s==d) return true;
        visited[s] = true;
        List<Integer> neighbours = adjList.get(s);
        for(int i: neighbours){
            if(!visited[i]){
                if(dfs(n,adjList,i,d)) return true;
            }
        }
        return false;
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(source==destination) return true;
        visited = new boolean[n];
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i =0; i<n; i++) adjList.add(new ArrayList<>());
        for(int[] edge: edges) {
            int u = edge[0];
            int v = edge[1];
            adjList.get(u).add(v);
            adjList.get(v).add(u);
        } 
        return dfs(n,adjList,source,destination);
    }
}