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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> list =  new ArrayList<>();
        if(root==null) return list;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int levelsize=q.size();
            List<Integer> result = new ArrayList<>();
            for(int i=0;i<levelsize;i++){
                TreeNode current = q.poll();
                result.add(current.val);
                if(current.left != null) q.add(current.left);
                if(current.right != null) q.add(current.right);
        }
        list.add(0,result);
    }
    return list;
    }
}