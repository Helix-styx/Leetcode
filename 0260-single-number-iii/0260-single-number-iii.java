class Solution {
    public int[] singleNumber(int[] nums) {
        int xor = 0;
        for(int i:nums) xor^=i;
        int diffbit = (xor)&(-xor);
        int num1= 0;
        int num2=0;
        for(int i: nums){
            if((i&diffbit)!=0) num1^=i;
            else num2^=i;
        }
        return new int[]{num1,num2};
    }
}