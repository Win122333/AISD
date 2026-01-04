package Tree;

import java.util.ArrayList;
import java.util.List;

public class Solution107 {
    private static void preorder(TreeNode node, int level, List<List<Integer>> lst) {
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

    public static List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> lst = new ArrayList<>();
        preorder(root, 0, lst);
        return lst.reversed();
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        System.out.println(levelOrderBottom(root));
    }
}
