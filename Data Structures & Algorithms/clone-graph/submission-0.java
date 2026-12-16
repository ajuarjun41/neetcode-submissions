/*
Definition for a Node.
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
    
    public Node cloneGraph(Node node) {
        if(node==null) return null;
        HashMap<Node, Node> aMap = new HashMap<>();
        Node curr = new Node(node.val);
        aMap.put(node, curr);
        Queue<Node> queue = new ArrayDeque<>();

        queue.offer(node);
        while (!queue.isEmpty()) {
            Node currNode = queue.poll();
            for (Node n : currNode.neighbors) {
                if (!aMap.containsKey(n)) {
                    aMap.put(n,new Node(n.val));
                    queue.offer(n);
                }
                aMap.get(currNode).neighbors.add(aMap.get(n));
            }
        }
        return aMap.get(node);
    }

    
}