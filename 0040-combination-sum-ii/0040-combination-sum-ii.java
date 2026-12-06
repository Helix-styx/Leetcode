class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> path = new ArrayList<>();
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        backtrack(candidates,target,0,0);
        return ans;
    }
    public void backtrack(int[] candidates, int target, int sum, int i){
        if(sum>target) return;
        if(sum==target){ ans.add(new ArrayList<>(path)); return;}

        int currSum = sum;
        for(int j = i; j<candidates.length; j++){
            if(j>i && candidates[j]==candidates[j-1]) continue;
            path.add(candidates[j]);
            currSum+=candidates[j];
            backtrack(candidates,target,currSum,j+1);
            path.remove(path.size()-1);
            currSum-=candidates[j];
        }
    }
}