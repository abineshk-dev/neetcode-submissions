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
    HashMap<Integer,Integer> map=new HashMap<>();
    int index;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        index=0;
        return dfs(preorder,0,inorder.length-1);
    }
    TreeNode dfs(int[] preorder,int start,int end){
        if(start > end) return null;
        TreeNode root=new TreeNode(preorder[index++]);
        int mid=map.get(root.val);
        root.left=dfs(preorder,start,mid-1);
        root.right=dfs(preorder,mid+1,end);
        return root;
    }
}
