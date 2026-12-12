class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adjList = new ArrayList<>();

        for(int i =0; i<=n; i++)
            adjList.add(new ArrayList<>());

        for(int[] time: times)
            adjList.get(time[0]).add(new int[]{time[1],time[2]});

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[1],b[1])
        );

        int[] dp = new int[n+1];
        Arrays.fill(dp, Integer.MAX_VALUE);

        dp[k] = 0;
        pq.offer(new int[]{k,0});
        
        while(!pq.isEmpty()){
            int[] route = pq.poll();
            int node = route[0];
            int cost = route[1];

            if(cost>dp[node]) continue;

            for(int[] neighbor: adjList.get(node)){
                int newCost = cost+neighbor[1];
                int newCity = neighbor[0];
                if(newCost<dp[newCity]){
                    dp[newCity]= newCost;
                    pq.offer(new int[]{newCity,newCost});
                }
            }
        }
        int ans = Integer.MIN_VALUE;
        for(int i =1; i<n+1; i++){
            if(dp[i]==Integer.MAX_VALUE) return -1;
            ans = Math.max(ans,dp[i]);
        }
        return ans;
    }
}