
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {

    Map<TreeNode, TreeNode> parent = new HashMap<>();

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {

        // Step 1: Build parent map
        findParent(root, null);

        // Step 2: BFS
        Queue<TreeNode> queue = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();

        queue.offer(target);
        visited.add(target);

        int distance = 0;

        while (!queue.isEmpty()) {

            if (distance == k) {
                List<Integer> result = new ArrayList<>();

                for (TreeNode node : queue) {
                    result.add(node.val);
                }

                return result;
            }

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                TreeNode current = queue.poll();

                // Left child
                if (current.left != null &&
                    !visited.contains(current.left)) {

                    queue.offer(current.left);
                    visited.add(current.left);
                }

                // Right child
                if (current.right != null &&
                    !visited.contains(current.right)) {

                    queue.offer(current.right);
                    visited.add(current.right);
                }

                // Parent
                TreeNode p = parent.get(current);

                if (p != null && !visited.contains(p)) {

                    queue.offer(p);
                    visited.add(p);
                }
            }

            distance++;
        }

        return new ArrayList<>();
    }

    // DFS to store parent of every node
    void findParent(TreeNode node, TreeNode p) {

        if (node == null) {
            return;
        }

        parent.put(node, p);

        findParent(node.left, node);
        findParent(node.right, node);
    }
}
