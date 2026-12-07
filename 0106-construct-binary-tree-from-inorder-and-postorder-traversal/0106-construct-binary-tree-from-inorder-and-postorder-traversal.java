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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n = inorder.length;
        return build(0 , n-1 , 0 , n-1 , inorder , postorder);
        
    }
    public TreeNode build(int postlo , int posthi , int inlow, int inhi, int[] inorder , int[] postorder)
    {
        if(postlo>posthi || inlow>inhi) return null;
        int val = postorder[posthi];
        TreeNode root = new TreeNode(val);
        int r =0 ;
        for(int i = inlow ; i<=inhi; i++)
        {
            if(inorder[i] == val)
            {
                r = i;
                break;
            }
            
        }
        int cnt = r-inlow;
        root.left = build(postlo , postlo+cnt-1 , inlow , r-1 ,inorder , postorder);
        root.right = build(postlo+cnt , posthi-1 , r+1 , inhi ,inorder , postorder);
        return root;




    }
}