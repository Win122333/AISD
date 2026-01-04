package Tree;

import java.util.ArrayList;
import java.util.List;

public class Solution102 {
    //102. Binary Tree Level Order Traversal
    //Given the root of a binary tree, return the level order traversal of its nodes' values. (i.e., from left to right, level by level).
    //root = [3,9,20,null,null,15,7]
    //[[3],[9,20],[15,7]]

    //time O(n)
    //mem O(n)

    private void preorder(TreeNode node, int level, List<List<Integer>> lst) {
        if (node == null) {
            return;
        }
        if (lst.size() <= level) {
            lst.add(new ArrayList<>(List.of(node.val)));
        }
        else {
            lst.get(level).add(node.val);
        }
        preorder(node.left, level + 1, lst);
        preorder(node.right, level + 1, lst);
    }

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        preorder(root, 0, ans);
        return ans;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        System.out.println(new Solution102().levelOrder(root));
    }
}
