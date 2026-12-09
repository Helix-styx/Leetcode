class Solution {
    public int[] baseUnitConversions(int[][] conversions) {
        int n = conversions.length+1;
        long[] ans = new long[n+1];
        ans[0] = 1;
        long MOD = 1_000_000_007L;
        List<List<int[]>> graph = new ArrayList<>();
        for(int i=0; i<n; i++) graph.add(new ArrayList<>());
        
        for(int i =0; i<conversions.length; i++){
            graph.get(conversions[i][0]).add(new int[]{conversions[i][1],conversions[i][2]});
        }

        Queue<Integer> q = new LinkedList<>();
        q.offer(0);
        while(!q.isEmpty()){
            int i = q.poll();
            for(int[] j: graph.get(i)){
                int v = j[0];
                int weight = j[1];
                q.offer(v);
                ans[v] = (ans[i]*weight)%MOD;
            }
        }
        int[] an = new int[n];
        for(int i=0; i<n; i++){
            an[i] = (int)ans[i];
        }
        return an;
    }
}