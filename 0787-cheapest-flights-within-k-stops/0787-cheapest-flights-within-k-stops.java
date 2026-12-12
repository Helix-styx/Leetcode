class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> adjList = new ArrayList<>();

        for(int i =0; i<n; i++)
            adjList.add(new ArrayList<>());

        for(int[] flight: flights)
            adjList.get(flight[0]).add(new int[]{flight[1],flight[2]});

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[0],b[0])
        );

        pq.offer(new int[]{0,src,0});

        int[][] dp = new int[n][k+2];
        for(int[] row: dp) Arrays.fill(row, Integer.MAX_VALUE);

        dp[src][0] = 0;

        while(!pq.isEmpty()){
            int[] route = pq.poll();
            int cost = route[0];
            int city = route[1];
            int edgeUsed = route[2];

            if(city==dst) return cost;
            if(edgeUsed==k+1) continue;
            if(cost > dp[city][edgeUsed]) continue;

            for(int[] neighbor: adjList.get(city)){
                int newCost = cost+neighbor[1];
                int newEdge = edgeUsed+1;
                int newCity = neighbor[0];
                if(newCost<dp[newCity][newEdge]){
                    dp[newCity][newEdge] = newCost;
                    pq.offer(new int[]{newCost,newCity,newEdge});
                }
                    
            }
        }
        return -1;
    }
}