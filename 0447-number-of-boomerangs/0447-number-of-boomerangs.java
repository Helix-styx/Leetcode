class Solution {
    public long dist(int x1, int y1, int x2, int y2) {
        long dx = x1 - x2;
        long dy = y1 - y2;
        return dx * dx + dy * dy;
    }
    public int numberOfBoomerangs(int[][] points) {
        int count =0;
        int n = points.length;
        for(int i =0; i<n; i++){
            Map<Long,ArrayList<int[]>> m = new HashMap<>();
            for(int j = 0; j<n; j++){
                if(j==i) continue;
                long dis = dist(points[i][0],points[i][1],points[j][0],points[j][1]);
                m.computeIfAbsent(dis, k -> new ArrayList<>()).add(points[j]);
            }
            for(ArrayList<int[]> y: m.values()){
                int x = y.size();
                count+=x*(x-1);
            }
        }
        return count;
    }
}