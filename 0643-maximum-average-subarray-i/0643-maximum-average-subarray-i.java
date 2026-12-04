class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        double ans = 0;
        int sum =0;
        for(int i =0; i<k; i++){
            sum+=nums[i];
        }
        ans = (double)sum/k;

        for(int i = k; i<n; i++){
            sum+=nums[i]-nums[i-k];
            double avg = (double)sum/k;
            ans = Math.max(ans,avg);
        }
        return ans;
    }
}