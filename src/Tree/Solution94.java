package Tree;

import java.util.ArrayList;
import java.util.List;

public class Solution94 {
    //94 Inorder
    //Given the root of a binary tree, return the inorder traversal of its nodes' values.

    private void inorder(TreeNode node, List<Integer> lst) {
        if (node == null) {
            return;
        }
        inorder(node.left, lst);
        lst.add(node.val);
        inorder(node.right, lst);
    }

    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> toReturn = new ArrayList<>();
        inorder(root, toReturn);
        return toReturn;
    }
}
