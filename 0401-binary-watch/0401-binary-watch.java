class Solution {
    public List<String> readBinaryWatch(int turnedOn) {
        if(turnedOn>8) return new ArrayList<>();
        List<String> ans = new ArrayList<>();
        for(int h=0; h<12; h++)
            for(int m=0; m<60; m++)
                if(Integer.bitCount(h)+Integer.bitCount(m)==turnedOn)
                    ans.add(new String(String.format("%d:%02d", h, m)));
        return ans;
    }
}