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
    
    class Tree{
        TreeNode node;
        int depth;
        Tree(TreeNode node,int depth){
            this.node=node;
            this.depth=depth;
        }
    }
    public TreeNode lcaDeepestLeaves(TreeNode root) {
        return dfs(root).node;
    }
    public Tree dfs(TreeNode node){
        if(node==null){
            return new Tree(node,0);
        }
        Tree l = dfs(node.left);
        Tree r = dfs(node.right);
        if(l.depth>r.depth){
            return new Tree(l.node,l.depth+1);
        }
        if(l.depth<r.depth){
            return new Tree(r.node,r.depth+1);
        }
        return new Tree(node,l.depth+1);
    }
}