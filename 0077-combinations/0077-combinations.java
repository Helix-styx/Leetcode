class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> path = new ArrayList<>();
    public List<List<Integer>> combine(int n, int k) {
        backtrack(n,k,1);
        return ans;
    }

    public void backtrack(int n, int k, int i){
        if (path.size()==k){
            ans.add(new ArrayList<>(path));
            return;
        }

        for(int j = i; j<=n; j++){
            path.add(j);
            backtrack(n,k,j+1);

            path.remove(path.size()-1);
        }
    }
}