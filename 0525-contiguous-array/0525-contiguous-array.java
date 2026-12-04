class Solution {
    public int findMaxLength(int[] nums) {
        int n = nums.length;
        HashMap<Integer,Integer> m = new HashMap<>();
        int sum =0;
        int best = 0;
        m.put(0,-1);
        for(int i =0; i<n; i++){
            sum+=nums[i]==1?1:-1;
            if(m.containsKey(sum)){
                best = Math.max(best, i-m.get(sum));
            }else m.put(sum,i);
        }
        return best;
    }
}