class Solution {
    List<String> ans = new ArrayList<>();
    StringBuilder path = new StringBuilder();
    public List<String> generateParenthesis(int n) {
        backtrack(n,0,0,0);
        return ans;
    }
    public void backtrack(int n, int open, int close, int length){
        if(length==2*n){
            ans.add(new String(path.toString()));
            return;
        }
        if(open<n){
            path.append('(');
            backtrack(n,open+1,close,length+1);
            path.deleteCharAt(path.length()-1);
        }
        if(close<open){ 
            path.append(')');
            backtrack(n,open,close+1,length+1);
            path.deleteCharAt(path.length()-1);
        }
    }
}