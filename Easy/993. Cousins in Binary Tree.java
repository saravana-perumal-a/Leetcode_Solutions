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
    public boolean isCousins(TreeNode root, int x, int y) {
        Queue<TreeNode> q = new ArrayDeque<>();
        q.add(root);
        while(!q.isEmpty()){
            int size=q.size();
            TreeNode parentx=null;
            TreeNode parenty=null;
            for(int i=0;i<size;i++){
                TreeNode node = q.poll();
                if(node.left!=null){
                    if(node.left.val==x){
                        parentx=node;
                    }
                    if(node.left.val==y){
                        parenty=node;
                    }
                    q.add(node.left);
                }
                if(node.right!=null){
                    if(node.right.val==x){
                        parentx=node;
                    }
                    if(node.right.val==y){
                        parenty=node;
                    }
                    q.add(node.right);
                }
            }
            if(parentx!=null && parenty!=null){
                return parentx!=parenty;
            }
            if(parentx!=null || parenty!=null){
                return false;
            }
        }
        return false;
    }
}