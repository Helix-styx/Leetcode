class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[1],b[1])
        );

        Map<Integer,Integer> m = new HashMap<>();
        for(int i:nums){
            m.put(i,m.getOrDefault(i,0)+1);
        }

        for(Map.Entry<Integer,Integer> entry: m.entrySet()){
            pq.add(new int[]{entry.getKey(),entry.getValue()});
        }
        int[] ans = new int[k];
        while(pq.size()>k) pq.poll();

        int c =0;
        while(!pq.isEmpty()) ans[c++] = pq.poll()[0];
        return ans;

    }
}