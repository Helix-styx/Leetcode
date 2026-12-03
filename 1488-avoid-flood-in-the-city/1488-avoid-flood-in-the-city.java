class Solution {
    public int[] avoidFlood(int[] rains) {
        int n = rains.length;
        int[] nextRain = new int[n];

        Map<Integer, Integer> m = new HashMap<>();

        for(int i =n-1; i>=0; i--){
            if(rains[i]==0) continue;
            if(!m.containsKey(rains[i]))
                nextRain[i] = Integer.MAX_VALUE;  
            else
                nextRain[i] = m.get(rains[i]);
            
            m.put(rains[i],i);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[0],b[0])
        );

        Set<Integer> full = new HashSet<>();
        int[] ans = new int[n];

        for(int i =0; i<n; i++){
            if(rains[i]>0){
                if(!full.contains(rains[i])){
                    ans[i] = -1;
                    pq.add(new int[]{nextRain[i],rains[i]});
                    full.add(rains[i]);
                }else return new int[]{};
            }else if(rains[i]==0){
                if(!pq.isEmpty()){
                    int[] x= pq.poll();
                    full.remove(x[1]);
                    ans[i] = x[1];
                }else{
                    ans[i] =1;
                }
            }
        }
        return ans;
    }
}