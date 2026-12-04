class Solution {
    public int majorityElement(int[] nums) {
        int curr = nums[0];
        int count = 1;
        for(int i: nums){
            if(i==curr) count++;
            else{
                if(count>1) count--;
                else {
                    curr = i;
                    count =1;
                }
            }
        }
        return curr;
    }
}