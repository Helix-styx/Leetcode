class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i: stones) pq.add(i);
        while(pq.size()>1) pq.add(Math.abs(pq.poll()-pq.poll()));
        return pq.poll();
    }
}