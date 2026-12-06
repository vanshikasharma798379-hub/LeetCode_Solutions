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
    int indx =0;
    public TreeNode bstFromPreorder(int[] preorder) {
        
        int n = preorder.length;
        return build(Integer.MIN_VALUE , Integer.MAX_VALUE , preorder);
    }
    public TreeNode build(int low , int high , int[] preorder)
    {
        if(indx == preorder.length) return null;
        int val  = preorder[indx];
        if(val < low || val > high) return null;
        TreeNode root = new TreeNode(val);
        indx++;
        root.left = build( low , val , preorder);
        root.right = build( val , high , preorder);
        return root;
    }
}