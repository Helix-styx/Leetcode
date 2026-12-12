class Solution {
    boolean[] visited;
    boolean[] path;
    public boolean dfs(int i, List<List<Integer>> adjList){
        visited[i] = true;
        path[i] = true;
        for(int j : adjList.get(i)){
            if(visited[j] && path[j]) return false;
            else if(!visited[j]) if(!dfs(j,adjList)) return false;;
        }
        path[i] = false;
        return true;
    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        visited = new boolean[numCourses];
        path = new boolean[numCourses];
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i =0; i<numCourses; i++)
            adjList.add(new ArrayList<>());
        
        for(int[] edge: prerequisites)
            adjList.get(edge[1]).add(edge[0]);

        for(int i=0; i<numCourses; i++){
            if(!visited[i])
                if(!dfs(i, adjList)) return false;
        }
        return true;
    }
}