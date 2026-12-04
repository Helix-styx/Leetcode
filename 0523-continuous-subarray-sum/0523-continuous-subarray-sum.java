class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        int n = nums.length;
        int[] prefix = new int[n+1];
        prefix[0] = 0;
        HashMap<Integer,Integer> m = new HashMap<>();
        m.put(0,0);
        for(int i =1; i<=n; i++){
            prefix[i] = prefix[i-1]+nums[i-1];
            int rem = prefix[i]%k;
            if(m.containsKey(rem)){
                if(i-m.get(rem)>=2) return true;
            }else m.put(rem,i);
        }
        return false;
    }
}