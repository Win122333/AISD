package Tree;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class Solution112 {
    private static boolean isLeaf(TreeNode node) {
        return node != null && node.left == null && node.right == null;
    }

    private static boolean preorder(TreeNode node, List<Integer> listOfSum, int summ, Integer targetSum) {
        if (isLeaf(node)) {//summ + node.val == targetSum переместитьв в ретерн
            return summ + node.val == targetSum;
        }
        if (node == null) {
            return false;
        }
        summ += node.val;
        var c1 = preorder(node.left, listOfSum, summ, targetSum);
        var c2 = preorder(node.right, listOfSum, summ, targetSum);
        return c1 || c2;
    }

    public static boolean allSumOfPath(TreeNode root) {
        List<Integer> lst = new ArrayList<>();
        return preorder(root, lst, 0, 30);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        System.out.println(allSumOfPath(root));
    }
}
