package Tree;

public class Solution111 {
    private static class MutableInt {
        int val = Integer.MAX_VALUE;
    }

    private static boolean isLeaf(TreeNode node) {
        return node != null && node.left == null && node.right == null;
    }
    private static void preorder(TreeNode node, int level, MutableInt minLevel) {
        if (node == null) {
            if (minLevel.val > level) {
                minLevel.val = level;
            }
            return;
        }
        preorder(node.left, level + 1, minLevel);
        preorder(node.right, level + 1, minLevel);
    }
    public static int minDepth(TreeNode root) {
        MutableInt minLevel = new MutableInt();
        preorder(root, 0, minLevel);
        return minLevel.val;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        System.out.println(minDepth(root));
    }
}
