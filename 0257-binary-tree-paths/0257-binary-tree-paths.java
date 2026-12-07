/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    List<String> ans = new ArrayList<>();
    StringBuilder path = new StringBuilder();
    public List<String> binaryTreePaths(TreeNode root) {
        backtrack(root);
        return ans;
    }
    public void backtrack(TreeNode root){
        int prevLength = path.length();
        if(path.length()==0){
            path.append(root.val);
        }else{
            path.append("->");
            path.append(root.val);
        }

        if(root.left==null && root.right==null){
            ans.add(new String(path.toString()));
            path.setLength(prevLength);
            return;
        }
        
        if(root.left!=null)backtrack(root.left);
        if(root.right!=null)backtrack(root.right);
        path.setLength(prevLength);
    } 
}