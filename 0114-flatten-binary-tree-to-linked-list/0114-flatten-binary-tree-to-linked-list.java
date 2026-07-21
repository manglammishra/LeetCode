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
    Queue<TreeNode> q = new LinkedList<>();
    public void flatten(TreeNode root) {
        if(root==null) return;
        preorder(root);
        TreeNode curr = q.poll();
        while(!q.isEmpty()){
            TreeNode next = q.poll();
            curr.left = null;
            curr.right = next;
            curr =next;
        }
        curr.left=null;
        curr.right = null;
    }
    void preorder(TreeNode root) {
        if (root == null) return;
        q.offer(root);
        preorder(root.left);
        preorder(root.right);
    }
}