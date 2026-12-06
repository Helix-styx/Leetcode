class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> path = new ArrayList<>();
    boolean[] used;
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        used= new boolean[nums.length];
        backtrack(nums);
        return ans;
    }
    public void backtrack(int[] nums){
        if(path.size()==nums.length) {ans.add(new ArrayList<>(path)); return;}

        for(int j =0; j<nums.length; j++){
            if(j>0 && nums[j]==nums[j-1] && !used[j-1]) continue;
            if(used[j]) continue;
            path.add(nums[j]);
            used[j]= true;
            backtrack(nums);
            path.remove(path.size()-1);
            used[j] = false;
        }
    }

}