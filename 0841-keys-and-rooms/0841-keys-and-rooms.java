class Solution {
    boolean[] visited;
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        Queue<Integer> q = new LinkedList<>();
        for(int i:rooms.get(0)) q.offer(i);
        visited = new boolean[rooms.size()];
        visited[0] = true;
        while(!q.isEmpty()){
            visited[q.peek()] = true;
            for(int i: rooms.get(q.poll())){
                if(!visited[i]) {visited[i]= true; q.offer(i);}
            }
        }
        for(boolean i: visited)
            if(!i) return false;
        return true;
    }
}