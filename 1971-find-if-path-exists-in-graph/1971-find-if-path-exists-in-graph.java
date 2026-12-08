class Solution {
    boolean[] visited;
    public boolean bfs(List<List<Integer>> adjList, int s, int d){
        if(s==d) return true;
        visited[s] = true;
        Queue<Integer> q = new LinkedList<>();
        q.offer(s);
        while(!q.isEmpty()){
            int c= q.poll();
            for(int i: adjList.get(c)){
                if(!visited[i]){
                    visited[i] = true;
                    if(bfs(adjList,i,d)) return true;
                    q.offer(i);
                }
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
        return bfs(adjList,source,destination);
    }
}