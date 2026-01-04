package Tree;

public class Solution101 {
    private boolean preorder(TreeNode l, TreeNode r) {
        if (l == null || r == null) {
            return l == null && r == null;
        }
        if (l.val != r.val) {
            return false;
        }
        return preorder(l.left, r.right) && preorder(l.right, r.left);
    }

    public boolean isSymmetric(TreeNode root) {
        if (root == null)
            return false;
        return preorder(root.left, root.right);
    }
}
