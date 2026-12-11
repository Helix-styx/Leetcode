class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        int[] minDist = new int[n];
        Arrays.fill(minDist, Integer.MAX_VALUE);
        boolean[] visited = new boolean[n];

        minDist[0] = 0;
        int ans = 0;
        for(int i =1; i<n;i++){
            int min = Integer.MAX_VALUE;
            int index = -1;
            for(int idx =0; idx<n; idx++){
                if(!visited[idx] && minDist[idx]<min){
                    min = minDist[idx];
                    index = idx;
                }
            }
            min = Integer.MAX_VALUE;
            visited[index] = true;
            for(int j = 0; j<n; j++){
                int distance = Math.abs(points[index][0]-points[j][0])+Math.abs(points[index][1]-points[j][1]);
                if(!visited[j] && distance<minDist[j]){
                    minDist[j] = distance;
                }
                     
            }
        }
        for(int i: minDist) ans+=i;
        return ans;
    }
}