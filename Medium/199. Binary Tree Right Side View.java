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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        Deque<TreeNode> dq = new ArrayDeque<>();
        if(root==null){
            return list;
        }
        dq.addLast(root);
        while(!dq.isEmpty()){
            int size = dq.size();
            TreeNode temp = dq.getLast();
            list.add(temp.val);
            for(int i=0;i<size;i++){
                TreeNode node = dq.pollFirst();
                if(node.left!=null){
                    dq.addLast(node.left);
                }
                if(node.right!=null){
                    dq.addLast(node.right);
                }
            }
        }
        return list;
    }
}