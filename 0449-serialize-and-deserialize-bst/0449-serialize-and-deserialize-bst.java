/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {
    String arr[];
    int i=0;
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root==null) return "#,";
        return root.val+","+serialize(root.left)+serialize(root.right);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        arr=data.split(",");
        i=0;
        return build();
    }
    public TreeNode build() {
    if(arr[i].equals("#")) {
        i++;
        return null;
    }
    TreeNode root = new TreeNode(Integer.parseInt(arr[i++]));
    root.left = build();
    root.right = build();
    return root;
}
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// String tree = ser.serialize(root);
// TreeNode ans = deser.deserialize(tree);
// return ans;