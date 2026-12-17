class Solution {
    int maxsum = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        if(root==null){
            return 0;
        }
        check(root);
        return maxsum;
    }
    public int check(TreeNode root){
        if(root==null){
            return 0;
        }
        int lh = Math.max(0,check(root.left));
        int rh = Math.max(0,check(root.right));
        int pathsum = root.val+lh+rh;
        maxsum=Math.max(maxsum,pathsum);
        return root.val+Math.max(lh,rh);
    }
}