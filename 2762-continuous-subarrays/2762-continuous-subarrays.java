class Solution {
    public long continuousSubarrays(int[] nums) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[0],b[0])
        );

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
            (a,b) -> Integer.compare(b[0],a[0])
        );

        int n = nums.length;
        long count=0;
        int left =0;
        int right =0;

        while(right<n && left<n){
            minHeap.add(new int[]{nums[right],right});
            maxHeap.add(new int[]{nums[right],right});

            while(Math.abs(minHeap.peek()[0]-maxHeap.peek()[0])>2){
                left++;
                while(left<n && minHeap.peek()[1]<left) minHeap.poll();
                while(left<n && maxHeap.peek()[1]<left) maxHeap.poll();
            }
            if(Math.abs(minHeap.peek()[0]-maxHeap.peek()[0])<=2){
                count+=(long)right-left+1;
            }
            right++;
        }
        return count;
    }
}