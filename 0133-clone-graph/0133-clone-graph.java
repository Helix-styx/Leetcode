/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    Map<Node,Node> m = new HashMap<>();
    public void dfs(Node node){
        for(Node i: node.neighbors){
            if(!m.containsKey(i)){
                Node clone = new Node(i.val);
                m.put(i,clone);
                dfs(i);
            }
            m.get(node).neighbors.add(m.get(i));
        }
    }
    public Node cloneGraph(Node node) {
        if (node==null) return null;
        Node node1 = new Node(node.val);
        m.put(node,node1);
        dfs(node);
        return node1;
    }
}