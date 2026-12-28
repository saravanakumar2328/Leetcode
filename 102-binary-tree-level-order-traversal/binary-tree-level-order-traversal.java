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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> l1 = new ArrayList<>();
        if (root == null) {
            return l1;
        }

        Queue<TreeNode> bfs = new ArrayDeque<>();
        bfs.offer(root);
        while (!bfs.isEmpty()) {
            int lvlsi = bfs.size();
            List<Integer> l2 = new ArrayList<>();
            for (int i = 0; i < lvlsi; i++) {
                
                TreeNode curr = bfs.poll();
                l2.add(curr.val);
                if (curr.left != null) {
                    bfs.offer(curr.left);
                }
                if (curr.right != null) {
                    bfs.offer(curr.right);
                }
                

            }
            l1.add(l2);

        }
        return l1;
    }
}