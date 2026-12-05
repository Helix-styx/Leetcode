class Solution {
    public String minWindow(String s, String t) {
        int m = s.length();
        int n = t.length();
        if(n>m) return "";

        HashMap<Character, Integer> need = new HashMap<>();
        HashMap<Character, Integer> have = new HashMap<>();
        for(char ch: t.toCharArray()) need.put(ch,need.getOrDefault(ch,0)+1);

        int ans = Integer.MAX_VALUE;
        int right = 0;
        int left = 0;
        int start = -1;
        int required = need.size();
        int formed = 0;
        while(right<m){
            have.put(s.charAt(right),have.getOrDefault(s.charAt(right),0)+1);
            if(need.containsKey(s.charAt(right)))
            if(have.get(s.charAt(right)).intValue()==need.get(s.charAt(right)).intValue()) formed++;

            while(formed==required){
                int len = right-left+1;
                if(len<ans){
                    ans = len;
                    start = left;
                }
                have.put(s.charAt(left),have.get(s.charAt(left))-1);
                if(need.containsKey(s.charAt(left)))
                if(have.get(s.charAt(left)).intValue()<need.get(s.charAt(left)).intValue()) formed--;
                left++;
            }
            right++;
        }
        return ans==Integer.MAX_VALUE? "": s.substring(start,start+ans);
    }
}