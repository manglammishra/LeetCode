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
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> list= new ArrayList<>();
        if(root==null) return list;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
        int levelsize=q.size();
        double average=0;
        for(int i=0;i<levelsize;i++){
            List<Integer> result = new ArrayList<>();
            TreeNode current = q.poll();
            average += current.val;
            if(current.left!=null) q.offer(current.left);
            if(current.right!=null) q.offer(current.right);
        }
        average= average/levelsize;
        list.add(average);
        }
        return list;
    }
}