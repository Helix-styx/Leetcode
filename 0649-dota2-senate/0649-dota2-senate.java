class Solution {
    public String predictPartyVictory(String senate) {
        Queue<Integer> radiant = new LinkedList<>();
        Queue<Integer> dire = new LinkedList<>();
        char[] arr = senate.toCharArray();
        int n = arr.length;
        for(int i =0; i<n; i++){
            if(arr[i]=='R') radiant.add(i);
            else dire.add(i);
        }

        while(!radiant.isEmpty() && !dire.isEmpty()){
            int ri=radiant.peek();
            int di=dire.peek();

            if(ri<di){
                dire.poll();
                radiant.add(radiant.poll()+n);
            }else{
                radiant.poll();
                dire.add(dire.poll()+n);
            }
        }
        if(dire.isEmpty()) return "Radiant";
        else return "Dire";
    }
}