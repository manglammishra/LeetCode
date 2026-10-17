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
    public int widthOfBinaryTree(TreeNode root) {
        if(root==null) return 0;
        Queue<TreeNode> q = new LinkedList<>();
        Queue<Integer> idx = new LinkedList<>();
        q.offer(root);
        idx.offer(0);
        int width=0;
        while(!q.isEmpty()){
            int size=q.size();
            int first=0,last=0;
            List<TreeNode> list = new ArrayList<>();
            for (int i=0;i<size;i++){
            TreeNode node = q.poll();
            int j = idx.poll();
            if(i==0) first=j;
            if(i==size-1) last=j;
            if(node.left!=null){
                q.offer(node.left);
                idx.offer(2*j);
            }
            if(node.right!=null){
                q.offer(node.right);
                idx.offer(2*j+1);
            }
            }
            width = Math.max(width,last-first+1);
        }
        return width;
    }
}