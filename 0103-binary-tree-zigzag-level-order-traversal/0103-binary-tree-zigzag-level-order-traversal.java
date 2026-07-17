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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();
        if(root==null) return list;
        Deque<TreeNode> q = new LinkedList<>();
        q.offer(root);
        boolean reverse =false;
        while(!q.isEmpty()){
            int levelsize = q.size();
            List<Integer> result = new ArrayList<>();
            for(int i=0;i<levelsize;i++){
                if(!reverse){
                    TreeNode current = q.poll();
                    result.add(current.val);
                    if(current.left!=null) q.addLast(current.left);
                    if(current.right!=null) q.addLast(current.right);
                }
                else{
                    TreeNode current = q.pollLast();
                    result.add(current.val);
                    if(current.right!=null) q.addFirst(current.right);
                    if(current.left!=null) q.addFirst(current.left);
                }
            }
            reverse = !reverse;
            list.add(result);
        }
        return list;
    }
}