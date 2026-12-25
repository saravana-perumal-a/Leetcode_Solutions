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
    List<int[]> nodes = new ArrayList<>();
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(root,0,0);
        Collections.sort(nodes,(a,b)->{
            if(a[1]!=b[1]){
                return a[1]-b[1];
            }
            if(a[0]!=b[0]){
                return a[0]-b[0];
            }
            return a[2]-b[2];
        });
        int prevcol = Integer.MIN_VALUE;
        for(int[] node : nodes){
            int row = node[0];
            int col = node[1];
            int val = node[2];
            if(prevcol!=col){
                result.add(new ArrayList<>());
                prevcol = col;
            }
            result.get(result.size()-1).add(val);
        }
        return result;
    }
    public void dfs(TreeNode root,int row,int col){
        if(root==null){
            return;
        }
        nodes.add(new int[]{row,col,root.val});
        dfs(root.left,row+1,col-1);
        dfs(root.right,row+1,col+1);
    }
}