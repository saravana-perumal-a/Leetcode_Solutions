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

    class NodeIndex {
        TreeNode node;
        long index;

        NodeIndex(TreeNode node, long index) {
            this.node = node;
            this.index = index;
        }
    }

    public int widthOfBinaryTree(TreeNode root) {

        if (root == null) return 0;

        Queue<NodeIndex> q = new LinkedList<>();
        q.offer(new NodeIndex(root, 0));

        int maxWidth = 0;

        while (!q.isEmpty()) {

            int size = q.size();

            long minIndex = q.peek().index;
            long first = 0;
            long last = 0;

            for (int i = 0; i < size; i++) {

                NodeIndex curr = q.poll();

                TreeNode node = curr.node;

                long index = curr.index - minIndex;

                if (i == 0) first = index;
                if (i == size - 1) last = index;

                if (node.left != null) {
                    q.offer(new NodeIndex(node.left, 2 * index));
                }

                if (node.right != null) {
                    q.offer(new NodeIndex(node.right, 2 * index + 1));
                }
            }

            maxWidth = Math.max(maxWidth, (int)(last - first + 1));
        }

        return maxWidth;
    }
}
