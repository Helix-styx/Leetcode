class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> path = new ArrayList<>();
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        backtrack(graph,0);
        return ans;
    }
    public void backtrack(int[][] graph, int node){
        path.add(node);

        if(node==graph.length-1){
            ans.add(new ArrayList<>(path));
            path.remove(path.size()-1);
            return;
        }

        for(int i:graph[node])
            backtrack(graph,i);

        path.remove(path.size()-1);
    }
}