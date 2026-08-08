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
    List<String> list = new ArrayList<>();
    public List<String> binaryTreePaths(TreeNode root) {
        if(root==null) return list;
        helper(root,"");
        return list;
    }
    public void helper(TreeNode root,String path){
        path += root.val;
        if(root.left==null && root.right==null){
            list.add(path);
        }
        if(root.left!=null) helper(root.left,path + "->");
        if(root.right!=null) helper(root.right,path + "->");
    }
}