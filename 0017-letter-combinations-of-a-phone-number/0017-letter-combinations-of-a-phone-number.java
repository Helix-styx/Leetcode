class Solution {
    List<String> ans = new ArrayList<>();
    StringBuilder path = new StringBuilder();
    String[] mapping = {
        "","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"
    };
    public List<String> letterCombinations(String digits) {
        if(digits.equals("")) return new ArrayList<>();
        backtrack(digits,0);
        return ans;
    }
    public void backtrack(String digits,int index){
        if(index==digits.length()){
            ans.add(new String(path.toString()));
            return;
        }
        int num = digits.charAt(index) - '0';
        char[] options = mapping[num].toCharArray();
        for(char ch: options){
            path.append(ch);
            backtrack(digits,index+1);
            path.deleteCharAt(path.length()-1);
        }
    }
}