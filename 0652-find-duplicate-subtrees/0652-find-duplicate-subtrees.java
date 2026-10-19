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
    Map<String, Integer> map = new HashMap<>();
    List<TreeNode> list = new ArrayList<>();
    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        traverse(root);
        return list;
    }
    public String traverse(TreeNode root){
        if(root==null) return "#";
        String left = traverse(root.left);
        String right = traverse(root.right);
        String curr = root.val +","+left+","+right;
        int cnt = map.getOrDefault(curr,0);
        if(cnt==1) list.add(root);
        map.put(curr,cnt+1);
        return curr;
    }
}