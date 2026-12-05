class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> path = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        backtrack(nums,0);
        return ans;
    }
    public void backtrack(int[] nums, int index){
        if(index==nums.length){
            ans.add(new ArrayList<>(path));
            return;
        }

        path.add(nums[index]);
        backtrack(nums,index+1);

        path.remove(path.size()-1);
        backtrack(nums,index+1);
    }
}