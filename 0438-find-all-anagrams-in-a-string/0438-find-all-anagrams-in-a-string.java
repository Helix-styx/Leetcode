class Solution {
    public boolean compare(int[] a1, int[] a2){
        int count =0;
        for(int i=0; i<26; i++){
            if(a1[i]==a2[i]) count++;
        }
        return count==26;
    }
    public List<Integer> findAnagrams(String s, String p) {
        if(p.length()>s.length()) return new ArrayList<Integer>();
        List<Integer> ans = new ArrayList<>();
        int[] pCount = new int[26];
        for(char ch: p.toCharArray()) pCount[ch-'a']++;

        int k = p.length();
        char[] sArr = s.toCharArray();
        int[] sCount= new int[26];
        for(int i =0; i<k; i++){
            sCount[sArr[i]-'a']++;
        }
        if(compare(pCount,sCount)) ans.add(0);

        for(int i = k; i<s.length(); i++){
            sCount[sArr[i]-'a']++;
            sCount[sArr[i-k]-'a']--;
            if(compare(sCount,pCount)) ans.add(i-k+1);
        }
        return ans;
    }
}